package mg.cyberbehenjy.api.repository.model;

import mg.cyberbehenjy.api.entity.enums.PaymentModeEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "payment")
@Getter
@Setter
@NoArgsConstructor
public class JPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "payment_id", nullable = false)
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "payment_session_id", nullable = false)
    private JConnectionSession session;

    @ManyToOne(optional = false)
    @JoinColumn(name = "payment_user_id", nullable = false)
    private JUser user;

    @Column(name = "payment_amount", nullable = false, precision = 19, scale = 6)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_mode", nullable = false, length = 20)
    private PaymentModeEnum mode;

    @Column(name = "payment_created_at", nullable = false)
    private Instant createdAt;
}
