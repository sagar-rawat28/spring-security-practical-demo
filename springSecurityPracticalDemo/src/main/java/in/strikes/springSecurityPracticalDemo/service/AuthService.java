package in.strikes.springSecurityPracticalDemo.service;

import in.strikes.springSecurityPracticalDemo.dto.UserRegisterRequestDto;
import in.strikes.springSecurityPracticalDemo.dto.UserRegisterResponseDto;
import in.strikes.springSecurityPracticalDemo.entity.Role;
import in.strikes.springSecurityPracticalDemo.entity.User;
import in.strikes.springSecurityPracticalDemo.repository.RoleRepository;
import in.strikes.springSecurityPracticalDemo.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {
    private UserRepository userRepository;
    private RoleRepository roleRepository;
    private PasswordEncoder passwordEncoder;
    public  AuthService(UserRepository userRepository, RoleRepository roleRepository,PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserRegisterResponseDto register(UserRegisterRequestDto userRegisterRequestDto) {
        User user = new User();
        user.setUsername(userRegisterRequestDto.getUsername());
        String encodedPassword=passwordEncoder.encode(userRegisterRequestDto.getPassword());
        user.setPassword(encodedPassword);
        user.setEnabled(true);
        Role role=roleRepository.findByName("ROLE_USER").get();
        user.getRoles().add(role);


        userRepository.save(user);
        UserRegisterResponseDto userRegisterResponseDto = new UserRegisterResponseDto();
        userRegisterResponseDto.setUsername(user.getUsername());
        userRegisterResponseDto.setMessage("User successfully registered");
        return userRegisterResponseDto;

    }


    public Boolean login(UserRegisterRequestDto userRegisterRequestDto) {
        Optional<User> userOptional = userRepository.findByUsername(userRegisterRequestDto.getUsername());
        User user1=userOptional.get();
        String encodedPassword=user1.getPassword();
        return passwordEncoder.matches(
                userRegisterRequestDto.getPassword(),
                encodedPassword
        );
    }

}
