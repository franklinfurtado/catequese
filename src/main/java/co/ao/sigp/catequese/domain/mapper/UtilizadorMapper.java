package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.UtilizadorDTO;
import co.ao.sigp.catequese.domain.model.SegurancaUtilizador;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class UtilizadorMapper {
    
    public UtilizadorDTO toDTO(SegurancaUtilizador entity) {
        if (entity == null) {
            return null;
        }
        
        return UtilizadorDTO.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .nome(entity.getNome())
                .email(entity.getEmail())
                .perfil(entity.getPerfil() != null ? 
                    entity.getPerfil().getNome() : null)
                .status(entity.getStatus())
                .ativo(entity.getStatus() != null && entity.getStatus().equals("ATIVO"))
                .observacoes(entity.getObservacoes())
                .build();
    }
    
    public List<UtilizadorDTO> toDTOList(List<SegurancaUtilizador> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public SegurancaUtilizador toEntity(UtilizadorDTO dto) {
        if (dto == null) {
            return null;
        }
        
        SegurancaUtilizador entity = new SegurancaUtilizador();
        entity.setId(dto.getId());
        entity.setUsername(dto.getUsername());
        entity.setNome(dto.getNome());
        entity.setEmail(dto.getEmail());
        entity.setStatus(dto.getStatus());
        entity.setObservacoes(dto.getObservacoes());
        
        return entity;
    }
}
