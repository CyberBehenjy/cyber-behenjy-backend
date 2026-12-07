package mg.cyberbehenjy.api.dto.user.response;

import mg.cyberbehenjy.api.entity.enums.UserRoleEnum;

import java.time.Instant;
import java.util.UUID;

public record UserResponse(
        UUID id,
        UUID cyberCafeId,
        String reference,
        String firstName,
        String lastName,
        String email,
        UserRoleEnum role,
        Instant createdAt
) {
}
