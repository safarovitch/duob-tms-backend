package tj.abad.duobtms.dto;

import lombok.*;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
public class ProductDto extends AbstractDto {
    @NotBlank
    private String name;
    private boolean defaultValue;

    @Builder(builderMethodName = "productDtoBuilder")
    public ProductDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String name, boolean defaultValue) {
        super(id, createdDate, updatedDate);
        this.name = name;
        this.defaultValue = defaultValue;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ProductDto that = (ProductDto) o;
        return Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), name);
    }
}
