package exercicio.pedidos.dto;

import exercicio.pedidos.model.Pedidos;

public class ItemPedidosRequest {

    private long quantidade;
    private long produtos_id;
    private long pedidos_id;

    public long getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(long quantidade) {
        this.quantidade = quantidade;
    }

    public long getProdutos_id() {
        return produtos_id;
    }

    public void setProdutos_id(long produtos_id) {
        this.produtos_id = produtos_id;
    }

    public long getPedidos_id() {
        return pedidos_id;
    }

    public void setPedidos_id(long pedidos_id) {
        this.pedidos_id = pedidos_id;
    }
}
