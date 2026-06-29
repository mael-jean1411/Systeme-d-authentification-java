package security.mael.Dtos;

import lombok.Data;

@Data
public class LoginReponse {
    private Long id;
    private  String name;
    private String email;
    private String Token;
    private  String role;

}
