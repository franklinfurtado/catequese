package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.CatecumenoDTO;
import co.ao.sigp.catequese.domain.model.CatequeseCatecumeno;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CatecumenoMapper {
    
    public CatecumenoDTO toDTO(CatequeseCatecumeno entity) {
        if (entity == null) {
            return null;
        }
        
        return CatecumenoDTO.builder()
                .id(entity.getId())
                .codigoCatecumeno(entity.getCodigoCatecumeno())
                .nomeCompleto(entity.getIdDadosPessoais() != null ? 
                    entity.getIdDadosPessoais().getNomeCompleto() : null)
                .dataNascimento(entity.getIdDadosPessoais() != null ? 
                    entity.getIdDadosPessoais().getDataNascimento() : null)
                .sexo(entity.getIdDadosPessoais() != null ? 
                    entity.getIdDadosPessoais().getSexo() : null)
                .nacionalidade(entity.getIdDadosPessoais() != null ? 
                    entity.getIdDadosPessoais().getNacionalidade() : null)
                .naturalidade(entity.getIdDadosPessoais() != null ? 
                    entity.getIdDadosPessoais().getNaturalidade() : null)
                .nomePai(entity.getNomePai())
                .nomeMae(entity.getNomeMae())
                .nomeEncarregado(entity.getNomeEncarregado())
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
                .dataCadastro(entity.getDataCriacao())
                .observacoes(entity.getObservacoes())
                .build();
    }
    
    public List<CatecumenoDTO> toDTOList(List<CatequeseCatecumeno> entities) {
        if (entities == null) {
            return null;
        }
        return entities.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public CatequeseCatecumeno toEntity(CatecumenoDTO dto) {
        if (dto == null) {
            return null;
        }
        
        CatequeseCatecumeno entity = new CatequeseCatecumeno();
        entity.setId(dto.getId());
        entity.setCodigoCatecumeno(dto.getCodigoCatecumeno());
        entity.setNomePai(dto.getNomePai());
        entity.setNomeMae(dto.getNomeMae());
        entity.setNomeEncarregado(dto.getNomeEncarregado());
        entity.setAtivo(dto.getAtivo());
        entity.setObservacoes(dto.getObservacoes());
        
        return entity;
    }
}
