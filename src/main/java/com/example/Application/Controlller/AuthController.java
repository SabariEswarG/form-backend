package com.example.Application.Controlller;

import com.example.Application.Repo.UserRepo;
import com.example.Application.Services.UserService;
import com.example.Application.model.User;
import com.example.Application.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = {"http://127.0.0.1:5500", "http://localhost:5500"})
@RequiredArgsConstructor
public class AuthController {

    private final PasswordEncoder passwordEncoder;
    private final UserService userService;
    private final UserRepo userRepo;
    private final JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<String>  register (@RequestBody Map<String, String> body){
        String email = body.get("email");
        String password = passwordEncoder.encode(body.get("password"));
        if(userRepo.findByEmail(email).isPresent()){
            return new ResponseEntity<>("Email already exist", HttpStatus.CONFLICT);
        }
        userService.create(User.builder().email(email).password(password).build());
        return new ResponseEntity<>("Successfully created", HttpStatus.CREATED);
    }
    @PostMapping("/login")
    public ResponseEntity<?> login (@RequestBody Map<String, String> body){
        String email = body.get("email");
        String password = body.get("password");

        var userOptional = userRepo.findByEmail(email);

        if(userOptional.isEmpty()){
            return new ResponseEntity<>("User not found", HttpStatus.UNAUTHORIZED);
        }

        User user = userOptional.get();
        if(!passwordEncoder.matches(password, user.getPassword())){
            return new ResponseEntity<>("Invalid User", HttpStatus.UNAUTHORIZED);
        }
        String token = jwtUtil.generateToken(email);
        return ResponseEntity.ok(Map.of(
                "token", token
        ));
    }
}
