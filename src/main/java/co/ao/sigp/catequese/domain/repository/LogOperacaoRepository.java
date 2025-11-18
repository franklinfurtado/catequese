package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.SegurancaLogOperacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface LogOperacaoRepository extends JpaRepository<SegurancaLogOperacao, Integer> {

    @Query("SELECT l FROM SegurancaLogOperacao l WHERE l.removido = 0")
    Page<SegurancaLogOperacao> findAllAtivos(Pageable pageable);

    @Query("SELECT l FROM SegurancaLogOperacao l " +
           "WHERE l.idUtilizador.id = :utilizadorId " +
           "AND l.removido = 0 " +
           "ORDER BY l.dataHoraOperacao DESC")
    Page<SegurancaLogOperacao> findByUtilizador(
        @Param("utilizadorId") Integer utilizadorId,
        Pageable pageable
    );

    @Query("SELECT l FROM SegurancaLogOperacao l " +
           "WHERE l.tipoOperacao = :tipo " +
           "AND l.removido = 0 " +
           "ORDER BY l.dataHoraOperacao DESC")
    Page<SegurancaLogOperacao> findByTipo(
        @Param("tipo") String tipo,
        Pageable pageable
    );

    @Query("SELECT l FROM SegurancaLogOperacao l " +
           "WHERE l.entidade = :entidade " +
           "AND l.removido = 0 " +
           "ORDER BY l.dataHoraOperacao DESC")
    Page<SegurancaLogOperacao> findByEntidade(
        @Param("entidade") String entidade,
        Pageable pageable
    );

    @Query("SELECT l FROM SegurancaLogOperacao l " +
           "WHERE l.dataHoraOperacao BETWEEN :dataInicio AND :dataFim " +
           "AND l.removido = 0 " +
           "ORDER BY l.dataHoraOperacao DESC")
    Page<SegurancaLogOperacao> findByPeriodo(
        @Param("dataInicio") LocalDateTime dataInicio,
        @Param("dataFim") LocalDateTime dataFim,
        Pageable pageable
    );

    @Query("SELECT l FROM SegurancaLogOperacao l " +
           "WHERE l.idUtilizador.id = :utilizadorId " +
           "AND l.entidade = :entidade " +
           "AND l.idEntidade = :idEntidade " +
           "AND l.removido = 0 " +
           "ORDER BY l.dataHoraOperacao DESC")
    List<SegurancaLogOperacao> findHistoricoEntidade(
        @Param("utilizadorId") Integer utilizadorId,
        @Param("entidade") String entidade,
        @Param("idEntidade") Integer idEntidade
    );
}
