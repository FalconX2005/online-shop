package uz.pdp.onlineshop.payload.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ProductRequest {

    private String name ;

    private BigDecimal price ;

    private Integer stock ;

    private String category ;

    private Boolean isActive;

//    private LocalDateTime createdAt ;
}
