package mg.cyberbehenjy.api.entity;

import lombok.Getter;
import lombok.AllArgsConstructor;
import lombok.Builder;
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
public class Tariff {

    private UUID id;
    private CyberCafe cyberCafe;
    private BigDecimal hourlyRate;
    private Instant effectiveFrom;
}
