package mg.cyberbehenjy.api.entity;

import mg.cyberbehenjy.api.entity.enums.PaymentModeEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    private UUID id;
    private ConnectionSession session;
    private User user;
    private BigDecimal amount;
    private PaymentModeEnum mode;
    private Instant createdAt;
}
