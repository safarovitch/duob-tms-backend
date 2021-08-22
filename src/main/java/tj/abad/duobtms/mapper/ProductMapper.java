package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.dto.ProductDto;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product productDtoToProduct(ProductDto productDto);

    ProductDto productToProductDto(Product product);
}
