package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseFormacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FormacaoRepository extends JpaRepository<CatequeseFormacao, Integer> {

    @Query("SELECT f FROM CatequeseFormacao f WHERE f.removido = 0")
    Page<CatequeseFormacao> findAllAtivos(Pageable pageable);

    @Query("SELECT f FROM CatequeseFormacao f WHERE f.codigoFormacao = :codigo")
    Optional<CatequeseFormacao> findByCodigo(@Param("codigo") String codigo);

    @Query("SELECT f FROM CatequeseFormacao f " +
           "WHERE LOWER(f.nomeFormacao) LIKE LOWER(CONCAT('%', :nome, '%')) " +
           "AND f.removido = 0")
    List<CatequeseFormacao> findByNomeContaining(@Param("nome") String nome);

    @Query("SELECT f FROM CatequeseFormacao f WHERE f.estadoFormacao = :estado AND f.removido = 0")
    List<CatequeseFormacao> findByEstado(@Param("estado") String estado);

    @Query("SELECT f FROM CatequeseFormacao f WHERE f.tipoFormacao = :tipo AND f.removido = 0")
    List<CatequeseFormacao> findByTipo(@Param("tipo") String tipo);

    @Query("SELECT f FROM CatequeseFormacao f WHERE f.nivelFormacao = :nivel AND f.removido = 0")
    List<CatequeseFormacao> findByNivel(@Param("nivel") String nivel);
}
