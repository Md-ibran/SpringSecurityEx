package security_example_2.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import security_example_2.dto.APIRespose;
import security_example_2.dto.UserDto;
import security_example_2.entity.User;
import security_example_2.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public APIRespose<String> registerUser(UserDto userDto) {
        if(userRepository.existsByUsername(userDto.getUsername())) {
            APIRespose<String> respose = new APIRespose<>();
            respose.setMessage("Data Is not saved");
            respose.setData("Regustration Failed");
            respose.setStatus(500);
            return respose;
        }
        if(userRepository.existsByEmail(userDto.getEmail())) {
            APIRespose<String> respose = new APIRespose<>();
            respose.setMessage("Data IS not saved");
            respose.setData("Data Corrupetd already present");
            respose.setStatus(500);
            return respose;
        }
        User user = new User();
        BeanUtils.copyProperties(userDto, user);
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setRole("ROLE_USER");
        userRepository.save(user);


        APIRespose<String> respose = new APIRespose<>();
        respose.setMessage("Data IS Saved Successfully");
        respose.setData("Data IS saved");
        respose.setStatus(201);
        return respose;

    }


}
