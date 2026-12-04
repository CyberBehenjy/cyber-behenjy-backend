package mg.cyberbehenjy.api.repository.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "cybercafe")
@Getter
@Setter
@NoArgsConstructor
public class JCyberCafe {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "cyber_id", nullable = false)
    private UUID id;

    @Column(name = "cyber_name", nullable = false, unique = true, length = 255)
    private String name;

    @Column(name = "cyber_created_at", nullable = false)
    private Instant createdAt;
}
