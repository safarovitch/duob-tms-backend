package tj.abad.duobtms.sync.projection;

import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import tj.abad.duobtms.dto.CargoDto;

import java.util.List;

@Getter
@Setter
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class IncomeCargoResponse {
    @EqualsAndHashCode.Include
    private String id;
    private Long syncDate;
    private List<CargoDto> cargos;
}



