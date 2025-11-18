package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.GeralDadosPessoais;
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
public interface DadosPessoaisRepository extends JpaRepository<GeralDadosPessoais, Integer> {

    @Query("SELECT d FROM GeralDadosPessoais d WHERE d.removido = 0")
    Page<GeralDadosPessoais> findAllAtivos(Pageable pageable);

    @Query("SELECT d FROM GeralDadosPessoais d WHERE d.numeroDocumento = :numeroDocumento")
    Optional<GeralDadosPessoais> findByNumeroDocumento(@Param("numeroDocumento") String numeroDocumento);

    @Query("SELECT d FROM GeralDadosPessoais d " +
           "WHERE LOWER(d.nomeCompleto) LIKE LOWER(CONCAT('%', :nome, '%')) " +
           "AND d.removido = 0")
    List<GeralDadosPessoais> findByNomeContaining(@Param("nome") String nome);

    @Query("SELECT d FROM GeralDadosPessoais d " +
           "WHERE d.nomeCompleto = :nome " +
           "AND d.dataNascimento = :dataNascimento " +
           "AND d.removido = 0")
    List<GeralDadosPessoais> findPossiveisDuplicatas(
        @Param("nome") String nome,
        @Param("dataNascimento") LocalDate dataNascimento
    );

    @Query("SELECT d FROM GeralDadosPessoais d WHERE d.sexo = :sexo AND d.removido = 0")
    Page<GeralDadosPessoais> findBySexo(@Param("sexo") String sexo, Pageable pageable);
}
