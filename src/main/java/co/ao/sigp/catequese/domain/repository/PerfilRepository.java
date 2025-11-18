package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.Perfil;
import co.ao.sigp.catequese.domain.model.enums.TipoPerfil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PerfilRepository extends JpaRepository<Perfil, Long> {

    Optional<Perfil> findByNome(String nome);

    Optional<Perfil> findByTipo(TipoPerfil tipo);

    List<Perfil> findByAtivo(Boolean ativo);

    boolean existsByNome(String nome);

    @Query("SELECT p FROM Perfil p JOIN FETCH p.permissoes WHERE p.id = :id")
    Optional<Perfil> findByIdWithPermissoes(@Param("id") Long id);

    @Query("SELECT p FROM Perfil p JOIN FETCH p.permissoes WHERE p.nome = :nome")
    Optional<Perfil> findByNomeWithPermissoes(@Param("nome") String nome);

    @Query("SELECT p FROM Perfil p WHERE p.ativo = true ORDER BY p.nome")
    List<Perfil> findAllAtivos();
}
