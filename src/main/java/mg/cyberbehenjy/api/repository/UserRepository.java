package mg.cyberbehenjy.api.repository;

import mg.cyberbehenjy.api.repository.model.JUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface UserRepository extends JpaRepository<JUser, UUID> {
}
