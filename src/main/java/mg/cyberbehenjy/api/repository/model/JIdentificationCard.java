package mg.cyberbehenjy.api.repository.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "identification_card", uniqueConstraints = @UniqueConstraint(
        name = "uq_identification_card_code_per_cyber",
        columnNames = {"identification_card_cyber_id", "identification_card_code"}
))
@Getter
@Setter
@NoArgsConstructor
public class JIdentificationCard {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "identification_card_id", nullable = false)
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "identification_card_cyber_id", nullable = false)
    private JCyberCafe cyberCafe;

    @Column(name = "identification_card_code", nullable = false, length = 10)
    private String code;
}
