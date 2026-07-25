package exercicio.pedidos.repository;


import exercicio.pedidos.model.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RolesRepository extends JpaRepository<Roles, Long> {

    public boolean existsByRoles(String roles);

    public void deleteByRoles(String role);
}
