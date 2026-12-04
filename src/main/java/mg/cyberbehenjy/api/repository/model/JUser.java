package mg.cyberbehenjy.api.repository.model;

import mg.cyberbehenjy.api.entity.enums.UserRoleEnum;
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
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "app_user", uniqueConstraints = @UniqueConstraint(
        name = "uq_app_user_ref_per_cyber",
        columnNames = {"user_cyber_id", "user_ref"}
))
@Getter
@Setter
@NoArgsConstructor
public class JUser {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_id", nullable = false)
    private UUID id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_cyber_id", nullable = false)
    private JCyberCafe cyberCafe;

    @Column(name = "user_ref", nullable = false, length = 255)
    private String reference;

    @Column(name = "user_firstname", nullable = false, length = 255)
    private String firstName;

    @Column(name = "user_lastname", nullable = false, length = 255)
    private String lastName;

    @Column(name = "user_email", nullable = false, length = 255)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_role", nullable = false, length = 20)
    private UserRoleEnum role;

    @Column(name = "user_password", nullable = false, length = 255)
    private String password;

    @Column(name = "user_created_at", nullable = false)
    private Instant createdAt;
}
