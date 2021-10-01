package tj.abad.duobtms.sync.projection;

public interface ClientProjection extends CommonProjection {

    double getBalance();

    double getPlaceNumber();

    double getAmount();

    String getBirthdate();

    String getAddress();

    String getPhoneNumber();
}
