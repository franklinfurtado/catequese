package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.PresencaDTO;
import co.ao.sigp.catequese.domain.model.CatequesePresenca;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PresencaMapper {
    
    public PresencaDTO toDTO(CatequesePresenca entity) {
        if (entity == null) {
            return null;
        }
        
        return PresencaDTO.builder()
                .id(entity.getId())
                .catecumeno(entity.getIdCatecumeno() != null && 
                    entity.getIdCatecumeno().getIdDadosPessoais() != null ? 
                    entity.getIdCatecumeno().getIdDadosPessoais().getNomeCompleto() : null)
                .turma(entity.getIdTurma() != null ? 
                    entity.getIdTurma().getDesignacao() : null)
                .dataAula(entity.getDataAula())
                .status(entity.getStatus())
                .justificativa(entity.getJustificativa())
                .observacoes(entity.getObservacoes())
                .build();
    }
    
    public List<PresencaDTO> toDTOList(List<CatequesePresenca> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public CatequesePresenca toEntity(PresencaDTO dto) {
        if (dto == null) {
            return null;
        }
        
        CatequesePresenca entity = new CatequesePresenca();
        entity.setId(dto.getId());
        entity.setDataAula(dto.getDataAula());
        entity.setStatus(dto.getStatus());
        entity.setJustificativa(dto.getJustificativa());
        entity.setObservacoes(dto.getObservacoes());
        
        return entity;
    }
}
