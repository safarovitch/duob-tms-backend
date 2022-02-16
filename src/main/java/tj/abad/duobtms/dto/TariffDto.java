package tj.abad.duobtms.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
public class TariffDto extends AbstractDto {
    private String name;
    private String description;
    private double cubedPrice;
    private double kgNegotiatedPrice;
    private double kgPrice;
    private double bottomMassInCube;
    private double middleMassInCube;
    private double topMassInCube;
    private double bottomDiscount;
    private double middleDiscount;
    private double kgNormInCube;
    private double maxRoadMassInCube;
    private double maxRoadCube;
    private double maxRoadMass;
    private double totalMass;
    private double totalCube;
    private double totalPrice;
    private Long warehouseId;
    private WarehouseDto warehouseDto;
    private boolean defaultValue;

    @Builder(builderMethodName = "tariffDtoBuilder")
    public TariffDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String name, String description,
                     double cubedPrice, double kgNegotiatedPrice, double kgPrice, double bottomMassInCube,
                     double middleMassInCube, double topMassInCube, double bottomDiscount, double middleDiscount,
                     double kgNormInCube, double maxRoadMassInCube, double maxRoadCube, double maxRoadMass,
                     double totalMass, double totalCube, double totalPrice, Long warehouseId,
                     WarehouseDto warehouseDto, boolean defaultValue) {
        super(id, createdDate, updatedDate);
        this.name = name;
        this.description = description;
        this.cubedPrice = cubedPrice;
        this.kgNegotiatedPrice = kgNegotiatedPrice;
        this.kgPrice = kgPrice;
        this.bottomMassInCube = bottomMassInCube;
        this.middleMassInCube = middleMassInCube;
        this.topMassInCube = topMassInCube;
        this.bottomDiscount = bottomDiscount;
        this.middleDiscount = middleDiscount;
        this.kgNormInCube = kgNormInCube;
        this.maxRoadMassInCube = maxRoadMassInCube;
        this.maxRoadCube = maxRoadCube;
        this.maxRoadMass = maxRoadMass;
        this.totalMass = totalMass;
        this.totalCube = totalCube;
        this.totalPrice = totalPrice;
        this.warehouseId = warehouseId;
        this.warehouseDto = warehouseDto;
        this.defaultValue = defaultValue;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        TariffDto tariffDto = (TariffDto) o;
        return Objects.equals(name, tariffDto.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), name);
    }
}
