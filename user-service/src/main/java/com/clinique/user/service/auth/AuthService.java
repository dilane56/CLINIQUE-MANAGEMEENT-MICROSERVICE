package com.clinique.user.service.auth;

import com.clinique.user.dto.auth.LoginRequest;
import com.clinique.user.dto.auth.LoginResponse;
import com.clinique.user.enums.Roles;
import com.clinique.user.mapper.UtilisateurMapper;
import com.clinique.user.model.Utilisateur;
import com.clinique.user.repository.UtilisateurRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class AuthService {

    @Value("${jwt.secret}")
    private String jwtSecretString;

    @Value("${jwt.expiration}")
    private long jwtExpirationMs;

    private SecretKey signingKey;

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;

    public AuthService(AuthenticationManager authenticationManager, UserDetailsService userDetailsService,
                       UtilisateurRepository utilisateurRepository, UtilisateurMapper utilisateurMapper) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.utilisateurRepository = utilisateurRepository;
        this.utilisateurMapper = utilisateurMapper;
    }

    @PostConstruct
    private void init() {
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecretString);
        this.signingKey = Keys.hmacShaKeyFor(keyBytes);
        System.out.println("Clé JWT chargée. Longueur (octets) : " + this.signingKey.getEncoded().length);
    }

    public LoginResponse authenticateUser(@Valid LoginRequest authRequest) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword())
            );

            Utilisateur user = utilisateurRepository.findByEmail(authRequest.getEmail())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getEmail());

            String token = Jwts.builder()
                    .issuer("CLINIQUE-MANAGEMENT")
                    .subject(userDetails.getUsername())
                    .issuedAt(new Date())
                    .expiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                    .signWith(signingKey)
                    .compact();

            LoginResponse loginResponse = new LoginResponse();
            loginResponse.setToken(token);
            loginResponse.setUser(utilisateurMapper.utilisateurToUserDTO(user));
            return loginResponse;

        } catch (Exception e) {
            throw new RuntimeException("Identifiants invalides: vérifiez l'e-mail ou le mot de passe.");
        }
    }

    public Roles getUserRole(LoginRequest loginRequest) {
        Utilisateur user = utilisateurRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getRole();
    }
}
