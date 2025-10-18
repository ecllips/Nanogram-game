package sk.tuke.gamestudio.server.webservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sk.tuke.gamestudio.entity.User;
import sk.tuke.gamestudio.service.GameStudioException;
import sk.tuke.gamestudio.service.UserService;

@RestController
@RequestMapping("/api/user")
public class UserServiceRest {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public void registerUser(@RequestBody User user) throws GameStudioException {
        userService.registerUser(user);
    }

    @PostMapping("/authenticate")
    public boolean authenticateUser(@RequestParam String username, @RequestParam String password) throws GameStudioException {
        return userService.authenticateUser(username, password);
    }

    @GetMapping("/{username}")
    public User getUser(@PathVariable String username) throws GameStudioException {
        return userService.getUser(username);
    }
}
