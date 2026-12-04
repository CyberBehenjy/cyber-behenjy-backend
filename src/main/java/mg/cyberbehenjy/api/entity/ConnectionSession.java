package mg.cyberbehenjy.api.entity;

import mg.cyberbehenjy.api.entity.enums.SessionStatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ConnectionSession {

    private UUID id;
    private User user;
    private Client client;
    private IdentificationCard identificationCard;
    private Tariff tariff;
    private Instant startTime;
    private Instant endTime;
    private Integer plannedDuration;
    private SessionStatusEnum status;
    private Instant createdAt;
}
