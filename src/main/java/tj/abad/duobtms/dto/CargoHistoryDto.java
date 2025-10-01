package tj.abad.duobtms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CargoHistoryDto {
    private Long id;
    private String barcode;
    private String description;
    private String status;
    private boolean deleted;
    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    private LocalDateTime updatedDate;
    private double storagePrice;
    private double dueDays;
}
