package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseTurmaCatequese;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositório para operações de persistência de Turmas
 * 
 * @author SIGP-Catequese
 * @version 1.0
 */
@Repository
public interface TurmaRepository extends JpaRepository<CatequeseTurmaCatequese, Integer> {
    
    @Query("SELECT t FROM CatequeseTurmaCatequese t WHERE t.removido = 0 ORDER BY t.nomeTurma")
    Page<CatequeseTurmaCatequese> findAllAtivas(Pageable pageable);
    
    @Query("SELECT t FROM CatequeseTurmaCatequese t WHERE t.removido = 0 ORDER BY t.nomeTurma")
    List<CatequeseTurmaCatequese> findAllAtivas();
    
    @Query("SELECT t FROM CatequeseTurmaCatequese t WHERE t.codigoTurma = :codigo AND t.removido = 0")
    Optional<CatequeseTurmaCatequese> findByCodigo(@Param("codigo") String codigo);
    
    @Query("SELECT t FROM CatequeseTurmaCatequese t " +
           "WHERE LOWER(t.nomeTurma) LIKE LOWER(CONCAT('%', :nome, '%')) " +
           "AND t.removido = 0 ORDER BY t.nomeTurma")
    List<CatequeseTurmaCatequese> findByNomeContaining(@Param("nome") String nome);
    
    @Query("SELECT t FROM CatequeseTurmaCatequese t " +
           "WHERE t.idCentroCatequese.id = :centroId " +
           "AND t.removido = 0 ORDER BY t.nomeTurma")
    List<CatequeseTurmaCatequese> findByCentro(@Param("centroId") Integer centroId);
    
    @Query("SELECT t FROM CatequeseTurmaCatequese t " +
           "WHERE t.idEtapaCatequese.id = :etapaId " +
           "AND t.removido = 0 ORDER BY t.nomeTurma")
    List<CatequeseTurmaCatequese> findByEtapa(@Param("etapaId") Integer etapaId);
    
    @Query("SELECT t FROM CatequeseTurmaCatequese t " +
           "WHERE t.idAnoLetivo.id = :anoLetivoId " +
           "AND t.removido = 0 ORDER BY t.nomeTurma")
    List<CatequeseTurmaCatequese> findByAnoLetivo(@Param("anoLetivoId") Integer anoLetivoId);
    
    @Query("SELECT t FROM CatequeseTurmaCatequese t " +
           "WHERE t.idHorarioCatequese.id = :horarioId " +
           "AND t.removido = 0 ORDER BY t.nomeTurma")
    List<CatequeseTurmaCatequese> findByHorario(@Param("horarioId") Integer horarioId);
    
    @Query("SELECT t FROM CatequeseTurmaCatequese t " +
           "WHERE t.idSalaCatequese.id = :salaId " +
           "AND t.removido = 0 ORDER BY t.nomeTurma")
    List<CatequeseTurmaCatequese> findBySala(@Param("salaId") Integer salaId);
    
    @Query("SELECT t FROM CatequeseTurmaCatequese t " +
           "WHERE t.idCentroCatequese.id = :centroId " +
           "AND t.idEtapaCatequese.id = :etapaId " +
           "AND t.idAnoLetivo.id = :anoLetivoId " +
           "AND t.removido = 0 ORDER BY t.nomeTurma")
    List<CatequeseTurmaCatequese> findByCentroEtapaAno(
        @Param("centroId") Integer centroId,
        @Param("etapaId") Integer etapaId,
        @Param("anoLetivoId") Integer anoLetivoId
    );
    
    @Query("SELECT COUNT(c) FROM CatequeseCatecumenoTurma c WHERE c.turma.id = :turmaId")
    Long countCatecumenos(@Param("turmaId") Integer turmaId);
    
    @Query("SELECT COUNT(c) FROM CatequeseCatequistaTurma c WHERE c.turma.id = :turmaId")
    Long countCatequistas(@Param("turmaId") Integer turmaId);
    
    @Query("SELECT CASE WHEN COUNT(t) > 0 THEN true ELSE false END FROM CatequeseTurmaCatequese t " +
           "WHERE t.idHorarioCatequese.id = :horarioId " +
           "AND t.idSalaCatequese.id = :salaId " +
           "AND t.removido = 0")
    Boolean existsConflito(@Param("horarioId") Integer horarioId, @Param("salaId") Integer salaId);
    
    @Query("SELECT COUNT(t) FROM CatequeseTurmaCatequese t WHERE t.removido = 0")
    Long countAtivas();
    
    @Query("SELECT CASE WHEN COUNT(t) > 0 THEN true ELSE false END FROM CatequeseTurmaCatequese t " +
           "WHERE t.codigoTurma = :codigo AND t.removido = 0")
    Boolean existsByCodigo(@Param("codigo") String codigo);
}
