package exercicio.pedidos.service;


import exercicio.pedidos.HandlersExceptions.ConflictException;
import exercicio.pedidos.HandlersExceptions.ResourceNotFoundException;
import exercicio.pedidos.dto.UserRequest;
import exercicio.pedidos.dto.UserResponse;
import exercicio.pedidos.model.Roles;
import exercicio.pedidos.model.User;
import exercicio.pedidos.repository.RolesRepository;
import exercicio.pedidos.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RolesRepository rolesRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User save(UserRequest user) {
        if(userRepository.existsByUsername(user.getUsername())) {
            throw new ConflictException("Usuário já existe!");
        }

        User user1 = new User();

        user1.setUsername(user.getUsername());
        user1.setPassword(passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user1);
    }
    public void deleteById(long id) {
        userRepository.deleteById(id);
    }
    public Optional<UserResponse> findById(long id) {
        return userRepository.findById(id)
                .map(user -> {
                    UserResponse dto = new UserResponse();

                    dto.setId(user.getId());
                    dto.setUsername(user.getUsername());
                    dto.setPassword(user.getPassword());
                    dto.setRoles(user.getRoles());

                    return dto;
                });
    }
    public List<UserResponse> findAll() {
        return userRepository.findAll()
                .stream().map(user -> {
                    UserResponse dto = new UserResponse();

                    dto.setId(user.getId());
                    dto.setUsername(user.getUsername());
                    dto.setPassword(user.getPassword());
                    dto.setRoles(user.getRoles());

                    return dto;
                })
                .toList();
    }
    public User atualizar(long id, UserRequest dto) {
        User user = userRepository.findById(id).orElseThrow(() -> {
            throw new ResourceNotFoundException("Usuário não encontrado!");
        });

        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());

        return userRepository.save(user);
    }
    public User addRole(long id, long role_id) {
        User user = userRepository.findById(id).orElseThrow(() -> {
            throw new ResourceNotFoundException("Usuário não encontrado!");
        });
        Roles roles = rolesRepository.findById(role_id).orElseThrow(() -> {
            throw new ResourceNotFoundException("Role para usuário não encontrado!");
        });

        user.setRoles(roles);

        return userRepository.save(user);
    }
}
