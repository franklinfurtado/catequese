package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseSalaCatequese;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SalaCatequeseRepository extends JpaRepository<CatequeseSalaCatequese, Integer> {

    @Query("SELECT s FROM CatequeseSalaCatequese s WHERE s.removido = 0")
    Page<CatequeseSalaCatequese> findAllAtivos(Pageable pageable);

    @Query("SELECT s FROM CatequeseSalaCatequese s WHERE s.codigoSala = :codigo")
    Optional<CatequeseSalaCatequese> findByCodigo(@Param("codigo") String codigo);

    @Query("SELECT s FROM CatequeseSalaCatequese s " +
           "WHERE LOWER(s.nomeSala) LIKE LOWER(CONCAT('%', :nome, '%')) " +
           "AND s.removido = 0")
    List<CatequeseSalaCatequese> findByNomeContaining(@Param("nome") String nome);

    @Query("SELECT s FROM CatequeseSalaCatequese s WHERE s.estadoSala = :estado AND s.removido = 0")
    List<CatequeseSalaCatequese> findByEstado(@Param("estado") String estado);

    @Query("SELECT s FROM CatequeseSalaCatequese s " +
           "WHERE s.idCentroCatequese.id = :centroId " +
           "AND s.removido = 0")
    List<CatequeseSalaCatequese> findByCentro(@Param("centroId") Integer centroId);

    @Query("SELECT s FROM CatequeseSalaCatequese s " +
           "WHERE s.capacidade >= :capacidadeMinima " +
           "AND s.estadoSala = 'DISPONIVEL' " +
           "AND s.removido = 0")
    List<CatequeseSalaCatequese> findByCapacidadeMinima(@Param("capacidadeMinima") Integer capacidadeMinima);
}
