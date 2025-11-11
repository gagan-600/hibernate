package sb.boot.demopoject.controller;

import lombok.extern.slf4j.Slf4j;
import sb.boot.demopoject.entity.User ;
import sb.boot.demopoject.service.UserService ;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user) {
        log.info("addUser");
        User savedUser = userService.saveUser(user);
        return ResponseEntity.ok(savedUser);
    }

    @GetMapping("/aa")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }
}
