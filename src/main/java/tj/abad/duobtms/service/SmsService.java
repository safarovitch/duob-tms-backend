package tj.abad.duobtms.service;

import com.github.mikesafonov.smpp.core.dto.Message;

public interface SmsService {
  boolean send(Message message);
}
