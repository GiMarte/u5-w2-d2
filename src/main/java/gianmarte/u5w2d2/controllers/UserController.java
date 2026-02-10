package gianmarte.u5w2d2.controllers;

import gianmarte.u5w2d2.entities.User;
import gianmarte.u5w2d2.payloads.NewUserPayload;
import gianmarte.u5w2d2.services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UsersService usersService;

    @Autowired
    public UserController(UsersService usersService) {
        this.usersService = usersService;
    }
    @GetMapping
    public List<User> findAll() {
        return this.usersService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User createUser(@RequestBody NewUserPayload payload) {
        return this.usersService.saveUser(payload);
    }

    @GetMapping("/{userId}")
    public User getUserById(@PathVariable long userId) {
        return this.usersService.findById(userId);
    }

    @PutMapping("/{userId}")
    public User getUserByIdAndUpdate(@PathVariable long userId, @RequestBody NewUserPayload payload) {
        return this.usersService.findByIdAndUpdate(userId, payload);
    }

    @DeleteMapping("/{userId}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204
    public void getUserByIdAndDelete(@PathVariable long userId) {
        this.usersService.findByIdAndDelete(userId);
    }
}
