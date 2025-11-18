package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.CentroCatequeseDTO;
import co.ao.sigp.catequese.domain.model.CatequeseCentroCatequese;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CentroCatequeseMapper {
    
    public CentroCatequeseDTO toDTO(CatequeseCentroCatequese entity) {
        if (entity == null) {
            return null;
        }
        
        return CentroCatequeseDTO.builder()
                .id(entity.getId())
                .designacao(entity.getDesignacao())
                .paroquia(entity.getIdParoquia() != null ? 
                    entity.getIdParoquia().getDesignacao() : null)
                .telefone(entity.getTelefone())
                .email(entity.getEmail())
                .responsavel(entity.getResponsavel())
                .ativo(entity.getAtivo())
                .observacoes(entity.getObservacoes())
                .build();
    }
    
    public List<CentroCatequeseDTO> toDTOList(List<CatequeseCentroCatequese> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public CatequeseCentroCatequese toEntity(CentroCatequeseDTO dto) {
        if (dto == null) {
            return null;
        }
        
        CatequeseCentroCatequese entity = new CatequeseCentroCatequese();
        entity.setId(dto.getId());
        entity.setDesignacao(dto.getDesignacao());
        entity.setTelefone(dto.getTelefone());
        entity.setEmail(dto.getEmail());
        entity.setResponsavel(dto.getResponsavel());
        entity.setAtivo(dto.getAtivo());
        entity.setObservacoes(dto.getObservacoes());
        
        return entity;
    }
}
