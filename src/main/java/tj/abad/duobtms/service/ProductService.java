package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.ProductDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;

public interface ProductService {
    ProductDto save(ProductDto dto) throws DuplicateException;

    ProductDto update(ProductDto dto) throws DuplicateException;

    void delete(Long productId) throws ConflictToDeleteException;

    Page<ProductDto> getAll(GetAllRequestParams requestParams);

    List<ProductDto> getAll();

}
