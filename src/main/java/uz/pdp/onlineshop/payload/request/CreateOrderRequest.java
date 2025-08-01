package uz.pdp.onlineshop.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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


    @NotBlank
    private String customerName;

    @NotBlank
    private String customerEmail;

    @NotNull
    private OrderStatus status;

    @NotNull
    private BigDecimal totalAmount;
    @NotNull
    private LocalDateTime orderDate;

    private List<OrderItemRequest> orderItems;

}
