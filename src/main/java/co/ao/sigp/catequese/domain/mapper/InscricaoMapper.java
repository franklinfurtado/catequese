package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.InscricaoDTO;
import co.ao.sigp.catequese.domain.model.CatequeseInscricoes;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class InscricaoMapper {
    
    public InscricaoDTO toDTO(CatequeseInscricoes entity) {
        if (entity == null) {
            return null;
        }
        
        return InscricaoDTO.builder()
                .id(entity.getId())
                .numeroInscricao(entity.getNumeroInscricao())
                .tipoPessoa(entity.getTipoPessoa())
                .anoLetivo(entity.getIdAnoLetivo() != null ? 
                    entity.getIdAnoLetivo().getDesignacao() : null)
                .centro(entity.getIdCentro() != null ? 
                    entity.getIdCentro().getDesignacao() : null)
                .etapa(entity.getIdEtapa() != null ? 
                    entity.getIdEtapa().getDesignacao() : null)
                .horario(entity.getIdHorario() != null ? 
                    entity.getIdHorario().getDesignacao() : null)
                .tipoInscricao(entity.getTipoInscricao())
                .tipoResidencia(entity.getTipoResidencia())
                .dataInscricao(entity.getDataInscricao())
                .status(entity.getStatus())
                .observacoes(entity.getObservacoes())
                .build();
    }
    
    public List<InscricaoDTO> toDTOList(List<CatequeseInscricoes> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public CatequeseInscricoes toEntity(InscricaoDTO dto) {
        if (dto == null) {
            return null;
        }
        
        CatequeseInscricoes entity = new CatequeseInscricoes();
        entity.setId(dto.getId());
        entity.setNumeroInscricao(dto.getNumeroInscricao());
        entity.setTipoPessoa(dto.getTipoPessoa());
        entity.setTipoInscricao(dto.getTipoInscricao());
        entity.setTipoResidencia(dto.getTipoResidencia());
        entity.setDataInscricao(dto.getDataInscricao());
        entity.setStatus(dto.getStatus());
        entity.setObservacoes(dto.getObservacoes());
        
        return entity;
    }
}
