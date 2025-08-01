package uz.pdp.onlineshop.payload;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import uz.pdp.onlineshop.enums.RoleEnum;

import java.io.Serializable;

/**
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserDTO implements Serializable {

   private Long id;

    @NotBlank(message = "userName bush bulishi mumkun emas!")
    private String username;

    @NotBlank(message = "passeord bush bulishi mumkun emas!")
    @Size(min = 4,message = "password kamida 4ta belgi bulishi kerak")
    private String password;

    @NotBlank(message = "email bush bulishi mumkun emas!")
    @Email(message = "Email format xato!")
    private String email;

    private RoleEnum roleEnum;
}