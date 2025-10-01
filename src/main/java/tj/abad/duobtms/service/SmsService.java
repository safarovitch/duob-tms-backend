package tj.abad.duobtms.service;

public interface SmsService {
    boolean send(String text, String messageId, String phone);
}
