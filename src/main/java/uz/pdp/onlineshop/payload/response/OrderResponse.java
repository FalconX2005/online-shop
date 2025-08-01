package uz.pdp.onlineshop.payload.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.pdp.onlineshop.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class OrderResponse {

    @NotNull
    private Long id;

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


}
