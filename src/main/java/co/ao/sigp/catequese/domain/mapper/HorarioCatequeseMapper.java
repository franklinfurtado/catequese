package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.HorarioCatequeseDTO;
import co.ao.sigp.catequese.domain.model.CatequeseHorarioCatequese;
import org.springframework.stereotype.Component;

/**
 * Mapper para Horário de Catequese
 */
@Component
public class HorarioCatequeseMapper {

    /**
     * Converter entidade para DTO
     */
    public HorarioCatequeseDTO toDTO(CatequeseHorarioCatequese entity) {
        if (entity == null) {
            return null;
        }

        HorarioCatequeseDTO dto = new HorarioCatequeseDTO();
        dto.setId(entity.getId());
        dto.setDiaSemana(entity.getDiaSemana());
        dto.setHoraInicio(entity.getHoraInicio());
        dto.setHoraFim(entity.getHoraFim());
        dto.setPeriodo(entity.getPeriodo());
        dto.setObservacoes(entity.getObservacoes());
        
        return dto;
    }

    /**
     * Converter DTO para entidade
     */
    public CatequeseHorarioCatequese toEntity(HorarioCatequeseDTO dto) {
        if (dto == null) {
            return null;
        }

        CatequeseHorarioCatequese entity = new CatequeseHorarioCatequese();
        entity.setId(dto.getId());
        entity.setDiaSemana(dto.getDiaSemana());
        entity.setHoraInicio(dto.getHoraInicio());
        entity.setHoraFim(dto.getHoraFim());
        entity.setPeriodo(dto.getPeriodo());
        entity.setObservacoes(dto.getObservacoes());
        entity.setRemovido((byte) 0);
        
        return entity;
    }

    /**
     * Atualizar entidade com dados do DTO
     */
    public void updateEntity(CatequeseHorarioCatequese entity, HorarioCatequeseDTO dto) {
        if (entity == null || dto == null) {
            return;
        }

        entity.setDiaSemana(dto.getDiaSemana());
        entity.setHoraInicio(dto.getHoraInicio());
        entity.setHoraFim(dto.getHoraFim());
        entity.setPeriodo(dto.getPeriodo());
        entity.setObservacoes(dto.getObservacoes());
    }
}
