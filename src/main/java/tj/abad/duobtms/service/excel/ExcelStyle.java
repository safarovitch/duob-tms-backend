package tj.abad.duobtms.service.excel;

import lombok.*;
import org.apache.poi.ss.usermodel.*;

import java.util.List;

public abstract class ExcelStyle {
    private final Workbook workbook;
    private DataFormat df;

    public ExcelStyle(Workbook workbook) {
        this.workbook = workbook;
        df = workbook.createDataFormat();
    }

    public final CellStyle style(CellStyleAdapter cellStyleAdapter) {
        var cellStyle = workbook.createCellStyle();
        if (cellStyleAdapter == null) {
            return cellStyle;
        }

        if (cellStyleAdapter.getCloneStyleFrom() != null)
            cellStyle.cloneStyleFrom(cellStyleAdapter.getCloneStyleFrom());

        if (cellStyleAdapter.getDataFormat() != null) cellStyle.setDataFormat(cellStyleAdapter.getDataFormat());

        if (cellStyleAdapter.getFont() != null) cellStyle.setFont(cellStyleAdapter.getFont());

        if (cellStyleAdapter.getHidden() != null) cellStyle.setHidden(cellStyleAdapter.getHidden());


        if (cellStyleAdapter.getLocked() != null) cellStyle.setLocked(cellStyleAdapter.getLocked());


        if (cellStyleAdapter.getQuotePrefix() != null)
            cellStyle.setQuotePrefixed(cellStyleAdapter.getQuotePrefix());


        if (cellStyleAdapter.getHorizontalAlignment() != null)
            cellStyle.setAlignment(cellStyleAdapter.getHorizontalAlignment());


        if (cellStyleAdapter.getVerticalAlignment() != null)
            cellStyle.setVerticalAlignment(cellStyleAdapter.getVerticalAlignment());


        if (cellStyleAdapter.getWrapText() != null) cellStyle.setWrapText(cellStyleAdapter.getWrapText());


        if (cellStyleAdapter.getRotation() != null) cellStyle.setRotation(cellStyleAdapter.getRotation());


        if (cellStyleAdapter.getIndention() != null) cellStyle.setIndention(cellStyleAdapter.getIndention());


        if (cellStyleAdapter.getBorderLeft() != null) cellStyle.setBorderLeft(cellStyleAdapter.getBorderLeft());


        if (cellStyleAdapter.getBorderRight() != null) cellStyle.setBorderRight(cellStyleAdapter.getBorderRight());


        if (cellStyleAdapter.getBorderTop() != null) cellStyle.setBorderTop(cellStyleAdapter.getBorderTop());


        if (cellStyleAdapter.getBorderBottom() != null) cellStyle.setBorderBottom(cellStyleAdapter.getBorderBottom());


        if (cellStyleAdapter.getLeftBorderColor() != null)
            cellStyle.setLeftBorderColor(cellStyleAdapter.getLeftBorderColor().getIndex());


        if (cellStyleAdapter.getRightBorderColor() != null)
            cellStyle.setRightBorderColor(cellStyleAdapter.getRightBorderColor().getIndex());


        if (cellStyleAdapter.getTopBorderColor() != null)
            cellStyle.setTopBorderColor(cellStyleAdapter.getTopBorderColor().getIndex());


        if (cellStyleAdapter.getBottomBorderColor() != null)
            cellStyle.setBottomBorderColor(cellStyleAdapter.getBottomBorderColor().getIndex());


        if (cellStyleAdapter.getFillPatternType() != null)
            cellStyle.setFillPattern(cellStyleAdapter.getFillPatternType());


        if (cellStyleAdapter.getFillBackgroundColor() != null)
            cellStyle.setFillBackgroundColor(cellStyleAdapter.getFillBackgroundColor().getIndex());


        if (cellStyleAdapter.getFillForegroundColor() != null)
            cellStyle.setFillForegroundColor(cellStyleAdapter.getFillForegroundColor().getIndex());


        if (cellStyleAdapter.getShrinkToFit() != null) cellStyle.setShrinkToFit(cellStyleAdapter.getShrinkToFit());


        return cellStyle;
    }

    public final Font font(FontAdapter fontAdapter) {
        Font font = workbook.createFont();
        if (fontAdapter == null) {
            return font;
        }

        if (fontAdapter.getFontName() != null)
            font.setFontName(fontAdapter.getFontName());


        if (fontAdapter.getBold() != null) {
            font.setBold(fontAdapter.getBold());
        }

        if (fontAdapter.getFontHeightInPoints() != null) {
            font.setFontHeightInPoints(fontAdapter.getFontHeightInPoints());
        }

        if (fontAdapter.getFontHeight() != null) {
            font.setFontHeight(fontAdapter.getFontHeight());
        }

        if (fontAdapter.getItalic() != null) {
            font.setItalic(fontAdapter.getItalic());
        }

        if (fontAdapter.getStrikeout() != null) {
            font.setStrikeout(fontAdapter.getStrikeout());
        }

        if (fontAdapter.getOffset() != null) {
            font.setTypeOffset(fontAdapter.getOffset());
        }

        if (fontAdapter.getUnderline() != null) {
            font.setUnderline(fontAdapter.getUnderline());
        }

        if (fontAdapter.getCharset() != null) {
            font.setCharSet(fontAdapter.getCharset());
        }

        if (fontAdapter.getFontName() != null) {
            font.setFontName(fontAdapter.getFontName());
        }

        return font;
    }

    Short format(String format){
        return df.getFormat(format);
    }

    @Setter
    @Getter
    @Builder
    static class CellStyleAdapter {

        private Short dataFormat;
        private Font font;
        private Boolean hidden;
        private Boolean locked;
        private Boolean quotePrefix;
        private HorizontalAlignment horizontalAlignment;
        private VerticalAlignment verticalAlignment;
        private Boolean wrapText;
        private Short rotation;
        private Short indention;
        private BorderStyle borderLeft;
        private BorderStyle borderRight;
        private BorderStyle borderTop;
        private BorderStyle borderBottom;
        private IndexedColors leftBorderColor;
        private IndexedColors rightBorderColor;
        private IndexedColors topBorderColor;
        private IndexedColors bottomBorderColor;
        private FillPatternType fillPatternType;
        private IndexedColors fillBackgroundColor;
        private IndexedColors fillForegroundColor;
        private List<IndexedColors> listOfFillForegroundColor;
        private Boolean shrinkToFit;
        private CellStyle cloneStyleFrom;
    }

    @Setter
    @Getter
    @Builder
    static class FontAdapter {
        private String fontName;
        private Boolean bold;
        private Short fontHeightInPoints;
        private Short fontHeight;
        private Boolean italic;
        private Boolean strikeout;
        private Short offset;
        private Byte underline;
        private Integer charset;
    }
}




