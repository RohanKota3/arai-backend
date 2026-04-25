package com.arai.backend.service;

import com.arai.backend.entity.User;
import com.arai.backend.repository.UserRepository;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public User verifyAndSaveUser(String firebaseToken) throws FirebaseAuthException {
        FirebaseToken decodedToken = FirebaseAuth.getInstance().verifyIdToken(firebaseToken);
        String uid = decodedToken.getUid();
        
        return userRepository.findByFirebaseUid(uid).map(existingUser -> {
            log.info("Existing user logged in: {}", existingUser.getEmail());
            existingUser.setLastLoginAt(LocalDateTime.now());
            return userRepository.save(existingUser);
        }).orElseGet(() -> {
            User newUser = User.builder()
                    .firebaseUid(uid)
                    .email(decodedToken.getEmail())
                    .displayName(decodedToken.getName())
                    .photoUrl(decodedToken.getPicture())
                    .createdAt(LocalDateTime.now())
                    .lastLoginAt(LocalDateTime.now())
                    .build();
            log.info("New user registered: {}", newUser.getEmail());
            return userRepository.save(newUser);
        });
    }
}
