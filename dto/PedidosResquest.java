package exercicio.pedidos.dto;


import java.util.Date;

public class PedidosResquest {

    private Date data;
    private boolean status;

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
}
