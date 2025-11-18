package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequesePresenca;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PresencaRepository extends JpaRepository<CatequesePresenca, Integer> {
    
    @Query("SELECT p FROM CatequesePresenca p " +
           "WHERE p.idTurmaCatequese.id = :turmaId " +
           "AND p.dataPresenca = :data " +
           "ORDER BY p.idCatecumeno.idDadosPessoais.nomeCompleto")
    List<CatequesePresenca> findByTurmaEData(@Param("turmaId") Integer turmaId, @Param("data") LocalDate data);
    
    @Query("SELECT p FROM CatequesePresenca p " +
           "WHERE p.idCatecumeno.id = :catecumenoId " +
           "ORDER BY p.dataPresenca DESC")
    List<CatequesePresenca> findByCatecumeno(@Param("catecumenoId") Integer catecumenoId);
    
    @Query("SELECT p FROM CatequesePresenca p " +
           "WHERE p.idCatecumeno.id = :catecumenoId " +
           "AND p.dataPresenca BETWEEN :dataInicio AND :dataFim " +
           "ORDER BY p.dataPresenca")
    List<CatequesePresenca> findByCatecumenoPeriodo(
        @Param("catecumenoId") Integer catecumenoId,
        @Param("dataInicio") LocalDate dataInicio,
        @Param("dataFim") LocalDate dataFim
    );
    
    @Query("SELECT p FROM CatequesePresenca p " +
           "WHERE p.idTurmaCatequese.id = :turmaId " +
           "AND p.dataPresenca BETWEEN :dataInicio AND :dataFim " +
           "ORDER BY p.dataPresenca, p.idCatecumeno.idDadosPessoais.nomeCompleto")
    List<CatequesePresenca> findByTurmaPeriodo(
        @Param("turmaId") Integer turmaId,
        @Param("dataInicio") LocalDate dataInicio,
        @Param("dataFim") LocalDate dataFim
    );
    
    @Query("SELECT COUNT(p) FROM CatequesePresenca p " +
           "WHERE p.idCatecumeno.id = :catecumenoId " +
           "AND p.presente = true " +
           "AND p.dataPresenca BETWEEN :dataInicio AND :dataFim")
    Long countPresencas(
        @Param("catecumenoId") Integer catecumenoId,
        @Param("dataInicio") LocalDate dataInicio,
        @Param("dataFim") LocalDate dataFim
    );
    
    @Query("SELECT COUNT(p) FROM CatequesePresenca p " +
           "WHERE p.idCatecumeno.id = :catecumenoId " +
           "AND p.presente = false " +
           "AND p.dataPresenca BETWEEN :dataInicio AND :dataFim")
    Long countFaltas(
        @Param("catecumenoId") Integer catecumenoId,
        @Param("dataInicio") LocalDate dataInicio,
        @Param("dataFim") LocalDate dataFim
    );
    
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM CatequesePresenca p " +
           "WHERE p.idCatecumeno.id = :catecumenoId " +
           "AND p.idTurmaCatequese.id = :turmaId " +
           "AND p.dataPresenca = :data")
    Boolean existsPresenca(
        @Param("catecumenoId") Integer catecumenoId,
        @Param("turmaId") Integer turmaId,
        @Param("data") LocalDate data
    );
    
    @Query("SELECT p FROM CatequesePresenca p " +
           "WHERE p.idCatecumeno.id = :catecumenoId " +
           "AND p.idTurmaCatequese.id = :turmaId " +
           "AND p.dataPresenca = :data")
    Optional<CatequesePresenca> findPresenca(
        @Param("catecumenoId") Integer catecumenoId,
        @Param("turmaId") Integer turmaId,
        @Param("data") LocalDate data
    );
}
