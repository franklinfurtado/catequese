package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseContactos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContactosRepository extends JpaRepository<CatequeseContactos, Integer> {

    @Query("SELECT c FROM CatequeseContactos c WHERE c.removido = 0")
    Page<CatequeseContactos> findAllAtivos(Pageable pageable);

    @Query("SELECT c FROM CatequeseContactos c " +
           "WHERE c.idDadosPessoais.id = :dadosPessoaisId " +
           "AND c.removido = 0")
    List<CatequeseContactos> findByDadosPessoais(@Param("dadosPessoaisId") Integer dadosPessoaisId);

    @Query("SELECT c FROM CatequeseContactos c " +
           "WHERE c.telefone = :telefone " +
           "AND c.removido = 0")
    Optional<CatequeseContactos> findByTelefone(@Param("telefone") String telefone);

    @Query("SELECT c FROM CatequeseContactos c " +
           "WHERE c.email = :email " +
           "AND c.removido = 0")
    Optional<CatequeseContactos> findByEmail(@Param("email") String email);

    @Query("SELECT c FROM CatequeseContactos c " +
           "WHERE c.tipoContacto = :tipo " +
           "AND c.removido = 0")
    List<CatequeseContactos> findByTipo(@Param("tipo") String tipo);
}
