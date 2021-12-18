package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ProductDto extends AbstractDto {
    private String name;
    private boolean defaultValue;

    @Builder(builderMethodName = "productDtoBuilder")
    public ProductDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String name, boolean defaultValue) {
        super(id, createdDate, updatedDate);
        this.name = name;
        this.defaultValue = defaultValue;
    }
}
