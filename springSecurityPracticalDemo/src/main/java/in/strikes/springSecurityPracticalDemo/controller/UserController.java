package in.strikes.springSecurityPracticalDemo.controller;

import in.strikes.springSecurityPracticalDemo.dto.UserRegisterRequestDto;
import in.strikes.springSecurityPracticalDemo.dto.UserRegisterResponseDto;
import in.strikes.springSecurityPracticalDemo.service.AuthService;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private AuthService authService;
    public  UserController(AuthService authService) {
        this.authService = authService;
    }

    private PasswordEncoder passwordEncoder=new BCryptPasswordEncoder();

    @GetMapping("/hello")
    public String sayHello(Authentication authentication) {
        //This is for checking the hashcode or actual password equality.
//        System.out.println(passwordEncoder.encode("secret123"));
//        System.out.println(passwordEncoder.encode("secret123"));
//
//        System.out.println(passwordEncoder.matches(
//                "secret123",
//                "$2a$10$oQmxXAfUUutxl3x/b59tJ.4qTPjlEGSzpw.TpUh8y5W4LWImGqfTK"));

        return "Hello, you are logged in!";
    }



    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(
            @RequestBody UserRegisterRequestDto userRegisterRequestDto
    ){
        UserRegisterResponseDto userRegisterResponseDto =authService.register(userRegisterRequestDto);
        return ResponseEntity.ok(userRegisterResponseDto);
    }



//    @PostMapping("/login")
//    public ResponseEntity<Boolean> login(
//            @RequestBody UserRegisterRequestDto userRegisterRequestDto
//    ){
//        Boolean loggedIn =authService.login(userRegisterRequestDto);
//        return ResponseEntity.ok(loggedIn);
//    }


//    @GetMapping("/token"
//    )
//    public CsrfToken getToken(CsrfToken csrfToken){
//        return csrfToken;
//    }
}
