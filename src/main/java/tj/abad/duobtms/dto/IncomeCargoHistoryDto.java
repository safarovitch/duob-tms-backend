package tj.abad.duobtms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.utils.annotations.DoubleContextualSerializer;
import tj.abad.duobtms.utils.annotations.Precision;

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
    @JsonSerialize(using = DoubleContextualSerializer.class)
    @Precision(precision = 2)
    private double totalWeight;
    @JsonSerialize(using = DoubleContextualSerializer.class)
    @Precision(precision = 2)
    private double amount;
    private String clientCode;
    @JsonSerialize(using = DoubleContextualSerializer.class)
    @Precision(precision = 3)
    private double totalVolume;
    private String createdBy;
    private String updatedBy;
    private String productName;
    private String cargoTypeName;
    private List<CargoHistoryDto> cargos = new ArrayList<>();

}