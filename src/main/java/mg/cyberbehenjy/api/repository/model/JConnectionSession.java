package mg.cyberbehenjy.api.repository.model;

import mg.cyberbehenjy.api.entity.enums.SessionStatusEnum;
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

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "connection_session")
@Getter
@Setter
@NoArgsConstructor
public class JConnectionSession {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "session_id", nullable = false)
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "session_user_id", nullable = false)
    private JUser user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "session_client_id", nullable = false)
    private JClient client;

    @ManyToOne(optional = false)
    @JoinColumn(name = "session_identification_card_id", nullable = false)
    private JIdentificationCard identificationCard;

    @ManyToOne(optional = false)
    @JoinColumn(name = "session_tariff_id", nullable = false)
    private JTariff tariff;

    @Column(name = "session_start_time")
    private Instant startTime;

    @Column(name = "session_end_time")
    private Instant endTime;

    @Column(name = "session_planned_duration", nullable = false)
    private Integer plannedDuration;

    @Enumerated(EnumType.STRING)
    @Column(name = "session_status", nullable = false, length = 20)
    private SessionStatusEnum status;

    @Column(name = "session_created_at", nullable = false)
    private Instant createdAt;
}
