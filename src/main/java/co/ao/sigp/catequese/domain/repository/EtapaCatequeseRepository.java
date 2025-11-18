package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseEtapaCatequese;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EtapaCatequeseRepository extends JpaRepository<CatequeseEtapaCatequese, Integer> {

    @Query("SELECT e FROM CatequeseEtapaCatequese e WHERE e.removido = 0")
    Page<CatequeseEtapaCatequese> findAllAtivos(Pageable pageable);

    @Query("SELECT e FROM CatequeseEtapaCatequese e WHERE e.codigoEtapa = :codigo")
    Optional<CatequeseEtapaCatequese> findByCodigo(@Param("codigo") String codigo);

    @Query("SELECT e FROM CatequeseEtapaCatequese e " +
           "WHERE LOWER(e.nomeEtapa) LIKE LOWER(CONCAT('%', :nome, '%')) " +
           "AND e.removido = 0")
    List<CatequeseEtapaCatequese> findByNomeContaining(@Param("nome") String nome);

    @Query("SELECT e FROM CatequeseEtapaCatequese e WHERE e.estadoEtapa = :estado AND e.removido = 0")
    List<CatequeseEtapaCatequese> findByEstado(@Param("estado") String estado);

    @Query("SELECT e FROM CatequeseEtapaCatequese e " +
           "WHERE e.ordemEtapa = :ordem " +
           "AND e.removido = 0")
    Optional<CatequeseEtapaCatequese> findByOrdem(@Param("ordem") Integer ordem);

    @Query("SELECT e FROM CatequeseEtapaCatequese e " +
           "WHERE e.removido = 0 " +
           "ORDER BY e.ordemEtapa")
    List<CatequeseEtapaCatequese> findAllOrdenadas();
}
