package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.Paroquia;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParoquiaRepository extends JpaRepository<Paroquia, Integer> {

    @Query("SELECT p FROM Paroquia p WHERE p.removido = 0")
    Page<Paroquia> findAllAtivos(Pageable pageable);

    @Query("SELECT p FROM Paroquia p WHERE p.codigoParoquia = :codigo")
    Optional<Paroquia> findByCodigo(@Param("codigo") String codigo);

    @Query("SELECT p FROM Paroquia p " +
           "WHERE LOWER(p.nomeParoquia) LIKE LOWER(CONCAT('%', :nome, '%')) " +
           "AND p.removido = 0")
    List<Paroquia> findByNomeContaining(@Param("nome") String nome);

    @Query("SELECT p FROM Paroquia p WHERE p.estadoParoquia = :estado AND p.removido = 0")
    List<Paroquia> findByEstado(@Param("estado") String estado);

    @Query("SELECT p FROM Paroquia p " +
           "WHERE p.idDiocese.id = :dioceseId " +
           "AND p.removido = 0")
    List<Paroquia> findByDiocese(@Param("dioceseId") Integer dioceseId);
}
