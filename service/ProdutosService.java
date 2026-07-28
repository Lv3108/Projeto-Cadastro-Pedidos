package exercicio.pedidos.service;


import exercicio.pedidos.HandlersExceptions.ConflictException;
import exercicio.pedidos.HandlersExceptions.ResourceNotFoundException;
import exercicio.pedidos.dto.ProdutosRequest;
import exercicio.pedidos.dto.ProdutosResponse;
import exercicio.pedidos.model.Produtos;
import exercicio.pedidos.repository.ProdutosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutosService {

    @Autowired
    private ProdutosRepository repository;

    public Produtos save(ProdutosRequest dto) {
        if(repository.existsByName(dto.getName())) {
            throw new ConflictException("Produto já cadastrado!");
        }

        Produtos produtos = new Produtos();
        produtos.setName(dto.getName());
        produtos.setDescricao(dto.getDescricao());
        produtos.setPreco(dto.getPreco());
        produtos.setEstoque(dto.getEstoque());

        return repository.save(produtos);
    }
    public void deleteById(Long id) {
        if(repository.findById(id) == null) {
            throw new ResourceNotFoundException("Produto não encontrado!");
        }
        repository.deleteById(id);
    }
    public ProdutosResponse findById(Long id) {
        Produtos produtos = repository.findById(id).orElseThrow(() -> {
            throw new ResourceNotFoundException("Produto não encontrado!");
        });
        ProdutosResponse dto = new ProdutosResponse();

        dto.setId(produtos.getId());
        dto.setName(produtos.getName());
        dto.setDescricao(produtos.getDescricao());
        dto.setPreco(produtos.getPreco());
        dto.setEstoque(produtos.getEstoque());

        return dto;
    }
    public List<ProdutosResponse> findAll() {
        return repository.findAll().stream()
                .map(produtos -> {
                    ProdutosResponse dto = new ProdutosResponse();

                    dto.setId(produtos.getId());
                    dto.setName(produtos.getName());
                    dto.setDescricao(produtos.getDescricao());
                    dto.setEstoque(produtos.getEstoque());
                    dto.setPreco(produtos.getPreco());

                    return dto;
                })
                .toList();
    }
}
