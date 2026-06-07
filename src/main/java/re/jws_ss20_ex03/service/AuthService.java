package re.jws_ss20_ex03.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import re.jws_ss20_ex03.dto.AuthResponse;
import re.jws_ss20_ex03.dto.LoginRequest;
import re.jws_ss20_ex03.dto.RefreshTokenRequest;
import re.jws_ss20_ex03.entity.AppUser;
import re.jws_ss20_ex03.entity.UserToken;
import re.jws_ss20_ex03.repository.AppUserRepository;
import re.jws_ss20_ex03.repository.UserTokenRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AppUserRepository appUserRepository;
    private final UserTokenRepository userTokenRepository;
    private final JwtService jwtService;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        AppUser user = appUserRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        UserToken token = UserToken.builder()
                .refreshToken(refreshToken)
                .revoked(false)
                .expired(false)
                .user(user)
                .build();
        userTokenRepository.save(token);

        return new AuthResponse(accessToken, refreshToken);
    }

    public AuthResponse refreshToken(RefreshTokenRequest request) {
        String refreshToken = request.getRefreshToken();
        String username = jwtService.extractUsername(refreshToken);

        AppUser user = appUserRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserToken storedToken = userTokenRepository.findByRefreshToken(refreshToken)
                .orElseThrow(() -> new RuntimeException("Refresh token not found"));

        if (storedToken.isRevoked() || storedToken.isExpired()) {
            throw new RuntimeException("Refresh token has been revoked");
        }

        if (jwtService.isTokenExpired(refreshToken)) {
            throw new RuntimeException("Refresh token has expired");
        }

        String newAccessToken = jwtService.generateAccessToken(user);
        return new AuthResponse(newAccessToken, refreshToken);
    }

    public void logout(String username) {
        AppUser user = appUserRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<UserToken> validTokens = userTokenRepository.findAllValidTokensByUser(user.getId());

        validTokens.stream().forEach(token -> {
            token.setRevoked(true);
            token.setExpired(true);
        });

        userTokenRepository.saveAll(validTokens);
        SecurityContextHolder.clearContext();
    }
}
