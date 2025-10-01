package tj.abad.duobtms.sync.projection;

public interface ClientProjection extends CommonProjection {

    double getBalance();

    String getBirthdate();

    String getAddress();

    String getPhoneNumber();

    String getName();

    String getUsername();

    String getCode();

    default String getPassword() {
        return null;
    }

    String getAvatar();
}
