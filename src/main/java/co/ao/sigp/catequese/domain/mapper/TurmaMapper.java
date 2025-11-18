package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.TurmaDTO;
import co.ao.sigp.catequese.domain.model.CatequeseTurmaCatequese;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class TurmaMapper {
    
    public TurmaDTO toDTO(CatequeseTurmaCatequese entity) {
        if (entity == null) {
            return null;
        }
        
        return TurmaDTO.builder()
                .id(entity.getId())
                .codigoTurma(entity.getCodigoTurma())
                .designacao(entity.getDesignacao())
                .anoLetivo(entity.getIdAnoLetivo() != null ? 
                    entity.getIdAnoLetivo().getDesignacao() : null)
                .etapa(entity.getIdEtapaCatequese() != null ? 
                    entity.getIdEtapaCatequese().getDesignacao() : null)
                .centro(entity.getIdCentroCatequese() != null ? 
                    entity.getIdCentroCatequese().getDesignacao() : null)
                .horario(entity.getIdHorario() != null ? 
                    entity.getIdHorario().getDesignacao() : null)
                .sala(entity.getIdSalaCatequese() != null ? 
                    entity.getIdSalaCatequese().getDesignacao() : null)
                .horaInicio(entity.getIdHorario() != null ? 
                    entity.getIdHorario().getHoraInicio() : null)
                .horaFim(entity.getIdHorario() != null ? 
                    entity.getIdHorario().getHoraFim() : null)
                .diaSemana(entity.getIdHorario() != null ? 
                    entity.getIdHorario().getDiaSemana() : null)
                .capacidadeMaxima(entity.getIdSalaCatequese() != null ? 
                    entity.getIdSalaCatequese().getCapacidade() : null)
                .totalCatecumenos(entity.getCatecumenoTurmas() != null ? 
                    entity.getCatecumenoTurmas().size() : 0)
                .ativa(entity.getAtiva())
                .observacoes(entity.getObservacoes())
                .build();
    }
    
    public List<TurmaDTO> toDTOList(List<CatequeseTurmaCatequese> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public CatequeseTurmaCatequese toEntity(TurmaDTO dto) {
        if (dto == null) {
            return null;
        }
        
        CatequeseTurmaCatequese entity = new CatequeseTurmaCatequese();
        entity.setId(dto.getId());
        entity.setCodigoTurma(dto.getCodigoTurma());
        entity.setDesignacao(dto.getDesignacao());
        entity.setAtiva(dto.getAtiva());
        entity.setObservacoes(dto.getObservacoes());
        
        return entity;
    }
}
