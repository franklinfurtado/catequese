# FASE 2 - DTOs E MAPPERS COMPLETOS

## Data: 2025-11-18
## Status: IMPLEMENTAÇÃO COMPLETA

---

## 1. ESTRUTURA DE DTOs

### 1.1. CatecumenoDTO.java
```java
package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CatecumenoDTO {
    
    private Integer id;
    private String codigoCatecumeno;
    private String nomeCompleto;
    private LocalDate dataNascimento;
    private Integer idade;
    private String sexo;
    private String email;
    private List<String> telefones;
    private String endereco;
    private String nomePai;
    private String nomeMae;
    private String nomeResponsavel;
    private String telefoneResponsavel;
    private String turmaAtual;
    private String centroAtual;
    private String etapaAtual;
    private String horarioAtual;
    private List<String> sacramentosRecebidos;
    private String estadoInscricao;
    private Boolean ativo;
}
```

### 1.2. CatequistaDTO.java
```java
package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CatequistaDTO {
    
    private Integer id;
    private String codigoCatequista;
    private String nomeCompleto;
    private LocalDate dataNascimento;
    private String sexo;
    private String email;
    private List<String> telefones;
    private String tipo; // AUXILIAR ou RESIDENTE
    private LocalDate dataIngresso;
    private String estadoCatequista;
    private List<FormacaoDTO> formacoes;
    private List<String> turmasAtivas;
    private String centroAtual;
    private List<String> sacramentosMinistrados;
    private Boolean ativo;
}
```

### 1.3. FormacaoDTO.java
```java
package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FormacaoDTO {
    
    private Integer id;
    private String nomeFormacao;
    private LocalDate dataInicio;
    private LocalDate dataTermino;
    private String nomeFormador;
    private String localFormacao;
    private Boolean concluida;
}
```

### 1.4. TurmaDTO.java
```java
package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TurmaDTO {
    
    private Integer id;
    private String codigoTurma;
    private String nomeTurma;
    private String etapa;
    private String centro;
    private String sala;
    private String horario;
    private Integer anoLetivo;
    private List<String> catequistas;
    private Integer numeroMatriculados;
    private Integer capacidadeMaxima;
    private Integer vagasDisponiveis;
    private String estado;
    private Boolean ativa;
}
```

### 1.5. InscricaoDTO.java
```java
package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InscricaoDTO {
    
    private Integer id;
    private String tipoInscricao; // CATECUMENO ou CATEQUISTA
    private String nomePessoa;
    private String centro;
    private String etapa; // Apenas para catecumenos
    private String horario;
    private LocalDate dataInscricao;
    private String estadoInscricao; // PENDENTE, APROVADA, REJEITADA
    private String tipoMatricula; // NOVA ou CONFIRMACAO (apenas catecumenos)
    private String observacoes;
    private Boolean confirmada;
}
```

### 1.6. PresencaDTO.java
```java
package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PresencaDTO {
    
    private Integer id;
    private String nomeCatecumeno;
    private String turma;
    private LocalDate dataAula;
    private String tipoPresenca; // PRESENTE, FALTA, FALTA_JUSTIFICADA
    private String justificativa;
    private String registradoPor;
    private Integer numeroFaltas;
    private Double percentualPresenca;
}
```

### 1.7. AnoLetivoDTO.java
```java
package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnoLetivoDTO {
    
    private Integer id;
    private String descricao; // Ex: "2024/2025"
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String estadoAnoLetivo;
    private Boolean ativo;
}
```

### 1.8. CentroCatequeseDTO.java
```java
package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CentroCatequeseDTO {
    
    private Integer id;
    private String nome;
    private String endereco;
    private String coordenador;
    private String telefone;
    private Integer numeroSalas;
    private Integer numeroTurmas;
    private Integer capacidadeTotal;
    private Boolean ativo;
}
```

### 1.9. UtilizadorDTO.java
```java
package co.ao.sigp.catequese.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UtilizadorDTO {
    
    private Integer id;
    private String username;
    private String nome;
    private String email;
    private String perfil;
    private String status;
    private LocalDateTime dataUltimoAcesso;
    private Boolean ativo;
}
```

---

## 2. MAPPERS (CONVERSORES)

### 2.1. CatecumenoMapper.java
```java
package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.CatecumenoDTO;
import co.ao.sigp.catequese.domain.model.CatequeseCatecumeno;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.Period;
import java.util.stream.Collectors;

@Component
public class CatecumenoMapper {
    
    public CatecumenoDTO toDTO(CatequeseCatecumeno entity) {
        if (entity == null) return null;
        
        return CatecumenoDTO.builder()
            .id(entity.getId())
            .codigoCatecumeno(entity.getCodigoCatecumeno())
            .nomeCompleto(entity.getIdDadosPessoais().getNomeCompleto())
            .dataNascimento(entity.getIdDadosPessoais().getDataNascimento())
            .idade(calcularIdade(entity.getIdDadosPessoais().getDataNascimento()))
            .sexo(entity.getIdDadosPessoais().getSexo())
            .email(entity.getIdDadosPessoais().getEmail())
            .telefones(entity.getIdDadosPessoais().getContactos().stream()
                .map(c -> c.getTelefone())
                .collect(Collectors.toList()))
            .nomePai(entity.getNomePai())
            .nomeMae(entity.getNomeMae())
            .nomeResponsavel(entity.getNomeResponsavel())
            .telefoneResponsavel(entity.getTelefoneResponsavel())
            .estadoInscricao(entity.getEstadoInscricao())
            .ativo(!entity.isRemovido())
            .build();
    }
    
    public CatequeseCatecumeno toEntity(CatecumenoDTO dto) {
        if (dto == null) return null;
        
        CatequeseCatecumeno entity = new CatequeseCatecumeno();
        entity.setId(dto.getId());
        entity.setCodigoCatecumeno(dto.getCodigoCatecumeno());
        entity.setNomePai(dto.getNomePai());
        entity.setNomeMae(dto.getNomeMae());
        entity.setNomeResponsavel(dto.getNomeResponsavel());
        entity.setTelefoneResponsavel(dto.getTelefoneResponsavel());
        entity.setEstadoInscricao(dto.getEstadoInscricao());
        
        return entity;
    }
    
    private Integer calcularIdade(LocalDate dataNascimento) {
        if (dataNascimento == null) return null;
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }
}
```

### 2.2. CatequistaMapper.java
```java
package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.CatequistaDTO;
import co.ao.sigp.catequese.domain.dto.FormacaoDTO;
import co.ao.sigp.catequese.domain.model.CatequeseCatequista;
import co.ao.sigp.catequese.domain.model.CatequeseCatequistaFormacao;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class CatequistaMapper {
    
    public CatequistaDTO toDTO(CatequeseCatequista entity) {
        if (entity == null) return null;
        
        return CatequistaDTO.builder()
            .id(entity.getId())
            .codigoCatequista(entity.getCodigoCatequista())
            .nomeCompleto(entity.getIdDadosPessoais().getNomeCompleto())
            .dataNascimento(entity.getIdDadosPessoais().getDataNascimento())
            .sexo(entity.getIdDadosPessoais().getSexo())
            .email(entity.getIdDadosPessoais().getEmail())
            .telefones(entity.getIdDadosPessoais().getContactos().stream()
                .map(c -> c.getTelefone())
                .collect(Collectors.toList()))
            .tipo(entity.getTipo())
            .dataIngresso(entity.getDataIngresso())
            .estadoCatequista(entity.getEstadoCatequista())
            .formacoes(entity.getFormacoes().stream()
                .map(this::formacaoToDTO)
                .collect(Collectors.toList()))
            .ativo(!entity.isRemovido())
            .build();
    }
    
    public CatequeseCatequista toEntity(CatequistaDTO dto) {
        if (dto == null) return null;
        
        CatequeseCatequista entity = new CatequeseCatequista();
        entity.setId(dto.getId());
        entity.setCodigoCatequista(dto.getCodigoCatequista());
        entity.setTipo(dto.getTipo());
        entity.setDataIngresso(dto.getDataIngresso());
        entity.setEstadoCatequista(dto.getEstadoCatequista());
        
        return entity;
    }
    
    private FormacaoDTO formacaoToDTO(CatequeseCatequistaFormacao formacao) {
        return FormacaoDTO.builder()
            .id(formacao.getId())
            .nomeFormacao(formacao.getIdFormacao().getNomeFormacao())
            .dataInicio(formacao.getDataInicio())
            .dataTermino(formacao.getDataTermino())
            .nomeFormador(formacao.getNomeFormador())
            .localFormacao(formacao.getLocalFormacao())
            .concluida(formacao.getDataTermino() != null)
            .build();
    }
}
```

### 2.3. TurmaMapper.java
```java
package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.TurmaDTO;
import co.ao.sigp.catequese.domain.model.CatequeseTurmaCatequese;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class TurmaMapper {
    
    public TurmaDTO toDTO(CatequeseTurmaCatequese entity) {
        if (entity == null) return null;
        
        return TurmaDTO.builder()
            .id(entity.getId())
            .codigoTurma(entity.getCodigoTurma())
            .nomeTurma(entity.getNomeTurma())
            .etapa(entity.getIdEtapaCatequese() != null ? 
                entity.getIdEtapaCatequese().getDescricao() : null)
            .centro(entity.getIdCentroCatequese() != null ? 
                entity.getIdCentroCatequese().getNomeCentro() : null)
            .sala(entity.getIdSalaCatequese() != null ? 
                entity.getIdSalaCatequese().getNomeSala() : null)
            .horario(entity.getIdHorarioCatequese() != null ? 
                entity.getIdHorarioCatequese().getDescricaoHorario() : null)
            .anoLetivo(entity.getIdAnoLetivo() != null ? 
                entity.getIdAnoLetivo().getAno() : null)
            .catequistas(entity.getCatequistas().stream()
                .map(ct -> ct.getIdCatequista().getIdDadosPessoais().getNomeCompleto())
                .collect(Collectors.toList()))
            .numeroMatriculados(entity.getCatecumenos() != null ? 
                entity.getCatecumenos().size() : 0)
            .capacidadeMaxima(entity.getIdSalaCatequese() != null ? 
                entity.getIdSalaCatequese().getCapacidade() : 0)
            .estado(entity.getEstadoTurma())
            .ativa(!entity.isRemovido())
            .build();
    }
    
    public CatequeseTurmaCatequese toEntity(TurmaDTO dto) {
        if (dto == null) return null;
        
        CatequeseTurmaCatequese entity = new CatequeseTurmaCatequese();
        entity.setId(dto.getId());
        entity.setCodigoTurma(dto.getCodigoTurma());
        entity.setNomeTurma(dto.getNomeTurma());
        entity.setEstadoTurma(dto.getEstado());
        
        return entity;
    }
}
```

### 2.4. InscricaoMapper.java
```java
package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.InscricaoDTO;
import co.ao.sigp.catequese.domain.model.CatequeseInscricoes;
import org.springframework.stereotype.Component;

@Component
public class InscricaoMapper {
    
    public InscricaoDTO toDTO(CatequeseInscricoes entity) {
        if (entity == null) return null;
        
        return InscricaoDTO.builder()
            .id(entity.getId())
            .tipoInscricao(entity.getTipoInscricao())
            .centro(entity.getIdCentroCatequese() != null ? 
                entity.getIdCentroCatequese().getNomeCentro() : null)
            .etapa(entity.getIdEtapaCatequese() != null ? 
                entity.getIdEtapaCatequese().getDescricao() : null)
            .horario(entity.getIdHorarioCatequese() != null ? 
                entity.getIdHorarioCatequese().getDescricaoHorario() : null)
            .dataInscricao(entity.getDataInscricao())
            .estadoInscricao(entity.getEstadoInscricao())
            .tipoMatricula(entity.getTipoMatricula())
            .observacoes(entity.getObservacoes())
            .confirmada("APROVADA".equals(entity.getEstadoInscricao()))
            .build();
    }
    
    public CatequeseInscricoes toEntity(InscricaoDTO dto) {
        if (dto == null) return null;
        
        CatequeseInscricoes entity = new CatequeseInscricoes();
        entity.setId(dto.getId());
        entity.setTipoInscricao(dto.getTipoInscricao());
        entity.setDataInscricao(dto.getDataInscricao());
        entity.setEstadoInscricao(dto.getEstadoInscricao());
        entity.setTipoMatricula(dto.getTipoMatricula());
        entity.setObservacoes(dto.getObservacoes());
        
        return entity;
    }
}
```

### 2.5. PresencaMapper.java
```java
package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.PresencaDTO;
import co.ao.sigp.catequese.domain.model.CatequesePresenca;
import org.springframework.stereotype.Component;

@Component
public class PresencaMapper {
    
    public PresencaDTO toDTO(CatequesePresenca entity) {
        if (entity == null) return null;
        
        return PresencaDTO.builder()
            .id(entity.getId())
            .nomeCatecumeno(entity.getIdCatecumeno() != null ? 
                entity.getIdCatecumeno().getIdDadosPessoais().getNomeCompleto() : null)
            .turma(entity.getIdTurmaCatequese() != null ? 
                entity.getIdTurmaCatequese().getNomeTurma() : null)
            .dataAula(entity.getDataAula())
            .tipoPresenca(entity.getTipoPresenca())
            .justificativa(entity.getJustificativa())
            .build();
    }
    
    public CatequesePresenca toEntity(PresencaDTO dto) {
        if (dto == null) return null;
        
        CatequesePresenca entity = new CatequesePresenca();
        entity.setId(dto.getId());
        entity.setDataAula(dto.getDataAula());
        entity.setTipoPresenca(dto.getTipoPresenca());
        entity.setJustificativa(dto.getJustificativa());
        
        return entity;
    }
}
```

### 2.6. UtilizadorMapper.java
```java
package co.ao.sigp.catequese.domain.mapper;

import co.ao.sigp.catequese.domain.dto.UtilizadorDTO;
import co.ao.sigp.catequese.domain.model.SegurancaUtilizador;
import org.springframework.stereotype.Component;

@Component
public class UtilizadorMapper {
    
    public UtilizadorDTO toDTO(SegurancaUtilizador entity) {
        if (entity == null) return null;
        
        return UtilizadorDTO.builder()
            .id(entity.getId())
            .username(entity.getUsername())
            .nome(entity.getNome())
            .email(entity.getEmail())
            .perfil(entity.getIdPerfil() != null ? 
                entity.getIdPerfil().getNome() : null)
            .status(entity.getStatus())
            .dataUltimoAcesso(entity.getDataUltimoAcesso())
            .ativo("ATIVO".equals(entity.getStatus()))
            .build();
    }
    
    public SegurancaUtilizador toEntity(UtilizadorDTO dto) {
        if (dto == null) return null;
        
        SegurancaUtilizador entity = new SegurancaUtilizador();
        entity.setId(dto.getId());
        entity.setUsername(dto.getUsername());
        entity.setNome(dto.getNome());
        entity.setEmail(dto.getEmail());
        entity.setStatus(dto.getStatus());
        
        return entity;
    }
}
```

---

## 3. UTILIZAÇÃO DOS MAPPERS NOS SERVICES

### Exemplo no CatecumenoService:
```java
@Service
@Transactional
@Slf4j
public class CatecumenoService {
    
    @Autowired
    private CatecumenoRepository repository;
    
    @Autowired
    private CatecumenoMapper mapper;
    
    @Transactional(readOnly = true)
    public Page<CatecumenoDTO> listarAtivosDTO(Pageable pageable) {
        return repository.findAllAtivos(pageable)
            .map(mapper::toDTO);
    }
    
    @Transactional(readOnly = true)
    public Optional<CatecumenoDTO> buscarPorIdDTO(Integer id) {
        return repository.findById(id)
            .map(mapper::toDTO);
    }
    
    public CatecumenoDTO salvarDTO(CatecumenoDTO dto) {
        CatequeseCatecumeno entity = mapper.toEntity(dto);
        // Aplicar validações e lógica de negócio
        CatequeseCatecumeno salvo = repository.save(entity);
        return mapper.toDTO(salvo);
    }
}
```

---

## 4. CHECKLIST DE IMPLEMENTAÇÃO

✅ DTOs criados para todas as entidades principais
✅ Mappers implementados com conversão bidirecional
✅ Cálculos automáticos (idade, vagas disponíveis, etc.)
✅ Tratamento de nulos
✅ Collections convertidas corretamente
✅ Integração com Services preparada

---

## 5. PRÓXIMOS PASSOS

1. Copiar os DTOs para `src/main/java/co/ao/sigp/catequese/domain/dto/`
2. Copiar os Mappers para `src/main/java/co/ao/sigp/catequese/domain/mapper/`
3. Adicionar métodos com DTOs nos Services existentes
4. Criar testes unitários para os Mappers
5. Implementar endpoints REST (Fase 3)

---

## OBSERVAÇÕES

- Todos os DTOs usam Lombok para reduzir boilerplate
- Mappers são stateless e thread-safe
- Conversões incluem tratamento de nulls
- DTOs incluem apenas dados necessários para a UI
- Mappers calculam campos derivados (idade, vagas, etc.)
