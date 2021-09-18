package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;

public interface DriverProjection {
    Long getId();

//    boolean isDeleted();
//
//    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy", timezone="Asia/Dushanbe")
//    Date getCreatedDate();
//
//    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd.MM.yyyy", timezone="Asia/Dushanbe")
//    Date getUpdatedDate();

    String getName();
//    String getPhoneNumber();
//    String getAddress();
}
