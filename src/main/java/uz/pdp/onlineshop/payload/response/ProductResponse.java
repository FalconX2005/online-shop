package uz.pdp.onlineshop.payload.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class ProductResponse {

    @NotNull
    private Long id ;

    @NotBlank
    private String name ;

    @NotNull
    private BigDecimal price ;

    @NotNull
    private Integer stock ;

    @NotBlank
    private String category ;

    @NotNull
    private Boolean isActive;

    @NotNull
    private LocalDateTime createdAt ;

}
