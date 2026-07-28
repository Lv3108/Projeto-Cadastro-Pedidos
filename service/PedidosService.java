package exercicio.pedidos.service;


import exercicio.pedidos.HandlersExceptions.ResourceNotFoundException;
import exercicio.pedidos.dto.PedidosResponse;
import exercicio.pedidos.dto.PedidosResquest;
import exercicio.pedidos.model.Clientes;
import exercicio.pedidos.model.Pedidos;
import exercicio.pedidos.repository.ClientesRepository;
import exercicio.pedidos.repository.PedidosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PedidosService {

    @Autowired
    private PedidosRepository pedidosRepository;

    @Autowired
    private ClientesRepository clientesRepository;


    public Pedidos save(PedidosResquest dto, long id_client) {
        Pedidos pedidos1 = new Pedidos();

        pedidos1.setStatus(dto.isStatus());
        pedidos1.setData(dto.getData());

        return pedidosRepository.save(pedidos1);

    }
    public void deleteById(Long id) {
        if(pedidosRepository.findById(id) == null) {
            throw new ResourceNotFoundException("Pedido não encontrado!");
        }
        pedidosRepository.deleteById(id);
    }
    public List<PedidosResponse> findAll() {
        return pedidosRepository.findAll().stream()
                .map(pedidos -> {
                    PedidosResponse dto = new PedidosResponse();

                   dto.setId(pedidos.getId());
                   dto.setData(pedidos.getData());
                   dto.setStatus(pedidos.isStatus());
                   dto.setValorTotal(pedidos.getValorTotal());

                    return dto;
                })
                .toList();
    }
    public PedidosResponse findById(Long id) {
        Pedidos pedidos = pedidosRepository.findById(id).orElseThrow(() -> {
            throw new ResourceNotFoundException("Pedido não encontrado!");
        });
        PedidosResponse dto = new PedidosResponse();

        dto.setId(pedidos.getId());
        dto.setData(pedidos.getData());
        dto.setStatus(pedidos.isStatus());
        dto.setValorTotal(pedidos.getValorTotal());

        return dto;
    }

    public Pedidos statusPronto(Long id) {
        Pedidos pedidos = pedidosRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Pedido não encontrado!"));

        pedidos.setStatus(true);

        return pedidosRepository.save(pedidos);
    }
    public Clientes addClient(long id_pedido, long id_client) {
        Pedidos pedidos = pedidosRepository.findById(id_pedido).orElseThrow(() -> {
            throw new ResourceNotFoundException("Pedido não encontrado!");
        });
        Clientes cliente = clientesRepository.findById(id_client).orElseThrow(() -> {
            throw new ResourceNotFoundException("Cliente não encontrado!");
        });

        cliente.setPedidos(pedidos);

        return clientesRepository.save(cliente);
    }
}
