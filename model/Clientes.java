package exercicio.pedidos.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;

import java.util.Date;
import java.util.List;

@Entity
public class Clientes {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "name")
    private String name;
    @Email
    @Column(name = "email")
    private String email;
    @Column(name = "telefone")
    private String telefone;
    @Column(name = "dataCadastrado")
    private Date dataCadastrado = new Date();
    @OneToOne
    @JoinColumn(name = "pedidos_id")
    private Pedidos pedidos;

    public Pedidos getPedidos() {
        return pedidos;
    }

    public void setPedidos(Pedidos pedidos) {
        this.pedidos = pedidos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Date getDataCadastrado() {
        return dataCadastrado;
    }

    public void setDataCadastrado(Date dataCadastrado) {
        this.dataCadastrado = dataCadastrado;
    }
}
