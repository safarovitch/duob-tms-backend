package tj.abad.duobtms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class IncomeCargoDto {
    @EqualsAndHashCode.Include
    private String id;
    private boolean deleted;
    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    private LocalDateTime updatedDate;
    @EqualsAndHashCode.Include
    private Long syncDate;
    private double weightCargo;
    private double lengthCargo;
    private double widthCargo;
    private double heightCargo;
    private boolean groupCargo;
    private int qtyInGroup;
    private String typeCalculation;
    private double priceOne;
    private double discount;
    private double totalWeight;
    private double amount;
    private double priceOneVolume;
    private double totalVolume;
    private Long createdBy;
    private String updatedBy;
    private Long productId;
    private Long customCodeId;
    private Long warehouseId;
    private Long clientId;
    private Long providerId;
    private Long cargoTypeId;
    private Long tariffId;
    private List<CargoDto> cargoDtos = new ArrayList<>();
}
