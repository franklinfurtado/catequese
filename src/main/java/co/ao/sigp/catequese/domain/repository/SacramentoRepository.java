package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseSacramento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SacramentoRepository extends JpaRepository<CatequeseSacramento, Integer> {

    @Query("SELECT s FROM CatequeseSacramento s WHERE s.removido = 0")
    Page<CatequeseSacramento> findAllAtivos(Pageable pageable);

    @Query("SELECT s FROM CatequeseSacramento s WHERE s.codigoSacramento = :codigo")
    Optional<CatequeseSacramento> findByCodigo(@Param("codigo") String codigo);

    @Query("SELECT s FROM CatequeseSacramento s " +
           "WHERE LOWER(s.nomeSacramento) LIKE LOWER(CONCAT('%', :nome, '%')) " +
           "AND s.removido = 0")
    List<CatequeseSacramento> findByNomeContaining(@Param("nome") String nome);

    @Query("SELECT s FROM CatequeseSacramento s WHERE s.estadoSacramento = :estado AND s.removido = 0")
    List<CatequeseSacramento> findByEstado(@Param("estado") String estado);

    @Query("SELECT s FROM CatequeseSacramento s " +
           "WHERE s.ordemSacramento = :ordem " +
           "AND s.removido = 0")
    Optional<CatequeseSacramento> findByOrdem(@Param("ordem") Integer ordem);

    @Query("SELECT s FROM CatequeseSacramento s " +
           "WHERE s.removido = 0 " +
           "ORDER BY s.ordemSacramento")
    List<CatequeseSacramento> findAllOrdenados();
}
