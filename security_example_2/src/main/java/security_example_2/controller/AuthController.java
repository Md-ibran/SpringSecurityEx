package security_example_2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import security_example_2.dto.APIRespose;
import security_example_2.dto.LoginDto;
import security_example_2.dto.UserDto;
import security_example_2.service.AuthService;
import security_example_2.service.JWTService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JWTService jwtService;

    @PostMapping("/signup")
    public ResponseEntity<APIRespose<String>>  registerUser(@RequestBody UserDto userDto) {
        APIRespose<String> response = authService.registerUser(userDto);
        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));

    }

    @PostMapping("/login")
    public ResponseEntity<APIRespose<String>> VerifyLogin(@RequestBody LoginDto loginDto) {
        APIRespose<String> response = new APIRespose<>();

        try {
            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword());
            Authentication authenticate = authenticationManager.authenticate(token);
            if (authenticate.isAuthenticated()) {
               String JWTToken =  JWTService.generateToken(loginDto.getUsername(),authenticate.getAuthorities().iterator().next().getAuthority());
                response.setMessage("Login Successfull");
                response.setData(JWTToken);
                response.setStatus(201);
                return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
            }
        }catch (Exception e) {
            e.printStackTrace();

            }
        response.setMessage("Login failed");
        response.setData("data IS nopt Saved");
        response.setStatus(500);
        return new ResponseEntity<>(response,HttpStatusCode.valueOf(response.getStatus()));



    }
}
