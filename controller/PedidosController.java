package exercicio.pedidos.controller;


import exercicio.pedidos.dto.PedidosResponse;
import exercicio.pedidos.dto.PedidosResquest;
import exercicio.pedidos.model.Clientes;
import exercicio.pedidos.model.Pedidos;
import exercicio.pedidos.service.PedidosService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pedidos")
@SecurityRequirement(name = "bearer-key")
public class PedidosController {

    @Autowired
    private PedidosService service;

    @PostMapping("/{id_client}")
    public Pedidos save(@RequestBody PedidosResquest pedidos, @PathVariable long id_client) {
        return service.save(pedidos, id_client);
    }
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        service.deleteById(id);
    }
    @GetMapping("/{id}")
    public Optional<PedidosResponse> findById(Long id) {
        return service.findById(id);
    }
    @GetMapping
    public List<PedidosResponse> findAll() {
        return service.findAll();
    }
    @PatchMapping("/{id}")
    public Pedidos statusPronto(@PathVariable Long id) {
        return service.statusPronto(id);
    }
    @PutMapping("/{id_pedido}/{id_client}")
    public Clientes addClient(@PathVariable long id_pedido, @PathVariable long id_client) {
        return service.addClient(id_pedido, id_client);
    }
}
