package exercicio.pedidos.model;


import jakarta.persistence.*;

import javax.annotation.processing.Generated;
import java.util.List;

@Entity
public class ItemPedidos {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;
    @Column
    private long quantidade;
    @ManyToOne
    @JoinColumn(name = "produtos_id")
    private Produtos produtos;
    @ManyToOne
    private Pedidos pedidos;

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public Produtos getProdutos() {
        return produtos;
    }

    public long getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(long quantidade) {
        this.quantidade = quantidade;
    }

    public void setProdutos(Produtos produtos) {
        this.produtos = produtos;
    }

    public Pedidos getPedidos() {
        return pedidos;
    }

    public void setPedidos(Pedidos pedidos) {
        this.pedidos = pedidos;
    }
}
