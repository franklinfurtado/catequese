package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.UtilitarioEndereco;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnderecoRepository extends JpaRepository<UtilitarioEndereco, Integer> {

    @Query("SELECT e FROM UtilitarioEndereco e WHERE e.removido = 0")
    Page<UtilitarioEndereco> findAllAtivos(Pageable pageable);

    @Query("SELECT e FROM UtilitarioEndereco e " +
           "WHERE e.idDadosPessoais.id = :dadosPessoaisId " +
           "AND e.removido = 0")
    List<UtilitarioEndereco> findByDadosPessoais(@Param("dadosPessoaisId") Integer dadosPessoaisId);

    @Query("SELECT e FROM UtilitarioEndereco e " +
           "WHERE e.idMunicipio.id = :municipioId " +
           "AND e.removido = 0")
    List<UtilitarioEndereco> findByMunicipio(@Param("municipioId") Integer municipioId);

    @Query("SELECT e FROM UtilitarioEndereco e " +
           "WHERE e.idProvincia.id = :provinciaId " +
           "AND e.removido = 0")
    List<UtilitarioEndereco> findByProvincia(@Param("provinciaId") Integer provinciaId);

    @Query("SELECT e FROM UtilitarioEndereco e " +
           "WHERE e.idPais.id = :paisId " +
           "AND e.removido = 0")
    List<UtilitarioEndereco> findByPais(@Param("paisId") Integer paisId);

    @Query("SELECT e FROM UtilitarioEndereco e " +
           "WHERE LOWER(e.bairro) LIKE LOWER(CONCAT('%', :bairro, '%')) " +
           "AND e.removido = 0")
    List<UtilitarioEndereco> findByBairroContaining(@Param("bairro") String bairro);
}
