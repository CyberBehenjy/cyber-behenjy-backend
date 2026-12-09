package mg.cyberbehenjy.api.controller;

import jakarta.transaction.Transactional;
import mg.cyberbehenjy.api.entity.enums.UserRoleEnum;
import mg.cyberbehenjy.api.repository.UserRepository;
import mg.cyberbehenjy.api.repository.model.JCyberCafe;
import mg.cyberbehenjy.api.repository.model.JUser;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.Instant;
import java.util.UUID;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Testcontainers
@SpringBootTest
@AutoConfigureMockMvc
class UserControllerIntegrationTest {

    @Container
    static final PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:16-alpine");

    @DynamicPropertySource
    static void configureDatasource(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @BeforeEach
    void cleanUsers() {
        userRepository.deleteAll();
    }

    @Test
    @Transactional
    void shouldReturnUserWhenUserExists() throws Exception {
        JUser user = saveUser();

        mockMvc.perform(get("/api/users/{id}", user.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data.id", is(user.getId().toString())))
                .andExpect(jsonPath("$.data.email", is("rakoto@gmail.com")));
    }


    @Test
    void shouldReturnNotFoundWhenUserDoesNotExist() throws Exception {
        UUID unknownId = UUID.randomUUID();

        mockMvc.perform(get("/api/users/{id}", unknownId))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.message", is("User Not Found: " + unknownId + ".")))
                .andExpect(jsonPath("$.path", is("/api/users/" + unknownId)));
    }

    @Test
    void shouldReturnBadRequestWhenIdIsNotUuid() throws Exception {
        mockMvc.perform(get("/api/users/{id}", "not-a-uuid"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status", is(400)))
                .andExpect(jsonPath("$.message", is("Parameter 'id' must be of type UUID.")));
    }

    private JUser saveUser() {
        JCyberCafe cyberCafe = new JCyberCafe();
        cyberCafe.setName("Cyber Behenjy");
        cyberCafe.setCreatedAt(Instant.now());
        entityManager.persist(cyberCafe);

        JUser user = new JUser();
        user.setCyberCafe(cyberCafe);
        user.setReference("USR-001");
        user.setFirstName("Rakoto");
        user.setLastName("Randria");
        user.setEmail("rakoto@gmail.com");
        user.setRole(UserRoleEnum.CASHIER);
        user.setPassword("12lnon7f-vfm#cc2");
        user.setCreatedAt(Instant.now());

        return userRepository.save(user);
    }
}
