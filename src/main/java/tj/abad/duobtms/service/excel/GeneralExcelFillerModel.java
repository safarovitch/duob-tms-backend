package tj.abad.duobtms.service.excel;

import org.apache.poi.ss.usermodel.CellStyle;
import tj.abad.duobtms.database.model.Cargo;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.model.Unit;
import tj.abad.duobtms.dto.CargoCustomsCodeDto;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


public class GeneralExcelFillerModel implements FillerModel {

    public static final String REPORT_NAME = "INVOICE  发票";
    public static final int HEADER_NUMBER_ROWS = 22;
    public static final int FOOTER_NUMBER_ROWS = 11;
    private final List<CargoTableRow> tableRows;
    private final ReportExcelStyle reportExcelStyle;
    private final Road road;

    public GeneralExcelFillerModel(Road road, ReportExcelStyle reportExcelStyle) {
        this.reportExcelStyle = reportExcelStyle;
        this.tableRows = getCargoTableRows(road.getCargo());
        this.road = road;
    }


    @Override
    public int getNumRows() {
        return HEADER_NUMBER_ROWS + getCargosGroupedByProductNumRows() + FOOTER_NUMBER_ROWS;
    }

    @Override
    public int getNumColumns() {
        return 8;
    }

    @Override
    public CellAdapter valueAt(int columnIndex, int rowIndex) {
        var LAST_ROW_INDEX_PRODUCT_LIST = HEADER_NUMBER_ROWS + getCargosGroupedByProductNumRows();
        if (rowIndex == 0 && columnIndex == 3) return new CellAdapter(REPORT_NAME, reportExcelStyle.csTitle);
        else if (rowIndex == 3 && columnIndex == 2)
            return new CellAdapter("Дата/number___________________", reportExcelStyle.csLBSmall);
        else if (rowIndex == 3 && columnIndex == 5) return new CellAdapter("Дата/data", reportExcelStyle.csLBSmall);
        else if (rowIndex == 3 && columnIndex == 6) return new CellAdapter("30.09.2021", reportExcelStyle.csCBSmall);
        else if (rowIndex == 4 && columnIndex == 1)
            return new CellAdapter("           Отправитель\\ SENT BY", reportExcelStyle.csCLarge);
        else if (rowIndex == 4 && columnIndex == 4)
            return new CellAdapter("  WUJIAQU XINXIANG COMMERCE & TRADE CO. LTD".toUpperCase(), reportExcelStyle.csCBUnderLineSmall);
        else if (rowIndex == 5 && columnIndex == 1)
            return new CellAdapter("                   Название компании\\ Company name:  ", reportExcelStyle.csLBSmall);
        else if (rowIndex == 5 && columnIndex == 4)
            return new CellAdapter("             WUJIAQU XINXIANG  CHINA ".toUpperCase(), reportExcelStyle.csCBUnderLineSmall);
        else if (rowIndex == 6 && columnIndex == 2)
            return new CellAdapter("                                              Адрес/Address :", reportExcelStyle.csLBSmall);
        else if (rowIndex == 6 && columnIndex == 4)
            return new CellAdapter(" ", reportExcelStyle.csBUnderLineMedium);
        else if (rowIndex == 7 && columnIndex == 2)
            return new CellAdapter("                                              Страна/Country: ", reportExcelStyle.csLBSmall);
        else if (rowIndex == 7 && columnIndex == 4)
            return new CellAdapter("  Китайская  Народная   Республика        ", reportExcelStyle.csBUnderLineMedium);
        else if (rowIndex == 8 && columnIndex == 1)
            return new CellAdapter("           Получатель/ SENT  TO", reportExcelStyle.csCLarge);
        else if (rowIndex == 8 && columnIndex == 4)
            return new CellAdapter(" ".toUpperCase(), reportExcelStyle.csCBUnderLineSmall);
        else if (rowIndex == 9 && columnIndex == 2)
            return new CellAdapter("                                                         ИНН/", reportExcelStyle.csLBSmall);
        else if (rowIndex == 9 && columnIndex == 5)
            return new CellAdapter(" 090007894", reportExcelStyle.csBUnderLineMedium);
        else if (rowIndex == 10 && columnIndex == 2)
            return new CellAdapter("           Название компании\\ Company name:", reportExcelStyle.csLBSmall);
        else if (rowIndex == 10 && columnIndex == 4)
            return new CellAdapter("ООО \"Транс Сервис Сохтмон\"", reportExcelStyle.csCBLargeBoldUnderLine);
        else if (rowIndex == 11 && columnIndex == 2)
            return new CellAdapter("                                            Адрес/Address :", reportExcelStyle.csLBSmall);
        else if (rowIndex == 11 && columnIndex == 4)
            return new CellAdapter("  г.Гисар Сообщество Навобод Посёлок Хучум ", reportExcelStyle.csBUnderLineMedium);
        else if (rowIndex == 12 && columnIndex == 2)
            return new CellAdapter("                                            Страна/Country:", reportExcelStyle.csLBSmall);
        else if (rowIndex == 12 && columnIndex == 4)
            return new CellAdapter("    Республика    Таджикистан ", reportExcelStyle.csBUnderLineMedium);
        else if (rowIndex == 14 && columnIndex == 2)
            return new CellAdapter("                                              Телефон:", reportExcelStyle.csLBSmall);
        else if (rowIndex == 14 && columnIndex == 4)
            return new CellAdapter("   +(992) 907-225-000 ", reportExcelStyle.csBUnderLineMedium);
        else if (rowIndex == 15 && columnIndex == 1)
            return new CellAdapter("Транспортный   Дакумент / WAYBILL / CMR/BiLL  of  lading  №", reportExcelStyle.csCLarge);
        else if (rowIndex == 15 && columnIndex == 5)
            return new CellAdapter("  ", reportExcelStyle.csLBSmall);
        else if (rowIndex == 16 && columnIndex == 1)
            return new CellAdapter("Количество мест / Number ofpieces:                                                                     _____________", reportExcelStyle.csLBBorderLTSmall);
        else if (rowIndex == 16 && columnIndex == 6)
            return new CellAdapter(totalQuantity(), reportExcelStyle.csLBSmallBorderTop);
        else if (rowIndex == 17 && columnIndex == 1)
            return new CellAdapter("Общий вес  брутто /  Total Gross Weight:               ", reportExcelStyle.csLBBorderLSmall);
        else if (rowIndex == 17 && columnIndex == 6)
            return new CellAdapter(totalGross(), reportExcelStyle.csLBSmall);
        else if (rowIndex == 18 && columnIndex == 1)
            return new CellAdapter("Общий вес  нетто  /  Total  Net Weight   :                                                                  ___________ ", reportExcelStyle.csLBBorderLSmall);
        else if (rowIndex == 18 && columnIndex == 6)
            return new CellAdapter(totalWeight(), reportExcelStyle.csLBSmall);
        else if (rowIndex == 19 && columnIndex == 1)
            return new CellAdapter("Перевозчик  /Carrier      ", reportExcelStyle.csLBBorderLBSmall);
        else if (rowIndex == 20 && columnIndex == 1)
            return new CellAdapter("Валюта инвойса /Currency  of  invoice :  $USD", reportExcelStyle.csCLarge);
        else if (rowIndex == 21 && columnIndex == 1)
            return new CellAdapter("Номер\\Дата контракта / Number/Data  of  contract:     ___________", reportExcelStyle.csCLarge);
            // header of products list
        else if (rowIndex == 22 && columnIndex == 1)
            return new CellAdapter("№", reportExcelStyle.csCCLargeBorder);
        else if (rowIndex == 22 && columnIndex == 2)
            return new CellAdapter("Польное описание товаров \\ Full description goods", reportExcelStyle.csCCLargeBorder);
        else if (rowIndex == 22 && columnIndex == 3)
            return new CellAdapter("Таможенная  спецификация/Customs Commodity  Code", reportExcelStyle.csCCLargeBorder);
        else if (rowIndex == 22 && columnIndex == 4)
            return new CellAdapter("Количество/Quantity", reportExcelStyle.csCCLargeBorder);
        else if (rowIndex == 22 && columnIndex == 5)
            return new CellAdapter("Вес / Weight", reportExcelStyle.csCCLargeBorder);
        else if (rowIndex == 22 && columnIndex == 6)
            return new CellAdapter("Цена за шт./Unit value", reportExcelStyle.csCCLargeBorder);
        else if (rowIndex == 22 && columnIndex == 7)
            return new CellAdapter("Общая Стоимость/Sub Total Value/$", reportExcelStyle.csCCLargeBorder);
        else if (rowIndex >= HEADER_NUMBER_ROWS + 1 && rowIndex <= HEADER_NUMBER_ROWS + getCargosGroupedByProductNumRows())
            return new CellAdapter(valueAtRearrangedReport(columnIndex, rowIndex - HEADER_NUMBER_ROWS - 1), reportExcelStyle.csCCLargeBorder);
            // total amount of columns
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 1 && columnIndex == 2)
            return new CellAdapter("ИТОГ  /  TOTAL", reportExcelStyle.csCCLargeBorder);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 1 && columnIndex == 4)
            return new CellAdapter(totalQuantity(), reportExcelStyle.csCCLargeBorder);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 1 && columnIndex == 5)
            return new CellAdapter(totalWeight(), reportExcelStyle.csCCLargeBorder);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 1 && columnIndex == 7)
            return new CellAdapter(totalPrice(), reportExcelStyle.csCCLargeBorder);

            //         footer
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 3 && columnIndex == 4)
            return new CellAdapter("Всего / Total Value  FOB :", reportExcelStyle.csLBSmallBorderTHIN);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 3 && columnIndex == 7)
            return new CellAdapter(totalPrice(), reportExcelStyle.csBUMediumBorder);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 4 && columnIndex == 4)
            return new CellAdapter("Ст-ть перевозки/ Freight :  ", reportExcelStyle.csLBSmallBorderTHIN);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 4 && columnIndex == 7)
            return new CellAdapter("$ ", reportExcelStyle.csBUMediumBorder);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 5 && columnIndex == 4)
            return new CellAdapter("Ст-ть страховки/ Unsurance : ", reportExcelStyle.csLBSmallBorderTHIN);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 5 && columnIndex == 7)
            return new CellAdapter("$ ", reportExcelStyle.csBUMediumBorder);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 6 && columnIndex == 4)
            return new CellAdapter("Общая стоимость/Total Value CIF :", reportExcelStyle.csLBSmallBorderTHIN);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 6 && columnIndex == 7)
            return new CellAdapter(totalPrice(), reportExcelStyle.csBUMediumBorder);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 7 && columnIndex == 1)
            return new CellAdapter("Условия поставки (Инкотермс-2010)/  Terms of Transportation  ( INCOTERMS-2010 ) :                  _______________", reportExcelStyle.csLBSmall);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 8 && columnIndex == 1)
            return new CellAdapter("Регистрациоонный  номер  автомобиля/Registratsioonny car  number :                                 _______________", reportExcelStyle.csLBSmall);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 8 && columnIndex == 7)
            return new CellAdapter(truckNumber(), reportExcelStyle.csBUMedium);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 9 && columnIndex == 1)
            return new CellAdapter("Подтверждаю,  что все указанное верно/I declare that the above information is true and correct to the best of my knovledge ", reportExcelStyle.csLBSmall);
        else if (rowIndex == LAST_ROW_INDEX_PRODUCT_LIST + 10 && columnIndex == 2)
            return new CellAdapter("Подпись / Signature:                         Имя/Name :                                Место и Дата/ Place and  data :", reportExcelStyle.csBSmall);
        else return null;
    }

    @Override
    public CellStyle styleAt(int columnIndex, int rowIndex) {
        if (rowIndex == 16 && (columnIndex >= 2 && columnIndex <= 7)) return reportExcelStyle.csTopBorder;
        else if (rowIndex == 19 && (columnIndex >= 2 && columnIndex <= 7)) return reportExcelStyle.csBottomBorder;
        else if (columnIndex == 7 && (rowIndex >= 16 && rowIndex <= 19)) return reportExcelStyle.csRightBorder;
        else if ((rowIndex >= 22 && rowIndex <= 22 + getCargosGroupedByProductNumRows() + 1) && (columnIndex >= 1 && columnIndex <= 7))
            return reportExcelStyle.csAroundBorderTHIN;
        else if ((rowIndex >= (HEADER_NUMBER_ROWS + getCargosGroupedByProductNumRows() + 3) && rowIndex <= (HEADER_NUMBER_ROWS + getCargosGroupedByProductNumRows() + 6))
                && (columnIndex >= 4 && columnIndex <= 7)) return reportExcelStyle.csLBSmallBorderTHIN;
        else return null;
    }

    @Override
    public int getCargosGroupedByProductNumRows() {
        return Math.max(tableRows.size(), 9);
    }

    private boolean in(int index, int... indexes) {
        boolean result = false;
        for (int i = 0; i < indexes.length; i++) {
            result = result || (index == indexes[i]);
        }
        return result;
    }

    private List<CargoTableRow> getCargoTableRows(List<Cargo> cargos) {
        List<CargoCustomsCodeDto> cargoCustomsCodes = new ArrayList<>();
        List<CargoTableRow> cargoTableRows = new ArrayList<>();
        var incomeCargos = cargos.stream().collect(Collectors.groupingBy(Cargo::getIncomeCargo));

        for (Map.Entry<IncomeCargo, List<Cargo>> entry : incomeCargos.entrySet()) {
            var incomeCargo = entry.getKey();
            var cargoss = entry.getValue();
            var weight = incomeCargo.getTotalWeight();
            if (incomeCargo.isGroupCargo()) {
                weight = incomeCargo.getTotalWeight() / incomeCargo.getQtyInGroup();
                weight *= cargoss.size();
            }

            var cargoProductDto = CargoCustomsCodeDto.builder()
                    .product(incomeCargo.getProduct().getName())
                    .customsCode(incomeCargo.getCustomCode().getCode())
                    .customsCost(incomeCargo.getCustomCode().getTotalPrice())
                    .customsUnit(incomeCargo.getCustomCode().getUnit())
                    .quantity(cargoss.size())
                    .weight(weight)
                    .build();
            cargoCustomsCodes.add(cargoProductDto);
        }

        var cargoCustomsCodeMap = cargoCustomsCodes.stream()
                .collect(Collectors.groupingBy(CargoCustomsCodeDto::getCustomsCode));

        for (Map.Entry<String, List<CargoCustomsCodeDto>> entry : cargoCustomsCodeMap.entrySet()) {
            var cargoCustCodes = entry.getValue();
            var cargoCustCode = cargoCustCodes.stream().findFirst().get();
            var cargoTableRow = CargoTableRow.builder()
                    .product(cargoCustCode.getProduct())
                    .customsCoda(entry.getKey())
                    .quantity(cargoCustCodes.stream().mapToInt(CargoCustomsCodeDto::getQuantity).sum())
                    .weight(cargoCustCodes.stream().mapToDouble(CargoCustomsCodeDto::getWeight).sum())
                    .build();
            if (cargoCustCode.getCustomsUnit().equals(Unit.THING)) {
                cargoTableRow.setUnitPrice(cargoCustCode.getCustomsCost());
                cargoTableRow.setTotalPrice(cargoTableRow.getQuantity() * cargoTableRow.getUnitPrice());
            } else {
                cargoTableRow.setTotalPrice(cargoTableRow.getWeight() * cargoCustCode.getCustomsCost() / 1000);
                cargoTableRow.setUnitPrice(cargoTableRow.getTotalPrice() / cargoTableRow.getQuantity());
            }
            cargoTableRows.add(cargoTableRow);
        }

        return cargoTableRows;
    }

    private Object valueAtRearrangedReport(int columnIndex, int rowIndex) {
        if (columnIndex == 1) return rowIndex + 1;
        else if (columnIndex == 2) return tableRows.size() > rowIndex ? tableRows.get(rowIndex).getProduct() : null;
        else if (columnIndex == 3) return tableRows.size() > rowIndex ? tableRows.get(rowIndex).getCustomsCoda() : null;
        else if (columnIndex == 4) return tableRows.size() > rowIndex ? tableRows.get(rowIndex).getQuantity() : null;
        else if (columnIndex == 5)
            return tableRows.size() > rowIndex ? toBigDecimal(tableRows.get(rowIndex).getWeight()) : null;
        else if (columnIndex == 6)
            return tableRows.size() > rowIndex ? toBigDecimal(tableRows.get(rowIndex).getUnitPrice()) : null;
        else if (columnIndex == 7)
            return tableRows.size() > rowIndex ? toBigDecimal(tableRows.get(rowIndex).getTotalPrice()) : null;
        else return null;
    }

    private int totalQuantity() {
        return tableRows.stream().mapToInt(CargoTableRow::getQuantity).sum();
    }

    private double totalWeight() {
        return BigDecimal.valueOf(tableRows.stream().mapToDouble(CargoTableRow::getWeight).sum())
                .setScale(2, RoundingMode.HALF_EVEN).doubleValue();
    }

    private double totalGross() {
        return BigDecimal.valueOf(totalWeight()).add(BigDecimal.valueOf(truckWeight()))
                .setScale(2, RoundingMode.HALF_EVEN).doubleValue();
    }

    private double totalPrice() {
        return BigDecimal.valueOf(tableRows.stream().mapToDouble(CargoTableRow::getTotalPrice).sum())
                .setScale(2, RoundingMode.HALF_EVEN).doubleValue();
    }

    private String truckNumber() {
        return road.getTruck() != null ? road.getTruck().getNumber() : "";
    }

    private Double truckWeight() {
        return road.getTruck() != null ? road.getTruck().getWeight() : 0.0;
    }

    private double toBigDecimal(double value) {
        return BigDecimal.valueOf(value).setScale(2, RoundingMode.HALF_EVEN).doubleValue();
    }

}
