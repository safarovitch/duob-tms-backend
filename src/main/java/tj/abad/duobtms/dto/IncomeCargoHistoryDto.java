package tj.abad.duobtms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class IncomeCargoHistoryDto {
    private Long id;
    private Long syncDate;
    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    private LocalDateTime date;
    private double wightCargo;
    private double lengthCargo;
    private double widthCargo;
    private double heightCargo;
    private double discount;
    private double totalWeight;
    private double amount;
    private String clientCode;
    private double totalVolume;
    private String createdBy;
    private String updatedBy;
    private String productName;
    private String cargoTypeName;
    private List<CargoHistoryDto> cargos = new ArrayList<>();

}