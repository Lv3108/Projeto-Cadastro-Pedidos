package exercicio.pedidos.controller;


import exercicio.pedidos.dto.ItemPedidosRequest;
import exercicio.pedidos.model.ItemPedidos;
import exercicio.pedidos.service.ItemPedidosService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/itemPedidos")
@SecurityRequirement(name = "bearer-key")
public class ItemPedidosController {

    @Autowired
    private ItemPedidosService service;

    @PostMapping
    public ItemPedidos save(@RequestBody ItemPedidosRequest dto) {
        return service.addItemPedidos(dto);
    }
}
