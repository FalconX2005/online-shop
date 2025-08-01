package uz.pdp.onlineshop.payload.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.pdp.onlineshop.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class CreateOrderRequest {


    private String customerName;

    private String customerEmail;

    private OrderStatus status;

    private BigDecimal totalAmount;

    private LocalDateTime orderDate;

    private List<OrderItemRequest> orderItems;

}
