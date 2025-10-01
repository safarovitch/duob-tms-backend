package tj.abad.duobtms.controller;

import ch.qos.logback.core.net.server.Client;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tj.abad.duobtms.database.projection.NotificationPrivatedResponse;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.NotificationRequest;
import tj.abad.duobtms.response.NotificationResponse;
import tj.abad.duobtms.service.NotificationService;
import tj.abad.duobtms.utils.SessionUtils;

@RequiredArgsConstructor
@RestController
@RequestMapping("notifications")
public class NotificationController {
    private final NotificationService notificationService;

    @GetMapping("/all/{clientId}")
    public Page<NotificationResponse> getAllByClientId(@PathVariable(required = false) Long clientId, GetAllRequestParams requestParams) {
        return notificationService.getAllByClientId(requestParams, clientId);
    }

    @GetMapping("/all")
    public Page<NotificationResponse> getAll(GetAllRequestParams requestParams) {
        var currentUser = SessionUtils.currentUser();
        if (currentUser != null) {
            return notificationService.getAllByClientId(requestParams, currentUser.getId());
        }
        return Page.empty();
    }

    @GetMapping("/all/privated-messages")
    public Page<NotificationPrivatedResponse> getAllPrivatedMessage(GetAllRequestParams requestParams) {
        return notificationService.getAllForAdmin(requestParams);
    }

    @GetMapping("/cargo-arrival")
    public ResponseEntity sendCargoArrival() {
        notificationService.cargoArrival();
        return ResponseEntity.accepted().build();
    }

    @GetMapping("/expired-cargo-storage")
    public ResponseEntity sendExpiredCargoStorage() {
        notificationService.expiredCargoStorage();
        return ResponseEntity.accepted().build();

    }

    @PostMapping("/send-privated-message")
    public ResponseEntity sendPrivatedMessage(@RequestBody NotificationRequest request) {
        notificationService.privatedMessage(request);
        return ResponseEntity.accepted().build();
    }
}
