package security.mael.Dtos;

import lombok.Data;
import security.mael.Enums.Role;
@Data
public class AuthReponse {
    private Long id ;
    private String email;
    private String name;
    private Role role;

}
