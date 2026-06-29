package security.mael.Services;

import security.mael.Dtos.AuthReponse;
import security.mael.Dtos.AuthRequestSignup;
import security.mael.Dtos.LoginReponse;
import security.mael.Dtos.LoginRequest;

public interface AuthService {
    AuthReponse creeUser(AuthRequestSignup authRequestSignup);
    LoginReponse login (LoginRequest loginRequest);
}
