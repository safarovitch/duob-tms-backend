package tj.abad.duobtms.service.excel;

import org.apache.poi.ss.usermodel.CellStyle;

public interface FillerModel {
    int getNumRows();

    int getNumColumns();

    CellAdapter valueAt(int columnIndex, int rowIndex);

    CellStyle styleAt(int columnIndex, int rowIndex);

    int getCargosGroupedByProductNumRows();
}
