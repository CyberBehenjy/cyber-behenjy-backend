package mg.cyberbehenjy.api.controller;

import mg.cyberbehenjy.api.mapper.UserMapper;
import mg.cyberbehenjy.api.dto.common.ApiResponse;
import mg.cyberbehenjy.api.dto.user.response.UserResponse;
import mg.cyberbehenjy.api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAll() {
        List<UserResponse> users = userService
                .getAll()
                .stream()
                .map(userMapper::toResponse)
                .toList();

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(users));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getById(@PathVariable("id") UUID id) {
        UserResponse user = userMapper.toResponse(userService.getById(id));

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(user));
    }
}
