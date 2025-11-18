package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseAnoLetivo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AnoLetivoRepository extends JpaRepository<CatequeseAnoLetivo, Integer> {

    @Query("SELECT a FROM CatequeseAnoLetivo a WHERE a.removido = 0")
    Page<CatequeseAnoLetivo> findAllAtivos(Pageable pageable);

    @Query("SELECT a FROM CatequeseAnoLetivo a WHERE a.anoLetivo = :anoLetivo")
    Optional<CatequeseAnoLetivo> findByAnoLetivo(@Param("anoLetivo") String anoLetivo);

    @Query("SELECT a FROM CatequeseAnoLetivo a WHERE a.estadoAnoLetivo = :estado AND a.removido = 0")
    List<CatequeseAnoLetivo> findByEstado(@Param("estado") String estado);

    @Query("SELECT a FROM CatequeseAnoLetivo a " +
           "WHERE a.estadoAnoLetivo = 'ATIVO' " +
           "AND a.removido = 0 " +
           "ORDER BY a.dataInicio DESC")
    Optional<CatequeseAnoLetivo> findAnoLetivoAtivo();

    @Query("SELECT a FROM CatequeseAnoLetivo a " +
           "WHERE :data BETWEEN a.dataInicio AND a.dataFim " +
           "AND a.removido = 0")
    Optional<CatequeseAnoLetivo> findByData(@Param("data") LocalDate data);

    @Query("SELECT a FROM CatequeseAnoLetivo a " +
           "WHERE a.dataInicio >= :dataInicio " +
           "AND a.removido = 0 " +
           "ORDER BY a.dataInicio")
    List<CatequeseAnoLetivo> findAnosLetivosAPartirDe(@Param("dataInicio") LocalDate dataInicio);

    @Query("SELECT COUNT(a) FROM CatequeseAnoLetivo a " +
           "WHERE a.estadoAnoLetivo = 'ATIVO' " +
           "AND a.removido = 0")
    Long countAtivos();
}
