package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseCatequista;
import co.ao.sigp.catequese.domain.model.enums.TipoCatequista;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repositório para operações de persistência de Catequistas
 * 
 * @author SIGP-Catequese
 * @version 1.0
 */
@Repository
public interface CatequistaRepository extends JpaRepository<CatequeseCatequista, Integer> {
    
    /**
     * Busca todos os catequistas ativos
     */
    @Query("SELECT c FROM CatequeseCatequista c WHERE c.removido = 0 ORDER BY c.idDadosPessoais.nomeCompleto")
    Page<CatequeseCatequista> findAllAtivos(Pageable pageable);
    
    /**
     * Busca todos os catequistas ativos sem paginação
     */
    @Query("SELECT c FROM CatequeseCatequista c WHERE c.removido = 0 ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatequista> findAllAtivos();
    
    /**
     * Busca catequista por código único
     */
    @Query("SELECT c FROM CatequeseCatequista c WHERE c.codigoCatequista = :codigo AND c.removido = 0")
    Optional<CatequeseCatequista> findByCodigo(@Param("codigo") String codigo);
    
    /**
     * Busca catequistas por nome
     */
    @Query("SELECT c FROM CatequeseCatequista c " +
           "WHERE LOWER(c.idDadosPessoais.nomeCompleto) LIKE LOWER(CONCAT('%', :nome, '%')) " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatequista> findByNomeContaining(@Param("nome") String nome);
    
    /**
     * Busca catequistas por tipo (Residente ou Auxiliar)
     */
    @Query("SELECT c FROM CatequeseCatequista c " +
           "WHERE c.tipoCatequista = :tipo " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatequista> findByTipo(@Param("tipo") TipoCatequista tipo);
    
    /**
     * Busca catequistas residentes
     */
    @Query("SELECT c FROM CatequeseCatequista c " +
           "WHERE c.tipoCatequista = 'RESIDENTE' " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatequista> findResidentes();
    
    /**
     * Busca catequistas auxiliares
     */
    @Query("SELECT c FROM CatequeseCatequista c " +
           "WHERE c.tipoCatequista = 'AUXILIAR' " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatequista> findAuxiliares();
    
    /**
     * Busca catequistas disponíveis (sem turma atribuída em determinado horário)
     */
    @Query("SELECT c FROM CatequeseCatequista c " +
           "WHERE c.removido = 0 " +
           "AND c.id NOT IN (" +
           "    SELECT ct.catequista.id FROM CatequeseCatequistaTurma ct " +
           "    WHERE ct.turma.idHorarioCatequese.id = :horarioId" +
           ") " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatequista> findDisponiveis(@Param("horarioId") Integer horarioId);
    
    /**
     * Busca catequistas por centro de catequese
     */
    @Query("SELECT DISTINCT c FROM CatequeseCatequista c " +
           "JOIN c.turmas t " +
           "WHERE t.idCentroCatequese.id = :centroId " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatequista> findByCentro(@Param("centroId") Integer centroId);
    
    /**
     * Busca catequistas por turma
     */
    @Query("SELECT DISTINCT c FROM CatequeseCatequista c " +
           "JOIN c.turmas t " +
           "WHERE t.id = :turmaId " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatequista> findByTurma(@Param("turmaId") Integer turmaId);
    
    /**
     * Busca catequistas com formação específica
     */
    @Query("SELECT DISTINCT c FROM CatequeseCatequista c " +
           "JOIN c.formacoes cf " +
           "WHERE cf.formacao.id = :formacaoId " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatequista> findByFormacao(@Param("formacaoId") Integer formacaoId);
    
    /**
     * Busca catequistas sem formação completa
     */
    @Query("SELECT c FROM CatequeseCatequista c " +
           "WHERE c.removido = 0 " +
           "AND (SELECT COUNT(cf) FROM CatequeseCatequistaFormacao cf WHERE cf.catequista.id = c.id) = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatequista> findSemFormacao();
    
    /**
     * Validação de duplicatas
     */
    @Query("SELECT c FROM CatequeseCatequista c " +
           "WHERE c.idDadosPessoais.nomeCompleto = :nome " +
           "AND c.idDadosPessoais.dataNascimento = :dataNascimento " +
           "AND c.removido = 0")
    List<CatequeseCatequista> findPossiveisDuplicatas(
        @Param("nome") String nome,
        @Param("dataNascimento") LocalDate dataNascimento
    );
    
    /**
     * Conta catequistas ativos
     */
    @Query("SELECT COUNT(c) FROM CatequeseCatequista c WHERE c.removido = 0")
    Long countAtivos();
    
    /**
     * Conta catequistas por tipo
     */
    @Query("SELECT COUNT(c) FROM CatequeseCatequista c " +
           "WHERE c.tipoCatequista = :tipo AND c.removido = 0")
    Long countByTipo(@Param("tipo") TipoCatequista tipo);
    
    /**
     * Verifica se existe catequista com determinado código
     */
    @Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM CatequeseCatequista c " +
           "WHERE c.codigoCatequista = :codigo AND c.removido = 0")
    Boolean existsByCodigo(@Param("codigo") String codigo);
    
    /**
     * Busca catequistas inativos
     */
    @Query("SELECT c FROM CatequeseCatequista c WHERE c.removido = 1 ORDER BY c.dataCriacao DESC")
    List<CatequeseCatequista> findInativos();
}
