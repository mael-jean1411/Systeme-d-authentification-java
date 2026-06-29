package security.mael.JwtUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import security.mael.Services.AuthService;
import security.mael.Services.UserService;

import java.io.IOException;

@Component
@Slf4j
@RequiredArgsConstructor

public class JwtAuthentificationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;
    private final UserService userService;

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain) throws ServletException, IOException {
        //1 on recupere les donnees envoyer par le client
        final String authHeader =request.getHeader("Authorization"); // on recupere le Header

        if(authHeader==null ||!authHeader.toLowerCase().startsWith("bearer")){
            log.warn("pas de header authorization pas de bearer ");
            filterChain.doFilter(request , response );
            return;
        }
         try {
             final String jwt =authHeader.substring(7).trim();
             log.info("Token recu {}",jwt.substring(0,20 )   +   ".......");
             final String UserEmail =jwtUtil.extractUsername(jwt);
             log.info("Username extrait du token: {}" ,UserEmail);

             if (UserEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                 UserDetails userDetails = userService.loadUserByUsername(UserEmail);


                 if (jwtUtil.IsTokenValid(jwt, userDetails)) {//verifie le token

                     //cree l'authentification spring
                     UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                             userDetails,
                             null,
                             userDetails.getAuthorities()
                     );

                     authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                     SecurityContextHolder.getContext().setAuthentication(authenticationToken); //stoke user connecter
                     log.info("Auth Ok pour {}",UserEmail);
                 }else {
                     log.warn("Token invalid/expire ");
                 }
             }

         } catch (Exception e) {
             log.error("Erreur dans le filtre jwt : ",e);
         }

        filterChain.doFilter(request, response); //passe au filtre suivant
    }
    }

