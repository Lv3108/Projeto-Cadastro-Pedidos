package exercicio.pedidos.repository;


import exercicio.pedidos.model.ItemPedidos;
import exercicio.pedidos.model.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemPedidosRepository extends JpaRepository<ItemPedidos, Long> {

}
