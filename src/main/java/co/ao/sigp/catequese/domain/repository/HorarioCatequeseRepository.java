package co.ao.sigp.catequese.domain.repository;

import co.ao.sigp.catequese.domain.model.CatequeseHorarioCatequese;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface HorarioCatequeseRepository extends JpaRepository<CatequeseHorarioCatequese, Integer> {

    @Query("SELECT h FROM CatequeseHorarioCatequese h WHERE h.removido = 0")
    Page<CatequeseHorarioCatequese> findAllAtivos(Pageable pageable);

    @Query("SELECT h FROM CatequeseHorarioCatequese h WHERE h.codigoHorario = :codigo")
    Optional<CatequeseHorarioCatequese> findByCodigo(@Param("codigo") String codigo);

    @Query("SELECT h FROM CatequeseHorarioCatequese h WHERE h.diaSemana = :dia AND h.removido = 0")
    List<CatequeseHorarioCatequese> findByDiaSemana(@Param("dia") String dia);

    @Query("SELECT h FROM CatequeseHorarioCatequese h WHERE h.estadoHorario = :estado AND h.removido = 0")
    List<CatequeseHorarioCatequese> findByEstado(@Param("estado") String estado);

    @Query("SELECT h FROM CatequeseHorarioCatequese h " +
           "WHERE h.idCentroCatequese.id = :centroId " +
           "AND h.removido = 0")
    List<CatequeseHorarioCatequese> findByCentro(@Param("centroId") Integer centroId);

    @Query("SELECT h FROM CatequeseHorarioCatequese h " +
           "WHERE h.diaSemana = :dia " +
           "AND h.horaInicio = :horaInicio " +
           "AND h.horaFim = :horaFim " +
           "AND h.removido = 0")
    List<CatequeseHorarioCatequese> findConflitos(
        @Param("dia") String dia,
        @Param("horaInicio") LocalTime horaInicio,
        @Param("horaFim") LocalTime horaFim
    );
}
