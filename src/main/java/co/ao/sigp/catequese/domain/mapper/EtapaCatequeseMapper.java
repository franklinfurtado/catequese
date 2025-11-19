package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.EtapaCatequeseDTO;
import co.ao.sigp.catequese.domain.model.CatequeseEtapaCatequese;
import org.springframework.stereotype.Component;

/**
 * Mapper para Etapa de Catequese
 */
@Component
public class EtapaCatequeseMapper {

    /**
     * Converter entidade para DTO
     */
    public EtapaCatequeseDTO toDTO(CatequeseEtapaCatequese entity) {
        if (entity == null) {
            return null;
        }

        EtapaCatequeseDTO dto = new EtapaCatequeseDTO();
        dto.setId(entity.getId());
        dto.setNomeEtapa(entity.getNomeEtapa());
        dto.setDescricao(entity.getDescricao());
        dto.setDuracaoMeses(entity.getDuracaoMeses());
        dto.setIdadeMinima(entity.getIdadeMinima());
        dto.setIdadeMaxima(entity.getIdadeMaxima());
        dto.setOrdemEtapa(entity.getOrdemEtapa());
        
        return dto;
    }

    /**
     * Converter DTO para entidade
     */
    public CatequeseEtapaCatequese toEntity(EtapaCatequeseDTO dto) {
        if (dto == null) {
            return null;
        }

        CatequeseEtapaCatequese entity = new CatequeseEtapaCatequese();
        entity.setId(dto.getId());
        entity.setNomeEtapa(dto.getNomeEtapa());
        entity.setDescricao(dto.getDescricao());
        entity.setDuracaoMeses(dto.getDuracaoMeses());
        entity.setIdadeMinima(dto.getIdadeMinima());
        entity.setIdadeMaxima(dto.getIdadeMaxima());
        entity.setOrdemEtapa(dto.getOrdemEtapa());
        entity.setRemovido((byte) 0);
        
        return entity;
    }

    /**
     * Atualizar entidade com dados do DTO
     */
    public void updateEntity(CatequeseEtapaCatequese entity, EtapaCatequeseDTO dto) {
        if (entity == null || dto == null) {
            return;
        }

        entity.setNomeEtapa(dto.getNomeEtapa());
        entity.setDescricao(dto.getDescricao());
        entity.setDuracaoMeses(dto.getDuracaoMeses());
        entity.setIdadeMinima(dto.getIdadeMinima());
        entity.setIdadeMaxima(dto.getIdadeMaxima());
        entity.setOrdemEtapa(dto.getOrdemEtapa());
    }
}
