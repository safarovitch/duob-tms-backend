package tj.abad.duobtms.service.excel;

import lombok.Data;
import org.apache.poi.ss.usermodel.CellStyle;

@Data
public class CellAdapter {
    private Object value;
    private CellStyle style;

    public CellAdapter(Object value, CellStyle style) {
        this.value = value;
        this.style = style;
    }

}
