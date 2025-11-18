package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.Permissao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PermissaoRepository extends JpaRepository<Permissao, Long> {

    Optional<Permissao> findByCodigo(String codigo);

    List<Permissao> findByAtivo(Boolean ativo);

    boolean existsByCodigo(String codigo);

    @Query("SELECT p FROM Permissao p WHERE p.ativo = true ORDER BY p.nome")
    List<Permissao> findAllAtivas();
}
