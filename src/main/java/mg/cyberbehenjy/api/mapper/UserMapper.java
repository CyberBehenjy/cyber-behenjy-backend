package mg.cyberbehenjy.api.mapper;

import mg.cyberbehenjy.api.entity.CyberCafe;
import mg.cyberbehenjy.api.entity.User;
import mg.cyberbehenjy.api.dto.user.response.UserResponse;
import mg.cyberbehenjy.api.repository.model.JUser;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toDomain(JUser source) {
        CyberCafe cyberCafe = null;
        if (source.getCyberCafe() != null) {
            cyberCafe = CyberCafe.builder()
                    .id(source.getCyberCafe().getId())
                    .name(source.getCyberCafe().getName())
                    .createdAt(source.getCyberCafe().getCreatedAt())
                    .build();
        }

        return User.builder()
                .id(source.getId())
                .cyberCafe(cyberCafe)
                .reference(source.getReference())
                .firstName(source.getFirstName())
                .lastName(source.getLastName())
                .email(source.getEmail())
                .role(source.getRole())
                .password(source.getPassword())
                .createdAt(source.getCreatedAt())
                .build();
    }

    public UserResponse toResponse(User source) {
        return new UserResponse(
                source.getId(),
                source.getCyberCafe() == null ? null : source.getCyberCafe().getId(),
                source.getReference(),
                source.getFirstName(),
                source.getLastName(),
                source.getEmail(),
                source.getRole(),
                source.getCreatedAt()
        );
    }
}
