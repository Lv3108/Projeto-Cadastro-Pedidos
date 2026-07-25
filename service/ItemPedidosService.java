package exercicio.pedidos.service;


import exercicio.pedidos.HandlersExceptions.ResourceNotFoundException;
import exercicio.pedidos.dto.ItemPedidosRequest;
import exercicio.pedidos.dto.ItemPedidosResponse;
import exercicio.pedidos.dto.PedidosResponse;
import exercicio.pedidos.model.ItemPedidos;
import exercicio.pedidos.model.Pedidos;
import exercicio.pedidos.model.Produtos;
import exercicio.pedidos.repository.ItemPedidosRepository;
import exercicio.pedidos.repository.PedidosRepository;
import exercicio.pedidos.repository.ProdutosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemPedidosService {

    @Autowired
    private ItemPedidosRepository itemPedidosRepository;
    @Autowired
    private ProdutosRepository produtosRepository;

    @Autowired
    private PedidosRepository pedidosRepository;

    public ItemPedidos addItemPedidos(ItemPedidosRequest dto) {
        Produtos produto =  produtosRepository.findById(dto.getProdutos_id()).orElseThrow(() -> {
            throw new ResourceNotFoundException("Produto não encontrado!");
        });
        if(produto.getEstoque() >= dto.getQuantidade()) {
            long estoque = produto.getEstoque();
            long quantidade = dto.getQuantidade();
            double preco = produto.getPreco();

            long quant = (estoque - quantidade);
            alterarEstoque(dto.getProdutos_id(), quant);

            double totalCompra = (preco * quantidade);
            alterandoValorTotal(dto.getPedidos_id(), totalCompra);

        }

        Pedidos pedidos = pedidosRepository.findById(dto.getPedidos_id()).orElseThrow(() -> {
            throw new ResourceNotFoundException("Pedidos não encontrado!");
        });

        Produtos produtos = produtosRepository.findById(dto.getProdutos_id()).orElseThrow(() -> {
            throw new ResourceNotFoundException("Produto não encontrado!");
        });

        ItemPedidos itemPedidos1 = new ItemPedidos();

        itemPedidos1.setQuantidade(dto.getQuantidade());
        itemPedidos1.setPedidos(pedidos);
        itemPedidos1.setProdutos(produtos);

        return itemPedidosRepository.save(itemPedidos1);
    }
    public Pedidos alterandoValorTotal(long id, double totalPedidos) {
        Pedidos pedido = pedidosRepository.findById(id).orElseThrow(() -> {
            throw new ResourceNotFoundException("Pedido não encontrado!");
        });

        pedido.setValorTotal(totalPedidos);

        return pedidosRepository.save(pedido);
    }

    public Produtos alterarEstoque(long id, long estoque) {
        Produtos produto = produtosRepository.findById(id).orElseThrow(() -> {
            throw new ResourceNotFoundException("Produto não encontrado!");
        });

        produto.setEstoque(estoque);
        return produtosRepository.save(produto);
    }
}