package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.CatequistaDTO;
import co.ao.sigp.catequese.domain.model.CatequeseCatequista;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CatequistaMapper {
    
    public CatequistaDTO toDTO(CatequeseCatequista entity) {
        if (entity == null) {
            return null;
        }
        
        return CatequistaDTO.builder()
                .id(entity.getId())
                .codigoCatequista(entity.getCodigoCatequista())
                .nomeCompleto(entity.getIdDadosPessoais() != null ? 
                    entity.getIdDadosPessoais().getNomeCompleto() : null)
                .dataNascimento(entity.getIdDadosPessoais() != null ? 
                    entity.getIdDadosPessoais().getDataNascimento() : null)
                .sexo(entity.getIdDadosPessoais() != null ? 
                    entity.getIdDadosPessoais().getSexo() : null)
                .nacionalidade(entity.getIdDadosPessoais() != null ? 
                    entity.getIdDadosPessoais().getNacionalidade() : null)
                .nivelAcademico(entity.getNivelAcademico())
                .profissao(entity.getProfissao())
                .tipoResidencia(entity.getTipoResidencia())
                .telefones(entity.getIdDadosPessoais() != null && 
                    entity.getIdDadosPessoais().getContactos() != null ? 
                    entity.getIdDadosPessoais().getContactos().stream()
                        .map(c -> c.getTelefone())
                        .filter(t -> t != null)
                        .collect(Collectors.toList()) : null)
                .emails(entity.getIdDadosPessoais() != null && 
                    entity.getIdDadosPessoais().getContactos() != null ? 
                    entity.getIdDadosPessoais().getContactos().stream()
                        .map(c -> c.getEmail())
                        .filter(e -> e != null)
                        .collect(Collectors.toList()) : null)
                .endereco(entity.getIdDadosPessoais() != null && 
                    entity.getIdDadosPessoais().getEndereco() != null ? 
                    entity.getIdDadosPessoais().getEndereco().getEnderecoCompleto() : null)
                .ativo(entity.getAtivo())
                .dataAdmissao(entity.getDataAdmissao())
                .observacoes(entity.getObservacoes())
                .build();
    }
    
    public List<CatequistaDTO> toDTOList(List<CatequeseCatequista> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public CatequeseCatequista toEntity(CatequistaDTO dto) {
        if (dto == null) {
            return null;
        }
        
        CatequeseCatequista entity = new CatequeseCatequista();
        entity.setId(dto.getId());
        entity.setCodigoCatequista(dto.getCodigoCatequista());
        entity.setNivelAcademico(dto.getNivelAcademico());
        entity.setProfissao(dto.getProfissao());
        entity.setTipoResidencia(dto.getTipoResidencia());
        entity.setAtivo(dto.getAtivo());
        entity.setDataAdmissao(dto.getDataAdmissao());
        entity.setObservacoes(dto.getObservacoes());
        
        return entity;
    }
}
