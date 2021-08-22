package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.ProductDto;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;

public interface ProductService {
    ProductDto save(ProductDto dto);

    ProductDto update(ProductDto dto);

    void delete(Long productId);

    Page<ProductDto> getAll(GetAllRequestParams requestParams);

    List<ProductDto> getAll();

}
