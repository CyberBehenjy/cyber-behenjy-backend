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

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "client", uniqueConstraints = @UniqueConstraint(
        name = "uq_client_name_per_cyber",
        columnNames = {"client_cyber_id", "client_name"}
))
@Getter
@Setter
@NoArgsConstructor
public class JClient {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "client_id", nullable = false)
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "client_cyber_id", nullable = false)
    private JCyberCafe cyberCafe;

    @Column(name = "client_name", nullable = false, length = 255)
    private String name;

    @Column(name = "client_created_at", nullable = false)
    private Instant createdAt;
}
