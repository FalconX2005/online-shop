package uz.pdp.onlineshop.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;
import uz.pdp.onlineshop.entity.tempAbs.AbsLongEntity;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class OrderItem extends AbsLongEntity {

    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "id")
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "id")
    private Product product;

    private Integer quantity;

    private BigDecimal unitPrice;

    private BigDecimal totalPrice;
}
