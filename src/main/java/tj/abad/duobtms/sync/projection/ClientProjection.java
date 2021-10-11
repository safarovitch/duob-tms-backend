package tj.abad.duobtms.sync.projection;

public interface ClientProjection extends CommonProjection {

    double getBalance();

    double getPlaceNumber();

    double getAmount();

    String getBirthdate();

    String getAddress();

    String getPhoneNumber();

    String getName();

    String getUsername();

    String getCode();

    String getPassword();

    String getAvatar();
}
