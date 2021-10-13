package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.database.model.Status;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.repository.ApplicationRepository;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.database.specification.*;
import tj.abad.duobtms.exception.EntityNotFoundException;
import tj.abad.duobtms.mapper.ApplicationMapper;
import tj.abad.duobtms.request.*;
import tj.abad.duobtms.response.IncomeApplicationArticleResponse;
import tj.abad.duobtms.response.IncomeApplicationBalanceClientResponse;
import tj.abad.duobtms.response.OutcomeApplicationResponse;
import tj.abad.duobtms.response.OutcomeApplicationTransferWarehouseResponse;
import tj.abad.duobtms.service.ApplicationService;
import tj.abad.duobtms.service.FileStorageService;
import tj.abad.duobtms.utils.SessionUtils;

import java.io.IOException;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ApplicationServiceImpl implements ApplicationService {
    private final ApplicationRepository repository;
    private final ApplicationMapper mapper;
    private final FileStorageService fileStorageService;
    private final EmployeeRepository employeeRepository;

    @Override
    public Long incomeClientBalance(IncomeApplicationBalanceClientRequest applicationRequest) {
        var entity = mapper.toEntity(applicationRequest);
        entity.setStatus(Status.WAITING);
        entity.setInWarehouse(getInWarehouse());
        var saved = repository.save(entity);
        return saved.getId();
    }

    @Override
    public Page<IncomeApplicationBalanceClientResponse> getAllIncomeApplicationBalanceClient(GetAllRequestParams requestParams) {
        addExtraParamToRequestParams(requestParams);
        return repository.findAll(IncomeApplicationBalanceClientSpecification.findByRequestParams(requestParams), requestParams.page()).map(mapper::toResponseBalanceClient);
    }

    @Override
    public Page<IncomeApplicationArticleResponse> getAllIncomeApplicationArticle(GetAllRequestParams requestParams) {
        addExtraParamToRequestParams(requestParams);
        return repository.findAll(IncomeApplicationArticleSpecification.findByRequestParams(requestParams), requestParams.page()).map(mapper::toResponseArticle);
    }

    @Override
    public Page<OutcomeApplicationResponse> getAllOutcomeApplication(GetAllRequestParams requestParams) {
        addExtraParamToRequestParams(requestParams);
        return repository.findAll(OutcomeApplicationSpecification.findByRequestParams(requestParams), requestParams.page()).map(mapper::toResponseOutcome);
    }

    @Override
    public Page<OutcomeApplicationTransferWarehouseResponse> getAllOutcomeApplicationTransferWarehouse(GetAllRequestParams requestParams) {
        addExtraParamToRequestParams(requestParams);
        return repository.findAll(OutcomeApplicationTransferWarehouseSpecification.findByRequestParams(requestParams), requestParams.page()).map(mapper::toResponseOutcomeTransferWarehouse);
    }

    @Override
    public void updateIncomeClientBalance(IncomeApplicationBalanceClientRequest applicationRequest, Long id) {
        var entity = repository.findById(id);
        if (entity.isPresent() && entity.get().getStatus().equals(Status.WAITING)) {
            repository.save(mapper.apply(applicationRequest, entity.get()));
        } else {
            throw new EntityNotFoundException("Entity with " + id + " not found");
        }
    }

    @Override
    public void updateIncomeByArticle(IncomeApplicationArticleRequest applicationRequest, Long id) {
        var entity = repository.findById(id);
        if (entity.isPresent() && entity.get().getStatus().equals(Status.WAITING)) {
            repository.save(mapper.apply(applicationRequest, entity.get()));
        } else {
            throw new EntityNotFoundException("Entity with " + id + " not found");
        }
    }

    @Override
    public void deleteApplicationById(Long id) {
        var application = repository.getImageNameById(id);
        if (application.get("image", String.class) != null) {
            var imagesName = List.of(application.get("image", String.class).split(","));
            imagesName.forEach(fileStorageService::delete);
        }
        repository.deleteById(id);
    }

    @Override
    public Long incomeApplicationByArticle(IncomeApplicationArticleRequest applicationRequest) {
        var entity = mapper.toEntity(applicationRequest);
        entity.setStatus(Status.WAITING);
        entity.setInWarehouse(getInWarehouse());
        var saved = repository.save(entity);
        return saved.getId();
    }

    @Override
    public Long outcome(OutcomeApplicationRequest applicationRequest) {
        var entity = mapper.toEntity(applicationRequest);
        entity.setStatus(Status.WAITING);
        entity.setInWarehouse(getInWarehouse());
        var saved = repository.save(entity);
        return saved.getId();
    }

    @Override
    public void adminApproval(Long applicationId) {
        var application = repository.getById(applicationId);
        application.setAdminApproval(true);
        repository.save(application);
    }

    @Override
    public Long outcomeTransferWarehouse(OutcomeApplicationTransferWarehouseRequest applicationRequest) {
        var entity = mapper.toEntity(applicationRequest);
        entity.setStatus(Status.WAITING);
        entity.setInWarehouse(getInWarehouse());
        var saved = repository.save(entity);
        return saved.getId();
    }

    @Override
    public String uploadImage(MultipartFile file, Long id) {
        var application = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Entity with this " + id + "not found"));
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

    private void addExtraParamToRequestParams(GetAllRequestParams requestParams) {
        var currentUser = SessionUtils.currentEmployee();
        var employee = employeeRepository.findById(currentUser.getId())
                .orElseThrow(() -> new EntityNotFoundException("Entity with this " + currentUser.getId() + " not found!"));
        if (employee.getWarehouse() != null) {
            requestParams.getExtraParams().put(CommonFilterSpecification.APPLICATION_WAREHOUSE_ID, employee.getWarehouse().getId());
        } else {
            requestParams.getExtraParams().put(CommonFilterSpecification.APPLICATION_WAREHOUSE_ID, null);
        }
    }

    private Warehouse getInWarehouse() {
        var currentUser = SessionUtils.currentEmployee();
        var employee = employeeRepository.findById(currentUser.getId())
                .orElseThrow(() -> new EntityNotFoundException("Entity with this " + currentUser.getId() + " not found!"));
        return employee.getWarehouse();
    }

}
