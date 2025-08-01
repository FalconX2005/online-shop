package uz.pdp.onlineshop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import uz.pdp.onlineshop.entity.tempAbs.AbsLongEntity;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
@SQLDelete(sql = "UPDATE product SET deleted = true WHERE id = ?")
public class Product extends AbsLongEntity {
    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private BigDecimal price;
    @Column(nullable = false)
    private Integer stock;
    @Column(nullable = false)
    private String category;
    @Column(nullable = false)
    private Boolean isActive;

//    private LocalDateTime createdAt;


}
