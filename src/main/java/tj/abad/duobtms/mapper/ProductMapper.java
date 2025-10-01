package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.dto.ProductDto;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "createdDate", ignore = true)
    Product toProduct(ProductDto productDto);

    ProductDto toProductDto(Product product);

    @Mappings({
            @Mapping(target = "id", ignore = true),
            @Mapping(target = "createdDate", ignore = true)
    })
    Product applyProduct(ProductDto dto, @MappingTarget Product product);
}
