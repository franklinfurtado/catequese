package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.SacramentoDTO;
import co.ao.sigp.catequese.domain.model.CatequeseSacramento;
import org.springframework.stereotype.Component;

/**
 * Mapper para Sacramento
 */
@Component
public class SacramentoMapper {

    /**
     * Converter entidade para DTO
     */
    public SacramentoDTO toDTO(CatequeseSacramento entity) {
        if (entity == null) {
            return null;
        }

        SacramentoDTO dto = new SacramentoDTO();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setDescricao(entity.getDescricao());
        dto.setObrigatorio(entity.getObrigatorio() == 1);
        dto.setOrdemRecepcao(entity.getOrdemRecepcao());
        
        return dto;
    }

    /**
     * Converter DTO para entidade
     */
    public CatequeseSacramento toEntity(SacramentoDTO dto) {
        if (dto == null) {
            return null;
        }

        CatequeseSacramento entity = new CatequeseSacramento();
        entity.setId(dto.getId());
        entity.setNome(dto.getNome());
        entity.setDescricao(dto.getDescricao());
        entity.setObrigatorio((byte) (dto.getObrigatorio() != null && dto.getObrigatorio() ? 1 : 0));
        entity.setOrdemRecepcao(dto.getOrdemRecepcao());
        entity.setRemovido((byte) 0);
        
        return entity;
    }

    /**
     * Atualizar entidade com dados do DTO
     */
    public void updateEntity(CatequeseSacramento entity, SacramentoDTO dto) {
        if (entity == null || dto == null) {
            return;
        }

        entity.setNome(dto.getNome());
        entity.setDescricao(dto.getDescricao());
        entity.setObrigatorio((byte) (dto.getObrigatorio() != null && dto.getObrigatorio() ? 1 : 0));
        entity.setOrdemRecepcao(dto.getOrdemRecepcao());
    }
}
