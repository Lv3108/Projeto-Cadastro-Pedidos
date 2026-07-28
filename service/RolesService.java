package exercicio.pedidos.service;


import exercicio.pedidos.HandlersExceptions.ConflictException;
import exercicio.pedidos.HandlersExceptions.ErrorResponse;
import exercicio.pedidos.HandlersExceptions.ResourceNotFoundException;
import exercicio.pedidos.dto.RolesRequest;
import exercicio.pedidos.dto.RolesResponse;
import exercicio.pedidos.model.Roles;
import exercicio.pedidos.repository.RolesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolesService {

    @Autowired
    private RolesRepository repository;

    public Roles save(RolesRequest roles) {
        if(repository.existsByRoles(roles.getRole())) {
            throw new ConflictException("Role para usuário já existe!");
        }
        Roles roles1 = new Roles();

        roles1.setRole(roles.getRole());

        return repository.save(roles1);
    }
    public void deleteByRoles(String roles) {
        if(!repository.existsByRoles(roles)) {
            throw new ResourceNotFoundException("Roles não encontrada!");
        }
        repository.deleteByRoles(roles);
    }
    public RolesResponse findById(long id) {
            Roles roles = repository.findById(id).orElseThrow(() -> {
                throw new ResourceNotFoundException("Role não encontrada!");
            });
            RolesResponse dto = new RolesResponse();

            dto.setId(roles.getId());
            dto.setRoles(roles.getRole());
            return dto;
    }

    public List<RolesResponse> findAll() {
        return repository.findAll().stream()
                .map(roles -> {
                    RolesResponse dto = new RolesResponse();

                    dto.setId(roles.getId());
                    dto.setRoles(roles.getRole());

                    return dto;
                })
                .toList();
    }
    public Roles atualizar(long id, RolesRequest dto) {
        Roles role = repository.findById(id).orElseThrow(() -> { throw new ResourceNotFoundException("Role não encontrada!");
        });

        role.setRole(dto.getRole());

        return repository.save(role);
    }
}
