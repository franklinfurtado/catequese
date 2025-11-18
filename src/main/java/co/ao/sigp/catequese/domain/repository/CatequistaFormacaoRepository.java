package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseCatequistaFormacao;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CatequistaFormacaoRepository extends JpaRepository<CatequeseCatequistaFormacao, Integer> {

    @Query("SELECT cf FROM CatequeseCatequistaFormacao cf WHERE cf.removido = 0")
    Page<CatequeseCatequistaFormacao> findAllAtivos(Pageable pageable);

    @Query("SELECT cf FROM CatequeseCatequistaFormacao cf " +
           "WHERE cf.idCatequista.id = :catequistaId " +
           "AND cf.removido = 0")
    List<CatequeseCatequistaFormacao> findByCatequista(@Param("catequistaId") Integer catequistaId);

    @Query("SELECT cf FROM CatequeseCatequistaFormacao cf " +
           "WHERE cf.idFormacao.id = :formacaoId " +
           "AND cf.removido = 0")
    List<CatequeseCatequistaFormacao> findByFormacao(@Param("formacaoId") Integer formacaoId);

    @Query("SELECT cf FROM CatequeseCatequistaFormacao cf " +
           "WHERE cf.idCatequista.id = :catequistaId " +
           "AND cf.dataInicio BETWEEN :dataInicio AND :dataFim " +
           "AND cf.removido = 0")
    List<CatequeseCatequistaFormacao> findByCatequistaAndPeriodo(
        @Param("catequistaId") Integer catequistaId,
        @Param("dataInicio") LocalDate dataInicio,
        @Param("dataFim") LocalDate dataFim
    );

    @Query("SELECT cf FROM CatequeseCatequistaFormacao cf " +
           "WHERE cf.idCatequista.id = :catequistaId " +
           "AND cf.dataTermino IS NULL " +
           "AND cf.removido = 0")
    List<CatequeseCatequistaFormacao> findFormacoesEmAndamento(@Param("catequistaId") Integer catequistaId);

    @Query("SELECT cf FROM CatequeseCatequistaFormacao cf " +
           "WHERE cf.idCatequista.id = :catequistaId " +
           "AND cf.dataTermino IS NOT NULL " +
           "AND cf.removido = 0")
    List<CatequeseCatequistaFormacao> findFormacoesConcluidas(@Param("catequistaId") Integer catequistaId);

    @Query("SELECT COUNT(cf) FROM CatequeseCatequistaFormacao cf " +
           "WHERE cf.idFormacao.id = :formacaoId " +
           "AND cf.removido = 0")
    Long countByFormacao(@Param("formacaoId") Integer formacaoId);
}
