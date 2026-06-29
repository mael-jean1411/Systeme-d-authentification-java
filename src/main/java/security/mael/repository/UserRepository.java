package security.mael.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import security.mael.Modeles.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User>findUserByEmail(String email);
}
