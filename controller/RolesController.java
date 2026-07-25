package exercicio.pedidos.controller;


import exercicio.pedidos.dto.RolesRequest;
import exercicio.pedidos.dto.RolesResponse;
import exercicio.pedidos.model.Roles;
import exercicio.pedidos.service.RolesService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/roles")
@SecurityRequirement(name = "bearer-key")
public class RolesController {

    @Autowired
    private RolesService service;

    @PostMapping
    public Roles save(@RequestBody RolesRequest roles) {
        return service.save(roles);
    }
    @DeleteMapping("/{id}")
    public void deletebyRoles(@PathVariable String roles) {
        service.deleteByRoles(roles);
    }
    @GetMapping("/{id}")
    public Optional<RolesResponse> findById(@PathVariable long id) {
        return service.findById(id);
    }
    @GetMapping
    public List<RolesResponse> findAll() {
        return service.findAll();
    }
    @PutMapping("/{id}")
    public Roles atualizar(@PathVariable long id, @RequestBody RolesRequest dto) {
        return service.atualizar(id, dto);
    }

}
