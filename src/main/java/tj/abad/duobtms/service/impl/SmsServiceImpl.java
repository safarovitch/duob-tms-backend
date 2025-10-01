package tj.abad.duobtms.service.impl;

//import com.github.mikesafonov.smpp.api.SenderManager;
//import com.github.mikesafonov.smpp.core.dto.Message;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.service.SmsService;

@Slf4j
@Service
public class SmsServiceImpl implements SmsService {
    //    private final SenderManager senderManager;
    private static final String COMPANY_NAME = "DUOB-TMS";


//    public SmsServiceImpl(SenderManager senderManager) {
//        this.senderManager = senderManager;
//    }

//    @Override
//    public boolean send(String text, String messageId, String phone) {
//        var message = Message
//                .datagram(text)
//                .messageId(messageId)
//                .from(COMPANY_NAME)
//                .to(phone)
//                .build();
//        var response = senderManager.getClient().send(message);
//        return response.isSuccess();
//    }

    @Override
    public boolean send(String text, String messageId, String phone) {
        System.out.println("yrdy");
        return true;
    }
}
