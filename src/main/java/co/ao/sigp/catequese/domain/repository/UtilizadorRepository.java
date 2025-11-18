package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.Utilizador;
import co.ao.sigp.catequese.domain.model.enums.StatusUtilizador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UtilizadorRepository extends JpaRepository<Utilizador, Long> {

    Optional<Utilizador> findByUsername(String username);

    Optional<Utilizador> findByUsernameAndStatus(String username, StatusUtilizador status);

    Optional<Utilizador> findByEmail(String email);

    List<Utilizador> findByStatus(StatusUtilizador status);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    @Query("SELECT u FROM Utilizador u JOIN FETCH u.perfil WHERE u.username = :username")
    Optional<Utilizador> findByUsernameWithPerfil(@Param("username") String username);

    @Query("SELECT u FROM Utilizador u WHERE u.status = :status AND u.perfil.id = :perfilId")
    List<Utilizador> findByStatusAndPerfilId(@Param("status") StatusUtilizador status, @Param("perfilId") Long perfilId);

    @Query("SELECT COUNT(u) FROM Utilizador u WHERE u.status = 'ATIVO'")
    Long countUsuariosAtivos();
}
