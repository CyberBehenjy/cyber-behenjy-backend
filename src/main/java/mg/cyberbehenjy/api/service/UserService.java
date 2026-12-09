package mg.cyberbehenjy.api.service;

import mg.cyberbehenjy.api.entity.User;
import mg.cyberbehenjy.api.exception.NotFoundException;
import mg.cyberbehenjy.api.mapper.UserMapper;
import mg.cyberbehenjy.api.repository.UserRepository;
import mg.cyberbehenjy.api.repository.model.JUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public User getById(UUID id) {
        return userMapper.toDomain(getOrThrow(id));
    }

    public List<User> getAll() {
        return userRepository.findAll().stream()
                .map(userMapper::toDomain)
                .toList();
    }

    private JUser getOrThrow(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User Not Found: " + id + "."));
    }
}
