package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseInscricao;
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
public interface InscricaoRepository extends JpaRepository<CatequeseInscricao, Integer> {

    @Query("SELECT i FROM CatequeseInscricao i WHERE i.removido = 0")
    Page<CatequeseInscricao> findAllAtivos(Pageable pageable);

    @Query("SELECT i FROM CatequeseInscricao i WHERE i.codigoInscricao = :codigo")
    Optional<CatequeseInscricao> findByCodigo(@Param("codigo") String codigo);

    @Query("SELECT i FROM CatequeseInscricao i WHERE i.idAnoLetivo.id = :anoLetivoId AND i.removido = 0")
    List<CatequeseInscricao> findByAnoLetivo(@Param("anoLetivoId") Integer anoLetivoId);

    @Query("SELECT i FROM CatequeseInscricao i WHERE i.idCentroCatequese.id = :centroId AND i.removido = 0")
    List<CatequeseInscricao> findByCentro(@Param("centroId") Integer centroId);

    @Query("SELECT i FROM CatequeseInscricao i WHERE i.tipoInscricao = :tipo AND i.removido = 0")
    List<CatequeseInscricao> findByTipo(@Param("tipo") String tipo);

    @Query("SELECT i FROM CatequeseInscricao i WHERE i.estadoInscricao = :estado AND i.removido = 0")
    List<CatequeseInscricao> findByEstado(@Param("estado") String estado);

    @Query("SELECT i FROM CatequeseInscricao i " +
           "WHERE i.dataInscricao BETWEEN :dataInicio AND :dataFim " +
           "AND i.removido = 0")
    List<CatequeseInscricao> findByPeriodo(
        @Param("dataInicio") LocalDate dataInicio,
        @Param("dataFim") LocalDate dataFim
    );

    @Query("SELECT i FROM CatequeseInscricao i " +
           "WHERE i.idCatecumeno.id = :catecumenoId " +
           "AND i.idAnoLetivo.id = :anoLetivoId " +
           "AND i.removido = 0")
    Optional<CatequeseInscricao> findByCatecumenoAndAnoLetivo(
        @Param("catecumenoId") Integer catecumenoId,
        @Param("anoLetivoId") Integer anoLetivoId
    );

    @Query("SELECT i FROM CatequeseInscricao i " +
           "WHERE i.idCatequista.id = :catequistaId " +
           "AND i.idAnoLetivo.id = :anoLetivoId " +
           "AND i.removido = 0")
    Optional<CatequeseInscricao> findByCatequistaAndAnoLetivo(
        @Param("catequistaId") Integer catequistaId,
        @Param("anoLetivoId") Integer anoLetivoId
    );

    @Query("SELECT COUNT(i) FROM CatequeseInscricao i " +
           "WHERE i.idAnoLetivo.id = :anoLetivoId " +
           "AND i.tipoInscricao = :tipo " +
           "AND i.removido = 0")
    Long countByAnoLetivoAndTipo(
        @Param("anoLetivoId") Integer anoLetivoId,
        @Param("tipo") String tipo
    );
}
