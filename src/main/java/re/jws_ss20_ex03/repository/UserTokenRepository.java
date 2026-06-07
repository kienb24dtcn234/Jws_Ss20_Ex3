package re.jws_ss20_ex03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import re.jws_ss20_ex03.entity.UserToken;
import java.util.List;
import java.util.Optional;

public interface UserTokenRepository extends JpaRepository<UserToken, Long> {
    Optional<UserToken> findByRefreshToken(String refreshToken);

    @Query("SELECT t FROM UserToken t WHERE t.user.id = :userId AND t.revoked = false AND t.expired = false")
    List<UserToken> findAllValidTokensByUser(@Param("userId") Long userId);
}
