package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.SalaCatequeseDTO;
import co.ao.sigp.catequese.domain.model.CatequeseSalaCatequese;
import org.springframework.stereotype.Component;

/**
 * Mapper para Sala de Catequese
 */
@Component
public class SalaCatequeseMapper {

    /**
     * Converter entidade para DTO
     */
    public SalaCatequeseDTO toDTO(CatequeseSalaCatequese entity) {
        if (entity == null) {
            return null;
        }

        SalaCatequeseDTO dto = new SalaCatequeseDTO();
        dto.setId(entity.getId());
        dto.setNomeSala(entity.getNomeSala());
        dto.setCapacidade(entity.getCapacidade());
        dto.setLocalizacao(entity.getLocalizacao());
        dto.setRecursos(entity.getRecursos());
        dto.setAtiva(entity.getAtiva() == 1);
        
        if (entity.getIdCentroCatequese() != null) {
            dto.setNomeCentro(entity.getIdCentroCatequese().getNomeCentro());
            dto.setCentroId(entity.getIdCentroCatequese().getId());
        }
        
        return dto;
    }

    /**
     * Converter DTO para entidade (requer centro carregado separadamente)
     */
    public CatequeseSalaCatequese toEntity(SalaCatequeseDTO dto) {
        if (dto == null) {
            return null;
        }

        CatequeseSalaCatequese entity = new CatequeseSalaCatequese();
        entity.setId(dto.getId());
        entity.setNomeSala(dto.getNomeSala());
        entity.setCapacidade(dto.getCapacidade());
        entity.setLocalizacao(dto.getLocalizacao());
        entity.setRecursos(dto.getRecursos());
        entity.setAtiva((byte) (dto.getAtiva() != null && dto.getAtiva() ? 1 : 0));
        entity.setRemovido((byte) 0);
        
        return entity;
    }

    /**
     * Atualizar entidade com dados do DTO
     */
    public void updateEntity(CatequeseSalaCatequese entity, SalaCatequeseDTO dto) {
        if (entity == null || dto == null) {
            return;
        }

        entity.setNomeSala(dto.getNomeSala());
        entity.setCapacidade(dto.getCapacidade());
        entity.setLocalizacao(dto.getLocalizacao());
        entity.setRecursos(dto.getRecursos());
        entity.setAtiva((byte) (dto.getAtiva() != null && dto.getAtiva() ? 1 : 0));
    }
}
