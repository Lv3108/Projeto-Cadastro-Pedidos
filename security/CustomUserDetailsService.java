package exercicio.pedidos.security;


import exercicio.pedidos.model.Roles;
import exercicio.pedidos.model.User;
import exercicio.pedidos.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository repository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User userEntity = repository.findByUsername(username).orElseThrow(()-> {
            throw new UsernameNotFoundException("Usuário não existe!");
        });

        Set<GrantedAuthority> authorities = new HashSet<GrantedAuthority>();
        Roles roles = userEntity.getRoles();
        authorities.add(new SimpleGrantedAuthority("ROLE_" + roles.getRole()));

        return new org.springframework.security.core.userdetails.User(userEntity.getUsername(), userEntity.getPassword(), authorities);
    }
}
