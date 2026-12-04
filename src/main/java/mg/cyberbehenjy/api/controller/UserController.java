package mg.cyberbehenjy.api.controller;

import mg.cyberbehenjy.api.mapper.UserMapper;
import mg.cyberbehenjy.api.dto.common.ApiResponse;
import mg.cyberbehenjy.api.dto.user.response.UserResponse;
import mg.cyberbehenjy.api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping("/{id}")
    public ApiResponse<UserResponse> getById(@PathVariable("id") UUID id) {
        return ApiResponse.success(userMapper.toResponse(userService.getById(id)));
    }
}
