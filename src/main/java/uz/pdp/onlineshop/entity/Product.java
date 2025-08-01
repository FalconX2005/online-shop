package uz.pdp.onlineshop.entity;

import jakarta.persistence.Entity;
import lombok.*;
import uz.pdp.onlineshop.entity.tempAbs.AbsLongEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class Product extends AbsLongEntity {

    private String name;

    private BigDecimal price;

    private Integer stock;

    private String category;

    private Boolean isActive;

//    private LocalDateTime createdAt;


}
