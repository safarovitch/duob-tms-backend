package tj.abad.duobtms.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class IncomeCargoHistoryDto {
    private Long id;
    private Long syncDate;
    private double wightCargo;
    private double lengthCargo;
    private double widthCargo;
    private double heightCargo;
    private double discount;
    private double totalWeight;
    private double amount;
    private double totalVolume;
    private String createdBy;
    private String product;
    private String cargoType;
    private List<CargoHistoryDto> cargoDtos = new ArrayList<>();


}