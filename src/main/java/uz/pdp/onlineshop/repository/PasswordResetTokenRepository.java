package uz.pdp.onlineshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.onlineshop.entity.PasswordResetToken;
import uz.pdp.onlineshop.entity.User;

import java.util.Optional;

;

public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {
    Optional<PasswordResetToken> findByToken(String token);
    Optional<PasswordResetToken> findByUser(User user);
}