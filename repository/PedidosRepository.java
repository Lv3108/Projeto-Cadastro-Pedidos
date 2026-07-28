package exercicio.pedidos.repository;


import exercicio.pedidos.model.Pedidos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PedidosRepository extends JpaRepository<Pedidos, Long> {

    public Pedidos save(Pedidos pedidos);

    public double save(double total);

}
