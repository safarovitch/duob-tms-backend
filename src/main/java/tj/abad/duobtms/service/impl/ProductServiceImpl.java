package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.database.model.Product_;
import tj.abad.duobtms.database.projection.ProductOptionProjection;
import tj.abad.duobtms.database.repository.ProductRepository;
import tj.abad.duobtms.dto.ProductDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.mapper.ProductMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ProductService;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Transactional
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductMapper productMapper;
    private final ProductRepository repository;

    @Override
    public ProductDto save(ProductDto dto) throws DuplicateKeyException {
        var exist = repository.findFirstByName(dto.getName());
        if (exist == null) {
            var product = productMapper.toProduct(dto);
            return productMapper.toProductDto(repository.save(product));
        } else {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public ProductDto update(ProductDto dto) throws DuplicateKeyException {
        var oldProduct = repository.findById(dto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Наименование с такой идентификатор  " + dto.getId() + " не существует"));
        var exist = repository.findFirstByName(dto.getName());
        if (exist == null || Objects.equals(oldProduct.getId(), exist.getId())) {
            var updated = productMapper.applyProduct(dto, oldProduct);
            return productMapper.toProductDto(repository.save(updated));
        } else {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public boolean setDefault(Long productId) {
        var product = repository.getByDefaultValueIsTrue();
        if (product != null) {
            product.setDefaultValue(false);
            repository.save(product);
        }
        var productTrue = repository.getById(productId);
        productTrue.setDefaultValue(true);
        repository.save(productTrue);
        return true;
    }

    @Override
    public void delete(Long productId) throws ConflictToDeleteException {
        var product = repository.getById(productId);
        if (!product.getCustomCodes().isEmpty())
            throw new ConflictToDeleteException(product.getName() + " используется в таможенных кодов!");
        repository.deleteById(productId);
    }

    @Override
    public Page<ProductDto> getAll(GetAllRequestParams requestParams) {
        Sort.TypedSort<Product> productTypedSort = Sort.sort(Product.class);
        var customSort = productTypedSort.by(Product::getDefaultValue).descending();
        return repository.findAll((Specification<Product>)
                (root, cq, cb) -> cb.like(cb.upper(root.get(Product_.NAME)), "%" + requestParams.getSearch().toUpperCase() + "%"), PageRequest.of(requestParams.getPage() - 1, requestParams.getSize(), customSort)).map(productMapper::toProductDto);
    }

    @Override
    public List<ProductDto> getAll() {
        return repository.findAll().stream().map(productMapper::toProductDto).collect(Collectors.toList());
    }

    @Override
    public List<ProductOptionProjection> getAllForOption() {
        return repository.findAllProjectedBy(ProductOptionProjection.class);
    }
}
