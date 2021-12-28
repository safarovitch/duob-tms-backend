package tj.abad.duobtms.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.service.SmsService;

@Slf4j
@Service
public class SmsServiceImpl implements SmsService {
    @Override
    public boolean send(String phoneNumber, String body) {
        log.info("sent {} to {}", phoneNumber, body);
        return true;
    }
}
