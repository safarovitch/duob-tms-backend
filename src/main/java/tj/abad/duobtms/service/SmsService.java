package tj.abad.duobtms.service;

public interface SmsService {
  boolean send(String phoneNumber, String body);
}
