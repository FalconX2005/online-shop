package uz.pdp.onlineshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.pdp.onlineshop.entity.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> getUserByUsername(String username);

//    List<User> findByUsername(String username);

    Optional<User> findUserByEmail(String email);


    Optional<User> findByUsername(String username);
}

