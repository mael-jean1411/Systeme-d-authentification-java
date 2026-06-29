package security.mael.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import security.mael.Dtos.AuthReponse;
import security.mael.Dtos.AuthRequestSignup;
import security.mael.Dtos.LoginReponse;
import security.mael.Dtos.LoginRequest;
import security.mael.Enums.Role;
import security.mael.JwtUtil.JwtUtil;
import security.mael.repository.UserRepository;
import security.mael.Modeles.User;

import java.util.HashMap;
import java.util.Map;

@RequiredArgsConstructor
@Service
// ici on implemente la classe auth services  on lui
// dit "hey tu vas utiliser
// la classe auth service pour cree tes utilisateur"
public class AuthServiceImple  implements  AuthService {
    private final UserRepository userRepository;// ici
    private final JwtUtil jwtUtil;
 private  final AuthenticationManager authenticationManager;

    // j'appel le repository c'est lui qui va communiquer avec la BDD
    @Override
    // METHODES QUI  ME PERMET DE CREE L'EMAIL
    public AuthReponse creeUser(AuthRequestSignup authRequestSignup) {
        // Je cree un nouvel object
        User user = new User();
        // on recupere
        // les donnees
        // envoyer  Avec set <inscrution d'ecriture>et Get<inscrution de lecture>
        user.setEmail(authRequestSignup.getEmail());
        user.setName(authRequestSignup.getName());
        user.setRole(Role.USER);
        user.setPassword(new BCryptPasswordEncoder().encode(authRequestSignup.getPassword()));
        User save = userRepository.save(user);


        //Mainteant
        // grace a AuthReponseDto
        // je choisi les donnees
        // que je veux renvoyer au client

        AuthReponse creeUser = new AuthReponse();
        creeUser.setEmail(save.getEmail());
        creeUser.setId(save.getId());
        creeUser.setRole(save.getRole());
        creeUser.setName(save.getName());


        return creeUser;

    }

    @Override
    public LoginReponse  login(LoginRequest loginRequest) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken
                (loginRequest.getEmail(),
                        loginRequest.getPassword()));

        User user = userRepository.findUserByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("utilisateur introuvable "
                        + loginRequest.getEmail()));

        Map<String, Object> Claims = new HashMap<>();
        var jwtToken = jwtUtil.CreateToken(Claims, user.getEmail());

        LoginReponse res = new LoginReponse();
        res.setId(user.getId());
        res.setEmail(user.getEmail());
        res.setName(user.getName());
        res.setRole(user.getRole().name());
        res.setToken(jwtToken);
        return  res;


    }
}