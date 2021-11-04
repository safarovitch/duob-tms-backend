package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.database.model.Product_;
import tj.abad.duobtms.database.repository.ProductRepository;
import tj.abad.duobtms.dto.ProductDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.mapper.ProductMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ProductService;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductMapper productMapper;
    private final ProductRepository productRepository;

    @Override
    public ProductDto save(ProductDto dto) throws DuplicateKeyException {
        var product = productMapper.productDtoToProduct(dto);
        try {
            return productMapper.productToProductDto(productRepository.save(product));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public ProductDto update(ProductDto dto) throws DuplicateKeyException {
        var product = productMapper.productDtoToProduct(dto);
        try {
            return productMapper.productToProductDto(productRepository.save(product));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public void delete(Long productId) throws ConflictToDeleteException {
        var product = productRepository.getById(productId);
        if (!product.getCustomCodes().isEmpty())
            throw new ConflictToDeleteException(product.getName() + " используется в таможенных кодов!");
        productRepository.deleteById(productId);
    }

    @Override
    public Page<ProductDto> getAll(GetAllRequestParams requestParams) {
        return productRepository.findAll((Specification<Product>)
                (root, cq, cb) -> cb.like(cb.upper(root.get(Product_.NAME)), "%" + requestParams.getSearch().toUpperCase() + "%"), requestParams.page()).map(productMapper::productToProductDto);
    }

    @Override
    public List<ProductDto> getAll() {
        return productRepository.findAll().stream().map(productMapper::productToProductDto).collect(Collectors.toList());
    }
}
