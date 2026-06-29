package security.mael.Dtos;

import lombok.Data;

@Data
public class AuthRequestSignup {
    private String name;
    private String email;
    private String password ;
}
