package uz.pdp.onlineshop.payload.response;

import lombok.*;
import uz.pdp.onlineshop.entity.OrderItem;
import uz.pdp.onlineshop.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class OrderResponse {

    private Long id ;

    private String customerName ;

    private String customerEmail;

    private OrderStatus status ;

    private BigDecimal totalAmount;

    private LocalDateTime orderDate;


}
