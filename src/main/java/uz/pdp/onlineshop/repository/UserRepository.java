package uz.pdp.onlineshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.pdp.onlineshop.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
}
