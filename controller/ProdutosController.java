package exercicio.pedidos.controller;


import exercicio.pedidos.dto.ProdutosRequest;
import exercicio.pedidos.dto.ProdutosResponse;
import exercicio.pedidos.model.Produtos;
import exercicio.pedidos.repository.ProdutosRepository;
import exercicio.pedidos.service.ProdutosService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtos")
@SecurityRequirement(name = "bearer-key")
public class ProdutosController {

    @Autowired
    private ProdutosService service;


    @PostMapping
    public Produtos save(@RequestBody ProdutosRequest produtos) {
        return service.save(produtos);
    }
    @DeleteMapping("/{id}")
    public void deleteById(Long id) {
        service.deleteById(id);
    }
    @GetMapping("/{id}")
    public Optional<ProdutosResponse> findById(Long id) {
        return service.findById(id);
    }
    @GetMapping
    public List<ProdutosResponse> findAll() {
        return service.findAll();
    }
}
