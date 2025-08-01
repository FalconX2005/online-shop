package uz.pdp.onlineshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import uz.pdp.onlineshop.entity.OrderItem;
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {
}
