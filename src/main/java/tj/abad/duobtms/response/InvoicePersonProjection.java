package tj.abad.duobtms.response;

import tj.abad.duobtms.database.model.InvoicePersonType;

public interface InvoicePersonProjection {
    Long getId();

    String getName();

    String getInn();

    String getAddress();

    String getCountry();

    InvoicePersonType getType();

}
