package exercicio.pedidos.model;


import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity(name = "pedido")
public class Pedidos {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "data")
    private Date data = new Date();
    @Column(name = "status")
    private boolean status = false;
    @Column(name = "valorTotal")
    private double valorTotal;
    @OneToMany(mappedBy = "pedidos")
    private List<ItemPedidos> itemPedidos;

    public List<ItemPedidos> getItemPedidos() {
        return itemPedidos;
    }

    public void setItemPedidos(List<ItemPedidos> itemPedidos) {
        this.itemPedidos = itemPedidos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
}
