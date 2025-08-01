package uz.pdp.onlineshop.entity;

import jakarta.persistence.Entity;
import lombok.*;
import uz.pdp.onlineshop.entity.tempAbs.AbsLongEntity;

@Entity(name = "users")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class User extends AbsLongEntity {
    private String username;

    private String password;


}
