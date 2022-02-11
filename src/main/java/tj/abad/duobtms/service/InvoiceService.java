package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.request.CreateInvoiceRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.UpdateInvoiceRequest;
import tj.abad.duobtms.response.InvoiceProjection;
import tj.abad.duobtms.response.RoadForInvoiceProjection;

import java.util.List;

public interface InvoiceService {
    InvoiceProjection create(CreateInvoiceRequest invoiceRequest);

    InvoiceProjection copy(Long invoiceId);

    InvoiceProjection update(UpdateInvoiceRequest invoiceRequest);

    InvoiceProjection getById(Long id);

    Page<InvoiceProjection> getAll(GetAllRequestParams requestParams);

    List<RoadForInvoiceProjection> getAllRoadsWithoutInvoice();
}
