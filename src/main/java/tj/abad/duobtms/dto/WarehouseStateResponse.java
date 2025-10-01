package tj.abad.duobtms.dto;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.*;
import tj.abad.duobtms.utils.annotations.DoubleContextualSerializer;
import tj.abad.duobtms.utils.annotations.Precision;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class WarehouseStateResponse extends AbstractDto {
    private String productName;
    private String cargoTypeName;
    private double lengthCargo;
    private double widthCargo;
    private double heightCargo;
    private String clientCode;
    private String providerCode;
    @JsonSerialize(using = DoubleContextualSerializer.class)
    @Precision(precision = 3)
    private double totalVolume;
    @JsonSerialize(using = DoubleContextualSerializer.class)
    @Precision(precision = 2)
    private double totalWeight;
    @JsonSerialize(using = DoubleContextualSerializer.class)
    @Precision(precision = 2)
    private double amount;
    private String createdBy;
    private boolean groupCargo;
    private List<CargoDto> cargos;

    @Builder(builderMethodName = "warehouseStateBuilder")
    public WarehouseStateResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String productName,
                                  String cargoTypeName, double lengthCargo, double widthCargo, double heightCargo,
                                  String clientCode, String providerCode, double totalVolume, double totalWeight,
                                  double amount, String createdBy, boolean groupCargo, List<CargoDto> cargos) {
        super(id, createdDate, updatedDate);
        this.productName = productName;
        this.cargoTypeName = cargoTypeName;
        this.lengthCargo = lengthCargo;
        this.widthCargo = widthCargo;
        this.heightCargo = heightCargo;
        this.clientCode = clientCode;
        this.providerCode = providerCode;
        this.totalVolume = totalVolume;
        this.totalWeight = totalWeight;
        this.amount = amount;
        this.createdBy = createdBy;
        this.groupCargo = groupCargo;
        this.cargos = cargos;
    }
}
