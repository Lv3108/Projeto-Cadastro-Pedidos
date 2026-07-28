package exercicio.pedidos.repository;


import exercicio.pedidos.model.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProdutosRepository extends JpaRepository<Produtos, Long> {
    public Produtos findByName(String name);

    public boolean existsByName(String name);
}
