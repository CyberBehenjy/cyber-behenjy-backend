package mg.cyberbehenjy.api.entity;

import mg.cyberbehenjy.api.entity.enums.UserRoleEnum;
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
public class User {

    private UUID id;
    private CyberCafe cyberCafe;
    private String reference;
    private String firstName;
    private String lastName;
    private String email;
    private UserRoleEnum role;
    private String password;
    private Instant createdAt;
}
