package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseCatecumeno;
import co.ao.sigp.catequese.domain.model.enums.EstadoDeInscricao;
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
 * Repositório para operações de persistência de Catecumenos
 * 
 * @author SIGP-Catequese
 * @version 1.0
 */
@Repository
public interface CatecumenoRepository extends JpaRepository<CatequeseCatecumeno, Integer> {
    
    /**
     * Busca todos os catecumenos ativos (não removidos)
     */
    @Query("SELECT c FROM CatequeseCatecumeno c WHERE c.removido = 0 ORDER BY c.idDadosPessoais.nomeCompleto")
    Page<CatequeseCatecumeno> findAllAtivos(Pageable pageable);
    
    /**
     * Busca todos os catecumenos ativos sem paginação
     */
    @Query("SELECT c FROM CatequeseCatecumeno c WHERE c.removido = 0 ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatecumeno> findAllAtivos();
    
    /**
     * Busca catecumeno por código único
     */
    @Query("SELECT c FROM CatequeseCatecumeno c WHERE c.codigoCatecumeno = :codigo AND c.removido = 0")
    Optional<CatequeseCatecumeno> findByCodigo(@Param("codigo") String codigo);
    
    /**
     * Busca catecumenos por nome (busca parcial, case-insensitive)
     */
    @Query("SELECT c FROM CatequeseCatecumeno c " +
           "WHERE LOWER(c.idDadosPessoais.nomeCompleto) LIKE LOWER(CONCAT('%', :nome, '%')) " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatecumeno> findByNomeContaining(@Param("nome") String nome);
    
    /**
     * Busca catecumenos por estado de inscrição
     */
    @Query("SELECT c FROM CatequeseCatecumeno c " +
           "WHERE c.estadoDeInscricao = :estado " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatecumeno> findByEstadoInscricao(@Param("estado") EstadoDeInscricao estado);
    
    /**
     * Busca catecumenos por centro de catequese
     */
    @Query("SELECT DISTINCT c FROM CatequeseCatecumeno c " +
           "JOIN c.turmas t " +
           "WHERE t.idCentroCatequese.id = :centroId " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatecumeno> findByCentro(@Param("centroId") Integer centroId);
    
    /**
     * Busca catecumenos por etapa de catequese
     */
    @Query("SELECT DISTINCT c FROM CatequeseCatecumeno c " +
           "JOIN c.turmas t " +
           "WHERE t.idEtapaCatequese.id = :etapaId " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatecumeno> findByEtapa(@Param("etapaId") Integer etapaId);
    
    /**
     * Busca catecumenos por turma
     */
    @Query("SELECT DISTINCT c FROM CatequeseCatecumeno c " +
           "JOIN c.turmas t " +
           "WHERE t.id = :turmaId " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatecumeno> findByTurma(@Param("turmaId") Integer turmaId);
    
    /**
     * Validação de duplicatas - busca catecumenos com mesmo nome e data de nascimento
     */
    @Query("SELECT c FROM CatequeseCatecumeno c " +
           "WHERE c.idDadosPessoais.nomeCompleto = :nome " +
           "AND c.idDadosPessoais.dataNascimento = :dataNascimento " +
           "AND c.removido = 0")
    List<CatequeseCatecumeno> findPossiveisDuplicatas(
        @Param("nome") String nome, 
        @Param("dataNascimento") LocalDate dataNascimento
    );
    
    /**
     * Busca catecumenos por faixa etária
     */
    @Query("SELECT c FROM CatequeseCatecumeno c " +
           "WHERE c.idDadosPessoais.dataNascimento BETWEEN :dataInicio AND :dataFim " +
           "AND c.removido = 0 " +
           "ORDER BY c.idDadosPessoais.dataNascimento DESC")
    List<CatequeseCatecumeno> findByFaixaEtaria(
        @Param("dataInicio") LocalDate dataInicio,
        @Param("dataFim") LocalDate dataFim
    );
    
    /**
     * Conta catecumenos ativos
     */
    @Query("SELECT COUNT(c) FROM CatequeseCatecumeno c WHERE c.removido = 0")
    Long countAtivos();
    
    /**
     * Conta catecumenos por estado de inscrição
     */
    @Query("SELECT COUNT(c) FROM CatequeseCatecumeno c " +
           "WHERE c.estadoDeInscricao = :estado AND c.removido = 0")
    Long countByEstadoInscricao(@Param("estado") EstadoDeInscricao estado);
    
    /**
     * Verifica se existe catecumeno com determinado código
     */
    @Query("SELECT CASE WHEN COUNT(c) > 0 THEN true ELSE false END FROM CatequeseCatecumeno c " +
           "WHERE c.codigoCatecumeno = :codigo AND c.removido = 0")
    Boolean existsByCodigo(@Param("codigo") String codigo);
    
    /**
     * Busca catecumenos sem sacramento específico
     */
    @Query("SELECT c FROM CatequeseCatecumeno c " +
           "WHERE c.removido = 0 " +
           "AND c.id NOT IN (" +
           "    SELECT cs.catecumeno.id FROM CatequeseCatecumenoSacramento cs " +
           "    WHERE cs.sacramento.id = :sacramentoId" +
           ") " +
           "ORDER BY c.idDadosPessoais.nomeCompleto")
    List<CatequeseCatecumeno> findSemSacramento(@Param("sacramentoId") Integer sacramentoId);
    
    /**
     * Busca catecumenos inativos (removidos)
     */
    @Query("SELECT c FROM CatequeseCatecumeno c WHERE c.removido = 1 ORDER BY c.dataCriacao DESC")
    List<CatequeseCatecumeno> findInativos();
}
