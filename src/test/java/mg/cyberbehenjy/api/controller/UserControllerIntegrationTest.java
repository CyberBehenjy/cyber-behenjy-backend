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

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.hasSize;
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
        JUser user = saveUser(
                "Cyber Behenjy USR-001",
                Instant.now(),
                "USR-001",
                "Rakoto",
                "MAROHOLATRA",
                "rakoto@gmail.com",
                UserRoleEnum.CASHIER,
                "12lnon7f-vfm#cc2",
                Instant.now());

        mockMvc.perform(get("/api/users/{id}", user.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data.id", is(user.getId().toString())))
                .andExpect(jsonPath("$.data.email", is("rakoto@gmail.com")));
    }

    @Test
    @Transactional
    void shouldReturnAllUsers() throws Exception {
        saveUser(
                "Cyber Behenjy USR-001",
                Instant.now(),
                "USR-001",
                "Rakoto",
                "MAROHOLATRA",
                "rakoto@gmail.com",
                UserRoleEnum.CASHIER,
                "12lnon7f-vfm#cc2",
                Instant.now());
        saveUser(
                "Cyber Behenjy USR-002",
                Instant.now(),
                "USR-002",
                "Jean",
                "DE DIEU",
                "jean@gmail.com",
                UserRoleEnum.MANAGER,
                "js-sjd22421#cso",
                Instant.now());

        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(2)))
                .andExpect(jsonPath("$.data[*].email", containsInAnyOrder(
                        "rakoto@gmail.com", "jean@gmail.com")));
    }


    @Test
    void shouldReturnEmptyListWhenNoUserExists() throws Exception {
        mockMvc.perform(get("/api/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success", is(true)))
                .andExpect(jsonPath("$.data", hasSize(0)));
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

    private JUser saveUser(
            String cyberCafeName,
            Instant cyberCafeCreatedAt,
            String reference,
            String firstName,
            String lastName,
            String email,
            UserRoleEnum role,
            String password,
            Instant createdAt
    ) {
        JCyberCafe cyberCafe = new JCyberCafe();
        cyberCafe.setName(cyberCafeName);
        cyberCafe.setCreatedAt(cyberCafeCreatedAt);
        entityManager.persist(cyberCafe);

        JUser user = new JUser();
        user.setCyberCafe(cyberCafe);
        user.setReference(reference);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setRole(role);
        user.setPassword(password);
        user.setCreatedAt(createdAt);

        return userRepository.save(user);
    }
}
