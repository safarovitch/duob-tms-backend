package tj.abad.duobtms.dto;

import lombok.Data;

@Data
public class CargoHistoryDto {
    private Long id;
    private String barcode;
    private String description;
    private String status;

    public CargoHistoryDto(Long id, String barcode, String description,  String status) {
        this.id = id;
        this.barcode = barcode;
        this.description = description;
        this.status = status;
    }
}
