package security_example_2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import security_example_2.dto.LoginDto;
import security_example_2.dto.UserDto;
import security_example_2.entity.User;
import security_example_2.repository.UserRepository;

import java.util.Collections;

@Service
public class CustomerUserDetailsService implements UserDetailsService {

    @Autowired
    private final UserRepository userRepository;

    public CustomerUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User userInfo = userRepository.findByUsername(username);
        return new org.springframework.security.core.userdetails.User(userInfo.getUsername(),userInfo.getPassword(), Collections.singleton(new SimpleGrantedAuthority(userInfo.getRole())));

    }
}
