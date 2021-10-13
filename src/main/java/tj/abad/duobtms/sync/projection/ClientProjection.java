package tj.abad.duobtms.sync.projection;

import org.springframework.beans.factory.annotation.Value;

public interface ClientProjection extends CommonProjection {
    Long getId();

    double getBalance();

    String getBirthdate();

    String getAddress();

    String getPhoneNumber();

    String getName();

    String getUsername();

    String getCode();

    default String getPassword() {
        return null;
    };

    String getAvatar();

    @Value(value = "#{@clientUtils.getPlaceNumber(target.clientIncomeCargos)}")
    double getPlaceNumber();
}
