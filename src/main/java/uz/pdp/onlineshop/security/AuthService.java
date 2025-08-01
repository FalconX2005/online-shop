package uz.pdp.onlineshop.security;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import uz.pdp.onlineshop.payload.LoginDTO;


@Service
public interface AuthService extends UserDetailsService {


    Object login(LoginDTO loginDTO);

}
