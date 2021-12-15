package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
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
    private Long cargoTypeId;
    private CargoTypeDto cargoTypeDto;
    private WarehouseDto warehouseDto;
    private boolean defaultValue;

    @Builder(builderMethodName = "tariffDtoBuilder")
    public TariffDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String name, String description, double cubedPrice,
                     double kgNegotiatedPrice, double kgPrice, double bottomMassInCube, double middleMassInCube, double topMassInCube,
                     double bottomDiscount, double middleDiscount, double kgNormInCube, double maxRoadMassInCube, double maxRoadCube, double totalMass,
                     double totalCube, double maxRoadMass, double totalPrice, Long warehouseId, Long cargoTypeId,
                     CargoTypeDto cargoTypeDto, WarehouseDto warehouseDto, boolean defaultValue) {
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
        this.totalMass = totalMass;
        this.totalCube = totalCube;
        this.maxRoadMass = maxRoadMass;
        this.totalPrice = totalPrice;
        this.warehouseId = warehouseId;
        this.cargoTypeId = cargoTypeId;
        this.cargoTypeDto = cargoTypeDto;
        this.warehouseDto = warehouseDto;
        this.defaultValue = defaultValue;
    }
}
