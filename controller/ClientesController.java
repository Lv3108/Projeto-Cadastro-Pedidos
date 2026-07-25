package exercicio.pedidos.controller;


import exercicio.pedidos.dto.ClientesRequest;
import exercicio.pedidos.dto.ClientesResponse;
import exercicio.pedidos.model.Clientes;
import exercicio.pedidos.service.ClientesService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/clientes")
@SecurityRequirement(name = "bearer-key")
public class ClientesController {

    @Autowired
    private ClientesService service;

    @PostMapping
    public Clientes save(@RequestBody ClientesRequest clientes) {
        return service.save(clientes);
    }
    @DeleteMapping("{id}")
    public void deleteById(@PathVariable Long id) {
        service.deleteById(id);
    }
    @PutMapping("{id}")
    public Clientes atualizar(@RequestBody ClientesRequest clientes, @PathVariable Long id) {
        return service.atualizar(clientes, id);
    }
    @GetMapping
    public List<ClientesResponse> findAll() {
        return service.findAll();
    }
    @GetMapping("/{id}")
    public Optional<ClientesResponse> findById(@PathVariable Long id) {
        return service.findById(id);
    }
}
