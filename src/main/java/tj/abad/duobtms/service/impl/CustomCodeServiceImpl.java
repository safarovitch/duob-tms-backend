package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.AbstractEntity;
import tj.abad.duobtms.database.model.CustomCode;
import tj.abad.duobtms.database.repository.CustomCodeRepository;
import tj.abad.duobtms.database.repository.ProductRepository;
import tj.abad.duobtms.database.specification.CustomCodeSpecification;
import tj.abad.duobtms.dto.CustomCodeDto;
import tj.abad.duobtms.mapper.CustomCodeMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.CustomCodeService;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Transactional
@RequiredArgsConstructor
@Service
public class CustomCodeServiceImpl implements CustomCodeService {
    private final CustomCodeRepository customCodeRepository;
    private final CustomCodeMapper customCodeMapper;
    private final ProductRepository productRepository;

    @Override
    public CustomCodeDto save(CustomCodeDto dto) throws DuplicateKeyException {
        var customCode = customCodeMapper.customCodeDtoToCustomCode(dto);
        var totalPrice = BigDecimal.valueOf(((dto.getBaseRate() + dto.getVat()) * dto.getPrice()) / 100).setScale(2, RoundingMode.CEILING).doubleValue();
        customCode.setTotalPrice(totalPrice);
        customCode.setProduct(productRepository.getById(dto.getProductId()));
        try {
            return customCodeMapper.customCodeToCustomCodeDto(customCodeRepository.save(customCode));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(dto.getCode());
        }
    }

    @Override
    public CustomCodeDto update(CustomCodeDto dto) throws DuplicateKeyException {
        var customCode = customCodeMapper.customCodeDtoToCustomCode(dto);
        var totalPrice = BigDecimal.valueOf(((dto.getBaseRate() + dto.getVat()) * dto.getPrice()) / 100).setScale(2, RoundingMode.CEILING).doubleValue();
        customCode.setTotalPrice(totalPrice);
        customCode.setProduct(productRepository.getById(dto.getProductId()));
        try {
            return customCodeMapper.customCodeToCustomCodeDto(customCodeRepository.save(customCode));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(dto.getCode());
        }
    }

    @Override
    public boolean setDefault(Long customCodeId) {
        var customeCode = customCodeRepository.getById(customCodeId);

        var product = customeCode.getProduct();
        var customeCodeTrue = customCodeRepository.getByDefaultValueIsTrueAndProductIs(product);
        if (customeCodeTrue != null) {
            customeCodeTrue.setDefaultValue(false);
            customCodeRepository.save(customeCodeTrue);
        }

        customeCode.setDefaultValue(true);
        customCodeRepository.save(customeCode);

        return true;
    }

    @Override
    public void delete(Long customCodeId) {
        customCodeRepository.deleteById(customCodeId);
    }

    @Override
    public Page<CustomCodeDto> getAll(GetAllRequestParams requestParams) {

        Sort.TypedSort<CustomCode> codeTypedSort = Sort.sort(CustomCode.class);
        var customSort = codeTypedSort.by((CustomCode customCode1) -> customCode1.getProduct().getName()).ascending()
                .and(codeTypedSort.by(CustomCode::getDefaultValue).descending());

        var customCode = customCodeRepository.findAll(CustomCodeSpecification.getSpecification(requestParams),
                PageRequest.of(requestParams.getPage() - 1, requestParams.getSize(), customSort));

        return customCode.map(customCodeMapper::customCodeToCustomCodeDto);
    }
}
