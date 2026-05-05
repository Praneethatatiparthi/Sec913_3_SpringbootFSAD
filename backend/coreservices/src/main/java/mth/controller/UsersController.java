package mth.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import mth.models.Users;
import mth.services.UsersService;

@CrossOrigin("*")
@RestController
@RequestMapping("/authservice")
public class UsersController {

    @Autowired
    UsersService US;

    @PostMapping("/signup")
    public Object signup(@RequestBody Users U) {
        return US.signup(U);
    }

    @PostMapping("/signin")
    public Object signin(@RequestBody Map<String, Object> data) {
        return US.signin(data);
    }

    @GetMapping("/uinfo")
    public Object uinfo(@RequestHeader("Token") String token) {
        return US.uinfo(token);
    }

   
    @GetMapping("/test")
    public String test(@RequestParam String input) {
        return input + " message";
    }
}