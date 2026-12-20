package in.strikes.springSecurityPracticalDemo.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserRegisterResponseDto {
    private String username;
    private String message;
}
