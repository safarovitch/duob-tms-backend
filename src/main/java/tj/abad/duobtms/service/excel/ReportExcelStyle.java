package tj.abad.duobtms.service.excel;

import org.apache.poi.ss.usermodel.*;

import static org.apache.poi.ss.usermodel.Font.U_SINGLE;

public class ReportExcelStyle extends ExcelStyle {
    public static final String FONT_NAME = "Times New Roman";
    public final CellStyle csTopBorder = style(CellStyleAdapter.builder()
            .borderTop(BorderStyle.MEDIUM)
            .build());
    public final CellStyle csBottomBorder = style(CellStyleAdapter.builder()
            .borderBottom(BorderStyle.MEDIUM)
            .build());
    public final CellStyle csRightBorder = style(CellStyleAdapter.builder()
            .borderRight(BorderStyle.MEDIUM)
            .build());
    public final CellStyle csLeftBorder = style(CellStyleAdapter.builder()
            .borderLeft(BorderStyle.MEDIUM)
            .build());
    public final CellStyle csAroundBorderTHIN = style(CellStyleAdapter.builder()
            .borderTop(BorderStyle.THIN)
            .borderLeft(BorderStyle.THIN)
            .borderRight(BorderStyle.THIN)
            .borderBottom(BorderStyle.THIN)
            .build());
    private final Font csfTitle = font(FontAdapter.builder()
            .fontName(FONT_NAME)
            .fontHeightInPoints((short) 18)
            .bold(true)
            .build());
    ////////////////////// STYLES ///////////////////////////
    public final CellStyle csTitle = style(CellStyleAdapter.builder()
            .font(csfTitle)
            .horizontalAlignment(HorizontalAlignment.CENTER)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .build());
    private final Font csf11b = font(FontAdapter.builder()
            .fontName(FONT_NAME)
            .fontHeightInPoints((short) 11)
            .bold(true)
            .build());
    public final CellStyle csCBSmall = style(CellStyleAdapter.builder()
            .font(csf11b)
            .horizontalAlignment(HorizontalAlignment.CENTER)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .build());
    public final CellStyle csBSmall = style(CellStyleAdapter.builder()
            .font(csf11b)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .build());
    //////////  Small  //////////////
    private final Font csf11 = font(FontAdapter.builder()
            .fontName(FONT_NAME)
            .fontHeightInPoints((short) 11)
            .bold(false)
            .build());
    //////////  Small  //////////////
    public final CellStyle csLBSmall = style(CellStyleAdapter.builder()
            .font(csf11)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .build());
    public final CellStyle csLBSmallBorderTop = style(CellStyleAdapter.builder()
            .font(csf11)
            .borderTop(BorderStyle.MEDIUM)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .build());
    public final CellStyle csLBSmallBorderTHIN = style(CellStyleAdapter.builder()
            .font(csf11)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .borderTop(BorderStyle.THIN)
            .borderLeft(BorderStyle.THIN)
            .borderRight(BorderStyle.THIN)
            .borderBottom(BorderStyle.THIN)
            .build());
    public final CellStyle csLBBorderLTSmall = style(CellStyleAdapter.builder()
            .font(csf11)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .borderTop(BorderStyle.MEDIUM)
            .borderLeft(BorderStyle.MEDIUM)
            .build());
    public final CellStyle csLBBorderLSmall = style(CellStyleAdapter.builder()
            .font(csf11)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .borderLeft(BorderStyle.MEDIUM)
            .build());
    public final CellStyle csLBBorderLBSmall = style(CellStyleAdapter.builder()
            .font(csf11)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .borderBottom(BorderStyle.MEDIUM)
            .borderLeft(BorderStyle.MEDIUM)
            .build());
    private final Font csf11bUL = font(FontAdapter.builder()
            .fontName(FONT_NAME)
            .fontHeightInPoints((short) 11)
            .bold(true)
            .underline(U_SINGLE)
            .build());
    public final CellStyle csCBUnderLineSmall = style(CellStyleAdapter.builder()
            .font(csf11bUL)
            .horizontalAlignment(HorizontalAlignment.CENTER)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .build());
    ////////// Medium ////////////
    private final Font csf12b = font(FontAdapter.builder()
            .fontName(FONT_NAME)
            .fontHeightInPoints((short) 12)
            .bold(true)
            .build());
    public final CellStyle csBUMedium = style(CellStyleAdapter.builder()
            .font(csf12b)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .build());
    public final CellStyle csBUMediumBorder = style(CellStyleAdapter.builder()
            .font(csf12b)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .borderTop(BorderStyle.THIN)
            .borderLeft(BorderStyle.THIN)
            .borderRight(BorderStyle.THIN)
            .borderBottom(BorderStyle.THIN)
            .build());
    private final Font csf12bUL = font(FontAdapter.builder()
            .fontName(FONT_NAME)
            .fontHeightInPoints((short) 12)
            .bold(true)
            .underline(U_SINGLE)
            .build());
    ////////  Medium  //////////
    public final CellStyle csBUnderLineMedium = style(CellStyleAdapter.builder()
            .font(csf12bUL)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .build());
    ////////// Large ////////////
    private final Font csf14b = font(FontAdapter.builder()
            .fontName(FONT_NAME)
            .fontHeightInPoints((short) 14)
            .bold(true)
            .build());
    ////////Large////////////
    public final CellStyle csCLarge = style(CellStyleAdapter.builder()
            .font(csf14b)
            .verticalAlignment(VerticalAlignment.CENTER)
            .build());
    public final CellStyle csCCLarge = style(CellStyleAdapter.builder()
            .font(csf14b)
            .horizontalAlignment(HorizontalAlignment.CENTER)
            .verticalAlignment(VerticalAlignment.CENTER)
            .wrapText(true)
            .build());
    public final CellStyle csCCLargeBorder = style(CellStyleAdapter.builder()
            .font(csf14b)
            .horizontalAlignment(HorizontalAlignment.CENTER)
            .verticalAlignment(VerticalAlignment.CENTER)
            .borderTop(BorderStyle.THIN)
            .borderLeft(BorderStyle.THIN)
            .borderRight(BorderStyle.THIN)
            .borderBottom(BorderStyle.THIN)
            .wrapText(true)
            .build());
    private final Font csf14bUL = font(FontAdapter.builder()
            .fontName(FONT_NAME)
            .fontHeightInPoints((short) 14)
            .bold(true)
            .underline(U_SINGLE)
            .build());
    public final CellStyle csCBLargeBoldUnderLine = style(CellStyleAdapter.builder()
            .font(csf14bUL)
            .horizontalAlignment(HorizontalAlignment.CENTER)
            .verticalAlignment(VerticalAlignment.BOTTOM)
            .build());

    public ReportExcelStyle(Workbook workbook) {
        super(workbook);
    }

}
