package exercicio.pedidos.controller;


import exercicio.pedidos.dto.UserRequest;
import exercicio.pedidos.dto.UserResponse;
import exercicio.pedidos.model.User;
import exercicio.pedidos.service.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/usuarios")
@SecurityRequirement(name = "bearer-key")
public class UserController {


    @Autowired
    private UserService service;

    @PostMapping
    public User save(@RequestBody UserRequest userRequest) {
        return service.save(userRequest);
    }
    @PutMapping("/{id}")
    public User atualizar(@PathVariable long id, @RequestBody UserRequest dto) {
        return service.atualizar(id, dto);
    }
    @DeleteMapping("/{id}")
    public void deletebyId(@PathVariable long id) {
        service.deleteById(id);
    }
    @GetMapping("/{id}")
    public Optional<UserResponse> findById(@PathVariable long id) {
        return service.findById(id);
    }
    @GetMapping
    public List<UserResponse> findAll() {
        return service.findAll();
    }
    @PutMapping("/addRole/{id}/{role_id}")
    public User addRole(@PathVariable long id, @PathVariable long role_id) {
        return service.addRole(id, role_id);
    }
}
