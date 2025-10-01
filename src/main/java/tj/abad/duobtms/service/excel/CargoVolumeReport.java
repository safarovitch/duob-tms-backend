package tj.abad.duobtms.service.excel;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Client;
import tj.abad.duobtms.database.projection.CargoVolumeProjection;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.database.repository.IncomeCargoRepository;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.EntityNotFoundException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static tj.abad.duobtms.service.excel.ExcelFillerManager.EXCEL_PATH;

@Service
@RequiredArgsConstructor
public class CargoVolumeReport {
    private final ClientRepository clientRepository;
    private final IncomeCargoRepository incomeCargoRepository;

    public String createExcelFile(Long id, GetAllRequestParams requestParams) throws IOException {
        var from = requestParams.parsedFrom().toLocalDate();
        var to = requestParams.parsedTo().toLocalDate();

        var client = clientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Client not found"));
        var cargos = incomeCargoRepository.getAllByClientId(client.getId(), from, to);
        var cargoByDate = cargos.stream().collect(Collectors.groupingBy(CargoVolumeProjection::getCreatedDate));
        var workbook = new XSSFWorkbook();
        var sheet = workbook.createSheet();
        initClientInfo(workbook, sheet, client, from, to);
        mergeCells(sheet);
        setProperties(sheet);

        createTableHeader(workbook, sheet);

        fillTable(workbook, sheet, cargoByDate);
        var fileName = RandomStringUtils.random(15, true, true) + ".xlsx";

        try (var fos = new FileOutputStream(new File(EXCEL_PATH, fileName))) {
            workbook.write(fos);
            workbook.close();
        }
        return fileName;
    }

    private void createTableHeader(Workbook workbook, Sheet sheet) {
        var style = fbcybt(workbook);
        style.setWrapText(true);
        setBackgroundColor(style, sheet, 7, 7, 0, 15);
        var rowHeader = sheet.createRow(7);

        var c0 = rowHeader.createCell(0);
        c0.setCellStyle(style);
        c0.setCellValue("Дата");

        var c1 = rowHeader.createCell(1);
        c1.setCellStyle(style);
        c1.setCellValue("Тариф");

        var c2 = rowHeader.createCell(2);
        c2.setCellStyle(style);
        c2.setCellValue("№ магазин");

        var c3 = rowHeader.createCell(3);
        c3.setCellStyle(style);
        c3.setCellValue("Наименование товара");

        var c4 = rowHeader.createCell(4);
        c4.setCellStyle(style);
        c4.setCellValue("Вес за  единицу");

        var c5 = rowHeader.createCell(5);
        c5.setCellStyle(style);
        c5.setCellValue("Размеры");

        var c6 = rowHeader.createCell(8);
        c6.setCellStyle(style);
        c6.setCellValue("Кол-во мест");

        var c7 = rowHeader.createCell(9);
        c7.setCellStyle(style);
        c7.setCellValue("Куб");

        var c8 = rowHeader.createCell(10);
        c8.setCellStyle(style);
        c8.setCellValue("Общий вес (кг)");

        var c9 = rowHeader.createCell(11);
        c9.setCellStyle(style);
        c9.setCellValue(" Итого  кг в  1  куб");

        var c10 = rowHeader.createCell(12);
        c10.setCellStyle(style);
        c10.setCellValue("Сумма  Куб");

        var c11 = rowHeader.createCell(13);
        c11.setCellStyle(style);
        c11.setCellValue("  Сумма кг  ");

        var c12 = rowHeader.createCell(14);
        c12.setCellStyle(style);
        c12.setCellValue("Общий   Сумма");
    }

    private void fillTable(Workbook workbook, Sheet sheet, Map<LocalDate, List<CargoVolumeProjection>> cargoByDate) {
        int rowIndex = 8;
        long totalQuantity = 0;
        double totalVolume = 0.0;
        double totalWeight = 0.0;
        double totalAmountCube = 0.0;
        double totalAmountKg = 0.0;
        double totalAmount = 0.0;

        for (Map.Entry<LocalDate, List<CargoVolumeProjection>> item : cargoByDate.entrySet()) {
            var rows = item.getValue();
            var tempRow = sheet.createRow(rowIndex);
            var dateCell = tempRow.createCell(0);
            dateCell.setCellValue(item.getKey().toString());
            dateCell.setCellStyle(fcbt(workbook));
            for (CargoVolumeProjection e : rows) {
                var c1 = tempRow.createCell(1);
                c1.setCellValue(e.getTariff());
                c1.setCellStyle(fcbt(workbook));

                var c2 = tempRow.createCell(2);
                c2.setCellValue(e.getStore());
                c2.setCellStyle(fcbt(workbook));

                var c3 = tempRow.createCell(3);
                c3.setCellValue(e.getCargoType());
                c3.setCellStyle(fcbt(workbook));

                var c4 = tempRow.createCell(4);
                c4.setCellValue(e.getWeightOne());
                c4.setCellStyle(fcbt(workbook));

                var c5 = tempRow.createCell(5);
                c5.setCellValue(e.getHeight());
                c5.setCellStyle(fcbt(workbook));

                var c6 = tempRow.createCell(6);
                c6.setCellValue(e.getLength());
                c6.setCellStyle(fcbt(workbook));

                var c7 = tempRow.createCell(7);
                c7.setCellValue(e.getWidth());
                c7.setCellStyle(fcbt(workbook));

                var c8 = tempRow.createCell(8);
                c8.setCellValue(e.getQuantity());
                c8.setCellStyle(fcbt(workbook));
                totalQuantity += e.getQuantity();

                var c9 = tempRow.createCell(9);
                double v9 = round(e.getVolume(), 3);
                c9.setCellValue(v9);
                c9.setCellStyle(fbbt(workbook));
                totalVolume += v9;

                var c10 = tempRow.createCell(10);
                double v10 = round(e.getWeight(), 2);
                c10.setCellValue(v10);
                c10.setCellStyle(fbbt(workbook));
                totalWeight += v10;

                var c11 = tempRow.createCell(11);
                c11.setCellValue(round(e.getOneKGIntoCube(), 2));
                c11.setCellStyle(fbbt(workbook));

                var c12 = tempRow.createCell(12);
                double v12 = round(e.getPriceByCube(), 2);
                c12.setCellValue(v12);
                c12.setCellStyle(fbbt(workbook));
                totalAmountCube += v12;

                var c13 = tempRow.createCell(13);
                double v13 = round(e.getPriceByKG(), 2);
                c13.setCellValue(v13);
                c13.setCellStyle(fbbt(workbook));
                totalAmountKg += v13;

                var c14 = tempRow.createCell(14);
                double v14 = round(e.getAmount(), 2);
                c14.setCellValue(v14);
                c14.setCellStyle(fbbt(workbook));
                totalAmount += v14;

                rowIndex++;
                tempRow = sheet.createRow(rowIndex);
            }
            rowIndex++;
        }

        var rowTotal = sheet.createRow(6);
        var ct8 = rowTotal.createCell(8);
        ct8.setCellValue(totalQuantity);
        ct8.setCellStyle(fbbt(workbook));

        var ct9 = rowTotal.createCell(9);
        ct9.setCellValue(totalVolume);
        ct9.setCellStyle(fbbt(workbook));

        var ct10 = rowTotal.createCell(10);
        ct10.setCellValue(totalWeight);
        ct10.setCellStyle(fbbt(workbook));

        var ct11 = rowTotal.createCell(11);
        ct11.setCellValue(totalWeight / totalVolume);
        ct11.setCellStyle(fbbt(workbook));

        var ct12 = rowTotal.createCell(12);
        ct12.setCellValue(totalAmountCube);
        ct12.setCellStyle(fbbt(workbook));

        var ct13 = rowTotal.createCell(13);
        ct13.setCellValue(totalAmountKg);
        ct13.setCellStyle(fbbt(workbook));

        var ct14 = rowTotal.createCell(14);
        ct14.setCellValue(totalAmount);
        ct14.setCellStyle(fbbt(workbook));
    }

    public File downloadReport(String fileName) {
        return new File(EXCEL_PATH, fileName);
    }

    private void initClientInfo(Workbook workbook, Sheet sheet, Client client, LocalDate from, LocalDate to) {
        var style = fbcybt(workbook);
        setBackgroundColor(style, sheet, 1, 2, 0, 10);
        var rowOne = sheet.createRow(1);

        var cellLabelCode = rowOne.createCell(0);
        cellLabelCode.setCellStyle(style);
        cellLabelCode.setCellValue("Код");
        var cellCode = rowOne.createCell(1);
        cellCode.setCellStyle(style);
        cellCode.setCellValue(client.getCode());

        var cellLabelPeriod = rowOne.createCell(5);
        cellLabelPeriod.setCellStyle(style);
        cellLabelPeriod.setCellValue("Период");
        var cellPeriod = rowOne.createCell(7);
        cellPeriod.setCellStyle(style);
        cellPeriod.setCellValue(from.toString() + " - " + to.toString());

        var rowTwo = sheet.createRow(2);
        var cellLabelName = rowTwo.createCell(0);
        cellLabelName.setCellStyle(style);
        cellLabelName.setCellValue("Имя");

        var cellName = rowTwo.createCell(1);
        cellName.setCellStyle(style);
        cellName.setCellValue(client.getName());

        var cellLabelPhone = rowTwo.createCell(5);
        cellLabelPhone.setCellStyle(style);
        cellLabelPhone.setCellValue("Телефон");

        var cellPhone = rowTwo.createCell(7);
        cellPhone.setCellStyle(style);
        cellPhone.setCellValue(client.getPhoneNumber());
    }

    private void mergeCells(Sheet sheet) {
        sheet.addMergedRegion(new CellRangeAddress(1, 1, 1, 4));
        sheet.addMergedRegion(new CellRangeAddress(1, 1, 5, 6));
        sheet.addMergedRegion(new CellRangeAddress(1, 1, 7, 8));
        sheet.addMergedRegion(new CellRangeAddress(2, 2, 1, 4));
        sheet.addMergedRegion(new CellRangeAddress(2, 2, 5, 6));
        sheet.addMergedRegion(new CellRangeAddress(2, 2, 7, 8));
        sheet.addMergedRegion(new CellRangeAddress(7, 7, 5, 7));
    }

    private void setProperties(Sheet sheet) {
        sheet.getPrintSetup().setPaperSize(PrintSetup.A4_PAPERSIZE);
        sheet.setColumnWidth(0, 11 * 256);
        sheet.setColumnWidth(1, 14 * 256);
        sheet.setColumnWidth(2, 12 * 256);
        sheet.setColumnWidth(3, 16 * 256);
        sheet.setColumnWidth(4, 10 * 256);
        sheet.setColumnWidth(5, 10 * 256);
        sheet.setColumnWidth(6, 10 * 256);
        sheet.setColumnWidth(7, 10 * 256);
        sheet.setColumnWidth(8, 10 * 256);
        sheet.setColumnWidth(9, 12 * 256);
        sheet.setColumnWidth(10, 12 * 256);
        sheet.setColumnWidth(11, 12 * 256);
        sheet.setColumnWidth(12, 12 * 256);
        sheet.setColumnWidth(13, 12 * 256);
        sheet.setColumnWidth(14, 12 * 256);
    }

    private CellStyle fbcybt(Workbook workbook) {
        var style = workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        var font = workbook.createFont();
        font.setFontName("Times New Roman");
        font.setBold(true);
        font.setFontHeightInPoints((short) 12);
        style.setFont(font);
        return style;
    }

    private CellStyle fbbt(Workbook workbook) {
        var style = workbook.createCellStyle();
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        var font = workbook.createFont();
        font.setFontName("Times New Roman");
        font.setBold(true);
        font.setFontHeightInPoints((short) 12);
        style.setFont(font);
        return style;
    }

    private CellStyle fcbt(Workbook workbook) {
        var style = workbook.createCellStyle();
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        var font = workbook.createFont();
        font.setFontName("Times New Roman");
        font.setFontHeightInPoints((short) 12);
        style.setFont(font);
        return style;
    }

    private void setBackgroundColor(CellStyle style, Sheet sheet, int firstRow, int lastRow, int firstCol, int lastCol) {
        for (int i = firstRow; i <= lastRow; i++) {
            var row = sheet.createRow(i);
            for (int j = firstCol; j < lastCol; j++) {
                var cell = row.createCell(j);
                cell.setCellStyle(style);
            }
        }
    }

    private Double round(Double value, int precision) {
        return BigDecimal.valueOf(value).setScale(precision, RoundingMode.HALF_UP).doubleValue();
    }
}
