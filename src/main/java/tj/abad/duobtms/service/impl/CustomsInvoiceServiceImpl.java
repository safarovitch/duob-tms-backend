package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.service.excel.CustomsInvoiceService;
import tj.abad.duobtms.service.excel.ExcelFillerManager;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class CustomsInvoiceServiceImpl implements CustomsInvoiceService {

    private final ExcelFillerManager excelFillerManager;

    @Override
    public void generateInvoice() throws IOException {
        excelFillerManager.createExcelFile();
    }
}
