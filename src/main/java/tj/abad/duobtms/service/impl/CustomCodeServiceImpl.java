package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.CustomCodeRepository;
import tj.abad.duobtms.database.repository.ProductRepository;
import tj.abad.duobtms.database.specification.CustomCodeSpecification;
import tj.abad.duobtms.dto.CustomCodeDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.CustomCodeMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.CustomCodeService;

import java.math.BigDecimal;
import java.math.RoundingMode;

@RequiredArgsConstructor
@Service
public class CustomCodeServiceImpl implements CustomCodeService {
    private final CustomCodeRepository customCodeRepository;
    private final CustomCodeMapper customCodeMapper;
    private final ProductRepository productRepository;

    @Override
    public CustomCodeDto save(CustomCodeDto dto) throws DuplicateException {
        var customCode = customCodeMapper.customCodeDtoToCustomCode(dto);
        var totalPrice = BigDecimal.valueOf(((dto.getBaseRate() + dto.getVat()) * dto.getPrice()) / 100).setScale(2, RoundingMode.CEILING).doubleValue();
        customCode.setTotalPrice(totalPrice);
        customCode.setProduct(productRepository.getById(dto.getProductId()));
        try {
            return customCodeMapper.customCodeToCustomCodeDto(customCodeRepository.save(customCode));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, dto.getCode(), null);
        }
    }

    @Override
    public CustomCodeDto update(CustomCodeDto dto) throws DuplicateException {
        var customCode = customCodeMapper.customCodeDtoToCustomCode(dto);
        var totalPrice = BigDecimal.valueOf(((dto.getBaseRate() + dto.getVat()) * dto.getPrice()) / 100).setScale(2, RoundingMode.CEILING).doubleValue();
        customCode.setTotalPrice(totalPrice);
        customCode.setProduct(productRepository.getById(dto.getProductId()));
        try {
            return customCodeMapper.customCodeToCustomCodeDto(customCodeRepository.save(customCode));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, dto.getCode(), null);
        }
    }

    @Override
    public void delete(Long customCodeId) {
        customCodeRepository.deleteById(customCodeId);
    }

    @Override
    public Page<CustomCodeDto> getAll(GetAllRequestParams requestParams) {
        var customCode = customCodeRepository.findAll(CustomCodeSpecification.getSpecification(requestParams), requestParams.page());
        return customCode.map(customCodeMapper::customCodeToCustomCodeDto);
    }
}
