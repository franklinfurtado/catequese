package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseCentroCatequese;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CentroCatequeseRepository extends JpaRepository<CatequeseCentroCatequese, Integer> {

    @Query("SELECT c FROM CatequeseCentroCatequese c WHERE c.removido = 0")
    Page<CatequeseCentroCatequese> findAllAtivos(Pageable pageable);

    @Query("SELECT c FROM CatequeseCentroCatequese c WHERE c.codigoCentro = :codigo")
    Optional<CatequeseCentroCatequese> findByCodigo(@Param("codigo") String codigo);

    @Query("SELECT c FROM CatequeseCentroCatequese c " +
           "WHERE LOWER(c.nomeCentro) LIKE LOWER(CONCAT('%', :nome, '%')) " +
           "AND c.removido = 0")
    List<CatequeseCentroCatequese> findByNomeContaining(@Param("nome") String nome);

    @Query("SELECT c FROM CatequeseCentroCatequese c WHERE c.estadoCentro = :estado AND c.removido = 0")
    List<CatequeseCentroCatequese> findByEstado(@Param("estado") String estado);

    @Query("SELECT c FROM CatequeseCentroCatequese c " +
           "WHERE c.idParoquia.id = :paroquiaId " +
           "AND c.removido = 0")
    List<CatequeseCentroCatequese> findByParoquia(@Param("paroquiaId") Integer paroquiaId);

    @Query("SELECT COUNT(c) FROM CatequeseCentroCatequese c " +
           "WHERE c.estadoCentro = 'ATIVO' " +
           "AND c.removido = 0")
    Long countAtivos();
}
