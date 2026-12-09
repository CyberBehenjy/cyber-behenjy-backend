package mg.cyberbehenjy.api.service;

import mg.cyberbehenjy.api.entity.User;
import mg.cyberbehenjy.api.exception.NotFoundException;
import mg.cyberbehenjy.api.mapper.UserMapper;
import mg.cyberbehenjy.api.repository.UserRepository;
import mg.cyberbehenjy.api.repository.model.JUser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(userRepository, userMapper);
    }

    @Test
    void shouldReturnMappedUserWhenUserExists() {
        UUID userId = UUID.randomUUID();
        JUser persistenceUser = new JUser();
        User mappedUser = User.builder().id(userId).email("user@test.com").build();

        when(userRepository.findById(userId)).thenReturn(Optional.of(persistenceUser));
        when(userMapper.toDomain(persistenceUser)).thenReturn(mappedUser);

        User result = userService.getById(userId);

        assertSame(mappedUser, result);
        verify(userRepository).findById(userId);
        verify(userMapper).toDomain(persistenceUser);
    }

    @Test
    void shouldThrowNotFoundExceptionWhenUserDoesNotExist() {
        UUID userId = UUID.randomUUID();
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> userService.getById(userId)
        );

        assertEquals("User Not Found: " + userId + ".", exception.getMessage());
        verify(userRepository).findById(userId);
        verify(userMapper, never()).toDomain(org.mockito.ArgumentMatchers.any());
    }
}
