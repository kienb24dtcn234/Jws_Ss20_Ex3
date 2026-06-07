package re.jws_ss20_ex03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.jws_ss20_ex03.entity.AppUser;
import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
}
