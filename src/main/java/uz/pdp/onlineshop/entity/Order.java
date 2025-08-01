package uz.pdp.onlineshop.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.*;
import uz.pdp.onlineshop.entity.tempAbs.AbsLongEntity;
import uz.pdp.onlineshop.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@Table(name = "orders")
public class Order extends AbsLongEntity {

    private String customerName;

    private String customerEmail;

    private LocalDateTime orderDate;

    private OrderStatus status;

    private BigDecimal totalAmount;

    @OneToMany(mappedBy = "order")
    private List<OrderItem> orderItems;



}
