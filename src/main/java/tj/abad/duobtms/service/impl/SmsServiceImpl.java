package tj.abad.duobtms.service.impl;

import com.github.mikesafonov.smpp.api.SenderManager;
import com.github.mikesafonov.smpp.core.dto.Message;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.service.SmsService;

@Slf4j
@Service
public class SmsServiceImpl implements SmsService {
    private final SenderManager senderManager;

    public SmsServiceImpl(SenderManager senderManager) {
        this.senderManager = senderManager;
    }

    @Override
    public boolean send(Message message) {
        var response = senderManager.getClient().send(message);
        return response.isSuccess();
    }
}
