package exercicio.pedidos.repository;


import exercicio.pedidos.dto.ClientesRequest;
import exercicio.pedidos.model.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientesRepository extends JpaRepository<Clientes, Long>{

    public boolean existsByName(String name);

    public boolean existsByEmail(String email);
}
