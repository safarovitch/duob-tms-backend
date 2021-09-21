package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.Column;
import java.util.Date;

public interface TruckProjection {
    Long getId();
//
//    boolean isDeleted();
//
//    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy", timezone="Asia/Dushanbe")
//    Date getCreatedDate();
//
//    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy", timezone="Asia/Dushanbe")
//    Date getUpdatedDate();

//    Double getTankCapacity();
//    Double getLiftingCapacity();
    String getNumber();
//    Double getTotalBodyCapacity();
//    double getResidueOfTank();
}
