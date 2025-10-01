package tj.abad.duobtms.service.excel;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Invoice;
import tj.abad.duobtms.service.InvoiceService;

import javax.persistence.EntityNotFoundException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;

@Service
public class ExcelFillerManager {
    public static final String EXCEL_PATH = "/tmpfiles/duobtms";
//            public static final String EXCEL_PATH = "D:\\Learning\\excel";
    private final InvoiceService invoiceService;

    public ExcelFillerManager(InvoiceService invoiceService) {
        this.invoiceService = invoiceService;
    }

    public String createExcelFile(Long invoiceId) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        var invoice = invoiceService.findById(invoiceId)
                .orElseThrow(() -> new EntityNotFoundException("Инвоис " + invoiceId + " не найден"));
        var fillerModel = getFillerModel(invoice, workbook);
        var sheet = workbook.createSheet("INVOICE ROAD № " + UUID.randomUUID() + invoiceId);

        setProperties(sheet);
        mergeCells(sheet);

        for (int i = 0; i < fillerModel.getNumRows(); i++) {
            var row = sheet.createRow(i);
            for (int j = 0; j < fillerModel.getNumColumns(); j++) {
                var cell = row.createCell(j);
                cell.setCellStyle(fillerModel.styleAt(j, i));
                var cellAdapter = fillerModel.valueAt(j, i);
                if (cellAdapter != null) {
                    if (cellAdapter.getValue() != null) {
                        setCellValue(cell, cellAdapter.getValue());
                    }
                    cell.setCellStyle(cellAdapter.getStyle());
                }
            }
        }
        var fileName = generateFileName();

        try (var fos = new FileOutputStream(new File(EXCEL_PATH, fileName))) {
            workbook.write(fos);
            workbook.close();
        }
        return fileName;
    }

    public File downloadReport(String fileName) {
        return new File(EXCEL_PATH, fileName);
    }

    private FillerModel getFillerModel(Invoice invoice, Workbook workbook) {
        return new GeneralExcelFillerModel(invoice, new ReportExcelStyle(workbook));
    }

    private void setProperties(Sheet sheet) {
        sheet.getPrintSetup().setPaperSize(PrintSetup.A4_PAPERSIZE);
        sheet.getPrintSetup().setScale((short) 75);
        sheet.getPrintSetup().setFitHeight((short) 1);
        sheet.getPrintSetup().setFitWidth((short) 1);
        sheet.setMargin(Sheet.LeftMargin, 0.8 / 2.54);
        sheet.setMargin(Sheet.RightMargin, 0.8 / 2.54);
        sheet.setMargin(Sheet.TopMargin, 1.9 / 2.54);
        sheet.setMargin(Sheet.BottomMargin, 1.9 / 2.54);
        sheet.setMargin(Sheet.HeaderMargin, 0.8 / 2.54);
        sheet.setMargin(Sheet.FooterMargin, 0.8 / 2.54);
        sheet.setColumnWidth(0, 2 * 256);
        sheet.setColumnWidth(1, 4 * 256);
        sheet.setColumnWidth(2, 40 * 256);
        sheet.setColumnWidth(3, 17 * 256);
        sheet.setColumnWidth(4, 14 * 256);
        sheet.setColumnWidth(5, 14 * 256);
        sheet.setColumnWidth(6, 11 * 256);
        sheet.setColumnWidth(7, 19 * 256);
    }

    private void mergeCells(Sheet sheet) {
        sheet.addMergedRegion(new CellRangeAddress(1, 1, 3, 4));
        sheet.addMergedRegion(new CellRangeAddress(3, 3, 6, 7));
        sheet.addMergedRegion(new CellRangeAddress(4, 4, 4, 7));
        sheet.addMergedRegion(new CellRangeAddress(5, 5, 4, 7));
        sheet.addMergedRegion(new CellRangeAddress(6, 6, 4, 6));
        sheet.addMergedRegion(new CellRangeAddress(7, 7, 4, 6));
        sheet.addMergedRegion(new CellRangeAddress(10, 10, 4, 7));
        sheet.addMergedRegion(new CellRangeAddress(11, 11, 4, 7));
        sheet.addMergedRegion(new CellRangeAddress(12, 12, 4, 6));
        sheet.addMergedRegion(new CellRangeAddress(13, 13, 4, 6));
        sheet.addMergedRegion(new CellRangeAddress(14, 14, 4, 6));
        sheet.addMergedRegion(new CellRangeAddress(15, 15, 1, 6));
        sheet.addMergedRegion(new CellRangeAddress(17, 17, 1, 2));
        sheet.addMergedRegion(new CellRangeAddress(18, 18, 1, 3));
        sheet.addMergedRegion(new CellRangeAddress(19, 19, 1, 2));
    }

    private void setCellValue(Cell cell, Object cellValue) {
        if (cellValue instanceof String) cell.setCellValue(String.valueOf(cellValue));
        else if (cellValue instanceof Integer) cell.setCellValue(Double.valueOf((Integer) cellValue));
        else if (cellValue instanceof Double) cell.setCellValue((Double) cellValue);
        else cell.setCellValue(cellValue.toString());

    }

    private String generateFileName() {
        return RandomStringUtils.random(15, true, true) + ".xlsx";
    }

}
