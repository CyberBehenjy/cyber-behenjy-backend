package mg.cyberbehenjy.api.repository.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "tariff")
@Getter
@Setter
@NoArgsConstructor
public class JTariff {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "tariff_id", nullable = false)
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "tariff_cyber_id", nullable = false)
    private JCyberCafe cyberCafe;

    @Column(name = "tariff_hourly_rate", nullable = false, precision = 19, scale = 6)
    private BigDecimal hourlyRate;

    @Column(name = "tariff_effective_from", nullable = false)
    private Instant effectiveFrom;
}
