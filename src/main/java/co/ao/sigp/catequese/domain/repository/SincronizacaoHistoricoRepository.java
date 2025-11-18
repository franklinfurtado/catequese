package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.SincronizacaoHistorico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SincronizacaoHistoricoRepository extends JpaRepository<SincronizacaoHistorico, Integer> {

    @Query("SELECT s FROM SincronizacaoHistorico s WHERE s.removido = 0")
    Page<SincronizacaoHistorico> findAllAtivos(Pageable pageable);

    @Query("SELECT s FROM SincronizacaoHistorico s " +
           "WHERE s.tipoSincronizacao = :tipo " +
           "AND s.removido = 0 " +
           "ORDER BY s.dataHoraSincronizacao DESC")
    List<SincronizacaoHistorico> findByTipo(@Param("tipo") String tipo);

    @Query("SELECT s FROM SincronizacaoHistorico s " +
           "WHERE s.estadoSincronizacao = :estado " +
           "AND s.removido = 0 " +
           "ORDER BY s.dataHoraSincronizacao DESC")
    List<SincronizacaoHistorico> findByEstado(@Param("estado") String estado);

    @Query("SELECT s FROM SincronizacaoHistorico s " +
           "WHERE s.idUtilizador.id = :utilizadorId " +
           "AND s.removido = 0 " +
           "ORDER BY s.dataHoraSincronizacao DESC")
    Page<SincronizacaoHistorico> findByUtilizador(
        @Param("utilizadorId") Integer utilizadorId,
        Pageable pageable
    );

    @Query("SELECT s FROM SincronizacaoHistorico s " +
           "WHERE s.dataHoraSincronizacao BETWEEN :dataInicio AND :dataFim " +
           "AND s.removido = 0 " +
           "ORDER BY s.dataHoraSincronizacao DESC")
    List<SincronizacaoHistorico> findByPeriodo(
        @Param("dataInicio") LocalDateTime dataInicio,
        @Param("dataFim") LocalDateTime dataFim
    );

    @Query("SELECT s FROM SincronizacaoHistorico s " +
           "WHERE s.removido = 0 " +
           "ORDER BY s.dataHoraSincronizacao DESC")
    Optional<SincronizacaoHistorico> findUltimaSincronizacao();

    @Query("SELECT COUNT(s) FROM SincronizacaoHistorico s " +
           "WHERE s.estadoSincronizacao = 'SUCESSO' " +
           "AND s.removido = 0")
    Long countSincronizacoesComSucesso();

    @Query("SELECT COUNT(s) FROM SincronizacaoHistorico s " +
           "WHERE s.estadoSincronizacao = 'ERRO' " +
           "AND s.removido = 0")
    Long countSincronizacoesComErro();
}
