package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.database.model.*;
import tj.abad.duobtms.database.model.application.ApplicationMode;
import tj.abad.duobtms.database.model.application.ApplicationRoadAndDriver;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.database.model.application.ApplicationType;
import tj.abad.duobtms.database.projection.ApplicationRoadAndDriverProjection;
import tj.abad.duobtms.database.projection.TotalTransactionProjection;
import tj.abad.duobtms.database.repository.*;
import tj.abad.duobtms.database.repository.application.*;
import tj.abad.duobtms.database.specification.*;
import tj.abad.duobtms.dto.WarehouseDto;
import tj.abad.duobtms.mapper.ApplicationMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.application.*;
import tj.abad.duobtms.response.ApplicationArticleInResponse;
import tj.abad.duobtms.response.ApplicationArticleOutResponse;
import tj.abad.duobtms.response.ApplicationClientBalanceResponse;
import tj.abad.duobtms.response.ApplicationMoneyTransferResponse;
import tj.abad.duobtms.response.application.ApplicationCargoIssueResponse;
import tj.abad.duobtms.response.application.ApplicationCargoIssueSyncResponse;
import tj.abad.duobtms.service.*;
import tj.abad.duobtms.utils.SessionUtils;

import javax.persistence.EntityNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
@Transactional
public class ApplicationServiceImpl implements ApplicationService {
    private final ApplicationRepository repository;
    private final ApplicationMapper mapper;
    private final ApplicationArticleRepository applicationArticleRepository;
    private final ApplicationCargoIssueRepository applicationCargoIssueRepository;
    private final ApplicationClientBalanceRepository applicationClientBalanceRepository;
    private final ApplicationMoneyTransferRepository applicationMoneyTransferRepository;
    private final ApplicationRoadAndDriverRepository applicationRoadAndDriverRepository;
    private final FileStorageService fileStorageService;
    private final EmployeeRepository employeeRepository;
    private final ClientRepository clientRepository;
    private final ArticleRepository articleRepository;
    private final WarehouseRepository warehouseRepository;
    private final RoadRepository roadRepository;
    private final MoneyTransactionService moneyTransactionService;
    private final WarehouseService warehouseService;
    private final ExchangeService exchangeService;

    @Override
    public Long createClientBalance(ApplicationClientBalanceRequest applicationRequest) {
        var entity = mapper.toEntity(applicationRequest);
        entity.setCreatedBy(SessionUtils.currentEmployee());
        entity.setInWarehouse(inWarehouse());
        entity.setStatus(ApplicationStatus.WAITING);
        entity.setClient(clientRepository.getById(applicationRequest.getClientId()));
        var saved = applicationClientBalanceRepository.save(entity);
        return saved.getId();
    }

    @Override
    public void updateClientBalance(Long id, ApplicationClientBalanceRequest applicationRequest) {
        var oldEntity = applicationClientBalanceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Заявка " + id + " не найден"));

        if (oldEntity.getStatus().equals(ApplicationStatus.WAITING)) {
            var mappedEntity = mapper.apply(applicationRequest, oldEntity);
            mappedEntity.setClient(clientRepository.getById(applicationRequest.getClientId()));
            applicationClientBalanceRepository.save(mappedEntity);
        }
    }

    @Override
    public Page<ApplicationClientBalanceResponse> getAllByClientBalance(GetAllRequestParams requestParams) {
        addWarehouseId(requestParams);
        return applicationClientBalanceRepository.findAll(ApplicationClientBalanceSpecification.findByRequestParams(requestParams), requestParams.page()).map(mapper::toBalanceClientResponse);
    }

    @Override
    public Long createByArticleIn(ApplicationArticleInRequest applicationRequest) {
        var entity = mapper.toEntity(applicationRequest);
        entity.setCreatedBy(SessionUtils.currentEmployee());
        entity.setInWarehouse(inWarehouse());
        entity.setStatus(ApplicationStatus.WAITING);
        entity.setType(ApplicationType.INCOME);
        entity.setArticle(articleRepository.getById(applicationRequest.getArticleId()));
        var saved = applicationArticleRepository.save(entity);
        return saved.getId();
    }

    @Override
    public void updateByArticleIn(Long id, ApplicationArticleInRequest applicationRequest) {
        var oldEntity = applicationArticleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Заявка " + id + " не найден"));

        if (oldEntity.getStatus().equals(ApplicationStatus.WAITING)) {
            var mappedEntity = mapper.apply(applicationRequest, oldEntity);
            mappedEntity.setArticle(articleRepository.getById(applicationRequest.getArticleId()));
            applicationArticleRepository.save(mappedEntity);
        }
    }

    @Override
    public Page<ApplicationArticleInResponse> getAllByArticleIn(GetAllRequestParams requestParams) {
        addWarehouseId(requestParams);
        requestParams.getExtraParams()
                .put(CommonFilterSpecification.APPLICATION_ACTION_TYPE, ApplicationType.INCOME.name());
        return applicationArticleRepository.findAll(ApplicationArticleSpecification.findByRequestParams(requestParams), requestParams.page()).map(mapper::toArticleInResponse);
    }

    @Override
    public Long createByArticleOut(ApplicationArticleOutRequest applicationRequest) {
        var entity = mapper.toEntity(applicationRequest);
        entity.setCreatedBy(SessionUtils.currentEmployee());
        entity.setInWarehouse(inWarehouse());
        entity.setStatus(ApplicationStatus.WAITING);
        entity.setType(ApplicationType.OUTCOME);
        entity.setArticle(articleRepository.getById(applicationRequest.getArticleId()));
        entity.setEmployee(employeeRepository.getById(applicationRequest.getEmployeeId()));
        var saved = applicationArticleRepository.save(entity);
        return saved.getId();
    }

    @Override
    public Page<ApplicationArticleOutResponse> getAllByArticleOut(GetAllRequestParams requestParams) {
        addWarehouseId(requestParams);
        requestParams.getExtraParams()
                .put(CommonFilterSpecification.APPLICATION_ACTION_TYPE, ApplicationType.OUTCOME.name());
        return applicationArticleRepository.findAll(ApplicationArticleSpecification.findByRequestParams(requestParams), requestParams.page()).map(mapper::toArticleOutResponse);
    }

    @Override
    public Long createCargoIssue(ApplicationCargoIssueRequest applicationRequest) {
        var entity = mapper.toEntity(applicationRequest);
        var inWarehouse = inWarehouse();
        var currency = BigDecimal.valueOf(exchangeService.getCurrency(inWarehouse.getSecondaryMoneyUnit())).setScale(3, RoundingMode.HALF_EVEN);
        entity.setCreatedBy(employeeRepository.getById(applicationRequest.getCreatedById()));
        entity.setInWarehouse(inWarehouse);
        entity.setClient(clientRepository.getById(applicationRequest.getClientId()));
        entity.setActualMoneyUnit(MoneyUnit.USD);
        entity.setConvertAmount(BigDecimal.ZERO);
        entity.setConvertMoneyUnit(inWarehouse.getSecondaryMoneyUnit());
        entity.setCurrency(currency);
        entity.setSyncDate(Instant.now().toEpochMilli());
        var saved = applicationCargoIssueRepository.save(entity);
        return saved.getId();
    }

    @Override
    public String updateApplicationCargoIssue(ApplicationCargoIssueRequest applicationRequest) {
        var oldEntity = applicationCargoIssueRepository.findBySyncId(applicationRequest.getId())
                .orElseThrow(() -> new EntityNotFoundException("Заявка " + applicationRequest.getId() + " не найден"));
        var mappedEntity = mapper.apply(applicationRequest, oldEntity);
        mappedEntity.setSyncDate(Instant.now().toEpochMilli());
        if (mappedEntity.isDeleted() || mappedEntity.getStatus().equals(ApplicationStatus.ISSUED)) {
            mappedEntity.setArchived(true);
        }
        return applicationCargoIssueRepository.save(mappedEntity).getSyncId();
    }

    @Override
    public Page<ApplicationCargoIssueResponse> getAllByCargoIssue(GetAllRequestParams requestParams) {
        addWarehouseId(requestParams);
        var result = applicationCargoIssueRepository.findAll(ApplicationCargoIssueSpecification.findByRequestParams(requestParams), requestParams.page());
        return result.map(mapper::toCargoIssueResponse);
    }

    @Override
    public List<ApplicationCargoIssueSyncResponse> getAllByCargoIssueAndSyncDate(Long syncDate) {
        return applicationCargoIssueRepository.findAllBySyncDateIsGreaterThan(syncDate).stream()
                .map(mapper::toCargoIssueSyncResponse).collect(Collectors.toList());
    }

    @Override
    public ApplicationCargoIssueResponse getAllByCargoIssueId(Long id) {
        var entity = applicationCargoIssueRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Заявка " + id + " не найден"));
        return mapper.toCargoDetailsIssueResponse(entity);
    }

    public void deleteById(Long id) {
        var applicationImage = repository.getImageNameById(id);
        if (applicationImage.get("image", String.class) != null) {
            var imagesName = List.of(applicationImage.get("image", String.class).split(","));
            imagesName.forEach(fileStorageService::delete);
        }
        repository.deleteById(id);
    }

    public void deleteCargoIssueById(Long id) {
        var application = applicationCargoIssueRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Заявка " + id + " не найден"));
        if (application.getStatus().equals(ApplicationStatus.WAITING)) {
            if (application.getImages() != null) {
                var imagesName = List.of(application.getImages().split(","));
                imagesName.forEach(fileStorageService::delete);
            }
            application.removeCargos();
            application.setDeleted(true);
            application.setArchived(true);
            repository.save(application);
        }
    }

    @Override
    public void adminApproval(Long id) {
        var oldEntity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Заявка " + id + " не найден"));
        oldEntity.setAdminApproval(true);
        repository.save(oldEntity);
    }

    @Override
    public void credit(Long applicationId) {
        var application = applicationCargoIssueRepository.getById(applicationId);
        application.setCredit(!application.isCredit());
        applicationCargoIssueRepository.save(application);
    }

    @Override
    public Long createMoneyTransfer(ApplicationMoneyTransferRequest applicationRequest) {
        var entity = mapper.toEntity(applicationRequest);
        entity.setCreatedBy(SessionUtils.currentEmployee());
        entity.setInWarehouse(inWarehouse());
        entity.setStatus(ApplicationStatus.WAITING);
        entity.setToWarehouse(warehouseRepository.getById(applicationRequest.getToWarehouseId()));
        entity.setDelivered(false);
        var saved = applicationMoneyTransferRepository.save(entity);
        return saved.getId();
    }

    @Override
    public Page<ApplicationMoneyTransferResponse> getAllByMoneyTransfer(GetAllRequestParams requestParams) {
        addWarehouseId(requestParams);
        return applicationMoneyTransferRepository.findAll(ApplicationMoneyTransferSpecification.findByRequestParams(requestParams), requestParams.page()).map(mapper::toMoneyTransferResponse);
    }

    @Override
    public String uploadImage(MultipartFile file, Long id) {
        var application = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Заявка " + id + " не найден"));
        var fileName = RandomStringUtils.random(10, true, true);
        try {
            fileStorageService.upload(file, fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (application.getImages() != null) {
            var sb = new StringBuilder(application.getImages());
            String images = sb.append(",").append(fileName).toString();
            application.setImages(images);
            repository.save(application);
            return images;
        } else {
            application.setImages(fileName);
            repository.save(application);
            return fileName;
        }
    }

    @Override
    public Resource loadImage(String fileName) {
        return fileStorageService.load(fileName);
    }

    @Override
    public ApplicationRoadAndDriverProjection createRoadAndDriverApplication(ApplicationRoadAndDriverRequest request) {
        var currencyTJS = BigDecimal.valueOf(exchangeService.getCurrency(MoneyUnit.TJS))
                .setScale(3, RoundingMode.HALF_EVEN);
        var application = ApplicationRoadAndDriver.applicationRoadAndDriverBuilder()
                .createdBy(SessionUtils.currentEmployee())
                .inWarehouse(Objects.requireNonNull(SessionUtils.currentEmployee()).getWarehouse())
                .description(request.getDescription())
                .balanceTjs(request.getBalanceTjs())
                .balanceUsd(request.getBalanceUsd())
                .currency(currencyTJS)
                .status(ApplicationStatus.WAITING)
                .type(request.getType())
                .road(roadRepository.getById(request.getRoadId()))
                .build();
        if (request.getActualMoneyUnit().equals(MoneyUnit.USD)) {
            application.setActualAmount(request.getActualAmount());
            application.setActualMoneyUnit(request.getActualMoneyUnit());
            application.setConvertAmount(BigDecimal.ZERO);
            application.setConvertMoneyUnit(MoneyUnit.TJS);
            application.setTotalAmount(request.getActualAmount());
        } else {
            application.setActualAmount(BigDecimal.ZERO);
            application.setActualMoneyUnit(MoneyUnit.USD);
            application.setConvertAmount(request.getActualAmount());
            application.setConvertMoneyUnit(request.getActualMoneyUnit());
            application.setTotalAmount(request.getActualAmount());
            application.setTotalAmount(request.getActualAmount().divide(currencyTJS, RoundingMode.HALF_EVEN));
        }
        return applicationRoadAndDriverRepository.getApplicationById(applicationRoadAndDriverRepository.save(application).getId());
    }

    @Override
    public ApplicationRoadAndDriverProjection confirmRoadAndDriverApplication(Long applicationId) {
        var application = applicationRoadAndDriverRepository.getById(applicationId);
        application.setAdminApproval(true);
        application.setStatus(ApplicationStatus.PAID);
        moneyTransactionService.income(
                MoneyTransaction.moneyTransactionBuilder()
                        .application(application)
                        .type(TransactionType.valueOf(application.getType().name()))
                        .createdBy(application.getCreatedBy())
                        .actualMoneyUnit(application.getActualMoneyUnit())
                        .actualAmount(application.getActualAmount())
                        .totalAmount(application.getTotalAmount())
                        .convertAmount(application.getConvertAmount())
                        .convertMoneyUnit(application.getConvertMoneyUnit())
                        .currency(application.getCurrency())
                        .warehouse(application.getInWarehouse())
                        .build()
        );
        if (application.getType() == ApplicationType.INCOME) {
            warehouseService.income(application.getInWarehouse(), application.getActualAmount(), application.getConvertAmount());
        } else {
            warehouseService.outcome(application.getInWarehouse(), application.getActualAmount(), application.getConvertAmount());
        }
        return applicationRoadAndDriverRepository.getApplicationById(applicationRoadAndDriverRepository.save(application).getId());
    }

    @Override
    public Page<ApplicationRoadAndDriverProjection> getAllApplicationRoadAndDriver(GetAllRequestParams requestParams) {
        if (requestParams.getStartDate() != null)
            return applicationRoadAndDriverRepository.findAllByUpdatedDateBetween(
                    requestParams.parsedFrom(),
                    requestParams.parsedTo(),
                    requestParams.page());
        else
            return applicationRoadAndDriverRepository.getAllApplication(requestParams.page());
    }

    @Override
    public void deleteApplicationRoadAndDriver(Long applicationId) {
        var application = applicationRoadAndDriverRepository.getById(applicationId);
        application.setDeleted(true);
        applicationRoadAndDriverRepository.save(application);
    }

    @Override
    public TotalTransactionProjection getTotalBalance(String type, Long inWarehouse, LocalDateTime from, LocalDateTime to) {
        if (inWarehouse == null) {
            var currentUser = SessionUtils.currentEmployee();
            inWarehouse = warehouseService.findByEmployeeId(currentUser.getId()).getId();
        }
        var warehouse = warehouseService.getById(inWarehouse).orElseThrow(() -> new EntityNotFoundException("not found"));
        TotalTransactionProjection result;
        switch (ApplicationMode.valueOfPath(type)) {
            case BALANCE_CLIENT:
                result = applicationClientBalanceRepository.getTotalBalance(from, to, inWarehouse);
                break;
            case ARTICLE_INCOME:
                result = applicationArticleRepository.getTotalBalanceIncome(from, to, inWarehouse);
                break;
            case ARTICLE_OUTCOME:
                result = applicationArticleRepository.getTotalBalanceOutcome(from, to, inWarehouse);
                break;
            case TRANSACTION_MONEY:
                result = applicationMoneyTransferRepository.getTotalBalance(from, to, inWarehouse);
                break;
            case ROAD_DRIVER:
                result = applicationRoadAndDriverRepository.getTotalBalance(from, to, inWarehouse);
                break;
            default:
                throw new IllegalArgumentException("application mode not found");
        }
        return (result!=null)? result : initTotalTransaction(warehouse);
    }

    private void addWarehouseId(GetAllRequestParams requestParams) {
        var inWarehouse = inWarehouse();
        if (inWarehouse != null) {
            requestParams.getExtraParams().put(CommonFilterSpecification.APPLICATION_WAREHOUSE_ID, inWarehouse.getId());
        } else {
            requestParams.getExtraParams().put(CommonFilterSpecification.APPLICATION_WAREHOUSE_ID, null);
        }
    }

    private Warehouse inWarehouse() {
        var currentUser = SessionUtils.currentEmployee();
        var employee = employeeRepository.findById(currentUser.getId())
                .orElseThrow(() -> new EntityNotFoundException("Сотрудник " + currentUser.getName() + " не найден"));
        return employee.getWarehouse();
    }

    private TotalTransactionProjection initTotalTransaction(WarehouseDto warehouse) {
        return new TotalTransactionProjection() {
            @Override
            public BigDecimal getActualAmountIncome() {
                return BigDecimal.ZERO;
            }

            @Override
            public BigDecimal getConvertAmountIncome() {
                return BigDecimal.ZERO;
            }

            @Override
            public BigDecimal getActualAmountOutcome() {
                return BigDecimal.ZERO;
            }

            @Override
            public BigDecimal getConvertAmountOutcome() {
                return BigDecimal.ZERO;
            }

            @Override
            public MoneyUnit getConvertMoneyUnit() {
                return warehouse.getSecondaryMoneyUnit();
            }
        };
    }
}
