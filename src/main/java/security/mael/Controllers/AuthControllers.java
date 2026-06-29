package security.mael.Controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import security.mael.Dtos.AuthReponse;
import security.mael.Dtos.AuthRequestSignup;
import security.mael.Dtos.LoginReponse;
import security.mael.Dtos.LoginRequest;
import security.mael.Modeles.User;
import security.mael.Services.AuthService;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthControllers{
    //
    // ON APPEL LE AUTH SERVICE DANS
    // LE CONTROLLERS POUR AVOIR ACCES
    // LA METHODES CREEuSER
    private final AuthService authService;


    @PostMapping("/signup")

    public ResponseEntity<?> createUser(@RequestBody  AuthRequestSignup authRequestSignup) {
        AuthReponse authReponse = authService.creeUser(authRequestSignup);
        if(authReponse==null){
            return  new ResponseEntity<>("Failed please Try again", HttpStatus.NOT_FOUND);
        }
        return  new ResponseEntity<>(authReponse,HttpStatus.CREATED);


    }

    @PostMapping("/login")
    public  ResponseEntity<? extends Object> login(@RequestBody LoginRequest loginRequest){
        LoginReponse verifier =authService.login(loginRequest);
        if (verifier == null){
            return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return  new ResponseEntity<>(verifier,HttpStatus.OK);

    }

}
