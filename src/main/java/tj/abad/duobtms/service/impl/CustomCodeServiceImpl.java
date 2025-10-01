package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.CustomCode;
import tj.abad.duobtms.database.projection.CustomCodeOptionProjection;
import tj.abad.duobtms.database.repository.CustomCodeRepository;
import tj.abad.duobtms.database.repository.ProductRepository;
import tj.abad.duobtms.database.specification.CustomCodeSpecification;
import tj.abad.duobtms.dto.CustomCodeDto;
import tj.abad.duobtms.mapper.CustomCodeMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.CustomCodeService;

import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

@Transactional
@RequiredArgsConstructor
@Service
public class CustomCodeServiceImpl implements CustomCodeService {
    private final CustomCodeRepository repository;
    private final CustomCodeMapper mapper;
    private final ProductRepository productRepository;

    @Override
    public CustomCodeDto save(CustomCodeDto dto) throws DuplicateKeyException {
        var exist = repository.findFirstByCode(dto.getCode());
        if (exist == null) {
            var customCode = mapper.customCodeDtoToCustomCode(dto);
            var totalPrice = BigDecimal.valueOf(((dto.getBaseRate() + dto.getVat()) * dto.getPrice()) / 100).setScale(2, RoundingMode.CEILING).doubleValue();
            customCode.setTotalPrice(totalPrice);
            customCode.setProduct(productRepository.getById(dto.getProductId()));
            return mapper.customCodeToCustomCodeDto(repository.save(customCode));
        } else {
            throw new DuplicateKeyException(dto.getCode());
        }
    }

    @Override
    public CustomCodeDto update(CustomCodeDto dto) throws DuplicateKeyException {
        var oldCC = repository.findById(dto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Таможенный код с такой идентификатор  " + dto.getId() + " не существует"));
        var exist = repository.findFirstByCode(dto.getCode());
        if (exist == null || Objects.equals(oldCC.getId(), exist.getId())) {
            var newCC = mapper.apply(dto, oldCC);
            var totalPrice = BigDecimal.valueOf(((dto.getBaseRate() + dto.getVat()) * dto.getPrice()) / 100).setScale(2, RoundingMode.CEILING).doubleValue();
            newCC.setTotalPrice(totalPrice);
            newCC.setProduct(productRepository.getById(dto.getProductId()));
            return mapper.customCodeToCustomCodeDto(repository.save(newCC));
        } else {
            throw new DuplicateKeyException(dto.getCode());
        }
    }

    @Override
    public boolean setDefault(Long customCodeId) {
        var customeCode = repository.getById(customCodeId);
        var product = customeCode.getProduct();
        var customeCodeTrue = repository.getByDefaultValueIsTrueAndProductIs(product);
        if (customeCodeTrue != null) {
            customeCodeTrue.setDefaultValue(false);
            repository.save(customeCodeTrue);
        }
        customeCode.setDefaultValue(true);
        repository.save(customeCode);
        return true;
    }

    @Override
    public void delete(Long customCodeId) {
        repository.deleteById(customCodeId);
    }

    @Override
    public Page<CustomCodeDto> getAll(GetAllRequestParams requestParams) {

        Sort.TypedSort<CustomCode> codeTypedSort = Sort.sort(CustomCode.class);
        var customSort = codeTypedSort.by((CustomCode customCode1) -> customCode1.getProduct().getName()).ascending()
                .and(codeTypedSort.by(CustomCode::getDefaultValue).descending());

        var customCode = repository.findAll(CustomCodeSpecification.getSpecification(requestParams),
                PageRequest.of(requestParams.getPage() - 1, requestParams.getSize(), customSort));

        return customCode.map(mapper::customCodeToCustomCodeDto);
    }

    @Override
    public List<CustomCodeOptionProjection> getAllForOption() {
        return repository.findAllProjectedBy(CustomCodeOptionProjection.class);
    }
}
