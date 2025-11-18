package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.AnoLetivoDTO;
import co.ao.sigp.catequese.domain.model.CatequeseAnoLetivo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class AnoLetivoMapper {
    
    public AnoLetivoDTO toDTO(CatequeseAnoLetivo entity) {
        if (entity == null) {
            return null;
        }
        
        return AnoLetivoDTO.builder()
                .id(entity.getId())
                .designacao(entity.getDesignacao())
                .dataInicio(entity.getDataInicio())
                .dataFim(entity.getDataFim())
                .ativo(entity.getAtivo())
                .observacoes(entity.getObservacoes())
                .build();
    }
    
    public List<AnoLetivoDTO> toDTOList(List<CatequeseAnoLetivo> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public CatequeseAnoLetivo toEntity(AnoLetivoDTO dto) {
        if (dto == null) {
            return null;
        }
        
        CatequeseAnoLetivo entity = new CatequeseAnoLetivo();
        entity.setId(dto.getId());
        entity.setDesignacao(dto.getDesignacao());
        entity.setDataInicio(dto.getDataInicio());
        entity.setDataFim(dto.getDataFim());
        entity.setAtivo(dto.getAtivo());
        entity.setObservacoes(dto.getObservacoes());
        
        return entity;
    }
}
