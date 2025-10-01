package tj.abad.duobtms.database.model;

import lombok.*;

import javax.persistence.*;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@Table(name = "notifications")
@Entity
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime createdDate;

    @Column(name = "message")
    private String message;

    private Long receiverId;

    private String receiverCode;

    private String phoneNumber;

    @Enumerated(EnumType.ORDINAL)
    private NotificationType type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee sender;
    private boolean received;
    private String messageId;

    @Builder(builderMethodName = "notificationBuilder")
    public Notification(Long id, LocalDateTime createdDate, String message, Long receiverId, String receiverCode,
                        String phoneNumber, NotificationType type, Employee sender, boolean received, String messageId) {
        this.id = id;
        this.createdDate = createdDate;
        this.message = message;
        this.receiverId = receiverId;
        this.receiverCode = receiverCode;
        this.phoneNumber = phoneNumber;
        this.type = type;
        this.sender = sender;
        this.received = received;
        this.messageId = messageId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public String toString() {
        return "Notification{" +
                "message='" + message + '\'' +
                '}';
    }
}