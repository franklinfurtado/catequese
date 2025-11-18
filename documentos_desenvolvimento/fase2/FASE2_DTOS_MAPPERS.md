# FASE 2: DTOs E MAPPERS - RELATÓRIO DE IMPLEMENTAÇÃO

**Data**: 2025-11-18  
**Projeto**: SIGP-Catequese  
**Versão**: 1.0.0

---

## 1. INTRODUÇÃO

Este documento descreve a implementação dos DTOs (Data Transfer Objects) e Mappers criados na Fase 2 do projeto SIGP-Catequese.

---

## 2. DTOs IMPLEMENTADOS

### 2.1 CatecumenoDTO
**Localização**: `domain/dto/CatecumenoDTO.java`

**Campos**:
- `id`: Integer - Identificador único
- `codigoCatecumeno`: String - Código único do catecumeno
- `nomeCompleto`: String - Nome completo
- `dataNascimento`: LocalDate - Data de nascimento
- `sexo`: String - Sexo (M/F)
- `nacionalidade`: String - Nacionalidade
- `naturalidade`: String - Naturalidade
- `nomePai`: String - Nome do pai
- `nomeMae`: String - Nome da mãe
- `nomeEncarregado`: String - Nome do encarregado
- `telefones`: List<String> - Lista de telefones
- `emails`: List<String> - Lista de emails
- `endereco`: String - Endereço completo
- `turmaAtual`: String - Turma atual
- `centroAtual`: String - Centro atual
- `etapaAtual`: String - Etapa atual
- `ativo`: Boolean - Se está ativo
- `dataCadastro`: LocalDate - Data de cadastro
- `observacoes`: String - Observações

### 2.2 CatequistaDTO
**Localização**: `domain/dto/CatequistaDTO.java`

**Campos**:
- `id`: Integer - Identificador único
- `codigoCatequista`: String - Código único do catequista
- `nomeCompleto`: String - Nome completo
- `dataNascimento`: LocalDate - Data de nascimento
- `sexo`: String - Sexo (M/F)
- `nacionalidade`: String - Nacionalidade
- `nivelAcademico`: String - Nível académico
- `profissao`: String - Profissão
- `tipoResidencia`: String - AUXILIAR ou RESIDENTE
- `telefones`: List<String> - Lista de telefones
- `emails`: List<String> - Lista de emails
- `endereco`: String - Endereço completo
- `centroAtual`: String - Centro atual
- `ativo`: Boolean - Se está ativo
- `dataAdmissao`: LocalDate - Data de admissão
- `formacoesRealizadas`: List<String> - Formações realizadas
- `observacoes`: String - Observações

### 2.3 TurmaDTO
**Localização**: `domain/dto/TurmaDTO.java`

**Campos**:
- `id`: Integer - Identificador único
- `codigoTurma`: String - Código da turma
- `designacao`: String - Designação da turma
- `anoLetivo`: String - Ano letivo
- `etapa`: String - Etapa de catequese
- `centro`: String - Centro de catequese
- `horario`: String - Horário
- `sala`: String - Sala
- `horaInicio`: LocalTime - Hora de início
- `horaFim`: LocalTime - Hora de fim
- `diaSemana`: String - Dia da semana
- `capacidadeMaxima`: Integer - Capacidade máxima
- `totalCatecumenos`: Integer - Total de catecumenos
- `vagasDisponiveis`: Integer - Vagas disponíveis
- `catequistaResponsavel`: String - Catequista responsável
- `ativa`: Boolean - Se está ativa
- `observacoes`: String - Observações

### 2.4 InscricaoDTO
**Localização**: `domain/dto/InscricaoDTO.java`

**Campos**:
- `id`: Integer - Identificador único
- `numeroInscricao`: String - Número da inscrição
- `tipoPessoa`: String - CATECUMENO ou CATEQUISTA
- `nomeCompleto`: String - Nome completo
- `anoLetivo`: String - Ano letivo
- `centro`: String - Centro de catequese
- `etapa`: String - Etapa (para catecumenos)
- `horario`: String - Horário
- `tipoInscricao`: String - NOVA ou RENOVACAO (catecumenos)
- `tipoResidencia`: String - AUXILIAR ou RESIDENTE (catequistas)
- `dataInscricao`: LocalDate - Data da inscrição
- `status`: String - PENDENTE, CONFIRMADA, CANCELADA
- `observacoes`: String - Observações

### 2.5 PresencaDTO
**Localização**: `domain/dto/PresencaDTO.java`

**Campos**:
- `id`: Integer - Identificador único
- `catecumeno`: String - Nome do catecumeno
- `turma`: String - Turma
- `dataAula`: LocalDate - Data da aula
- `status`: String - PRESENTE, FALTA, FALTA_JUSTIFICADA
- `justificativa`: String - Justificativa da falta
- `registradoPor`: String - Quem registrou
- `observacoes`: String - Observações

### 2.6 AnoLetivoDTO
**Localização**: `domain/dto/AnoLetivoDTO.java`

**Campos**:
- `id`: Integer - Identificador único
- `designacao`: String - Designação do ano letivo
- `dataInicio`: LocalDate - Data de início
- `dataFim`: LocalDate - Data de fim
- `ativo`: Boolean - Se está ativo
- `observacoes`: String - Observações

### 2.7 CentroCatequeseDTO
**Localização**: `domain/dto/CentroCatequeseDTO.java`

**Campos**:
- `id`: Integer - Identificador único
- `designacao`: String - Designação do centro
- `paroquia`: String - Paróquia
- `endereco`: String - Endereço
- `telefone`: String - Telefone
- `email`: String - Email
- `responsavel`: String - Responsável
- `capacidadeTotal`: Integer - Capacidade total
- `ativo`: Boolean - Se está ativo
- `observacoes`: String - Observações

### 2.8 UtilizadorDTO
**Localização**: `domain/dto/UtilizadorDTO.java`

**Campos**:
- `id`: Integer - Identificador único
- `username`: String - Nome de usuário
- `nome`: String - Nome completo
- `email`: String - Email
- `perfil`: String - Perfil de acesso
- `status`: String - ATIVO, BLOQUEADO, INATIVO
- `ativo`: Boolean - Se está ativo
- `observacoes`: String - Observações

---

## 3. MAPPERS IMPLEMENTADOS

### 3.1 CatecumenoMapper
**Localização**: `domain/mapper/CatecumenoMapper.java`

**Métodos**:
- `toDTO(CatequeseCatecumeno entity)`: Converte entidade para DTO
- `toDTOList(List<CatequeseCatecumeno> entities)`: Converte lista de entidades
- `toEntity(CatecumenoDTO dto)`: Converte DTO para entidade

**Características**:
- Mapeia dados pessoais do catecumeno
- Converte lista de contactos em listas de telefones e emails
- Trata valores nulos com segurança
- Monta endereço completo

### 3.2 CatequistaMapper
**Localização**: `domain/mapper/CatequistaMapper.java`

**Métodos**:
- `toDTO(CatequeseCatequista entity)`: Converte entidade para DTO
- `toDTOList(List<CatequeseCatequista> entities)`: Converte lista de entidades
- `toEntity(CatequistaDTO dto)`: Converte DTO para entidade

**Características**:
- Mapeia dados pessoais e profissionais
- Trata tipo de residência (AUXILIAR/RESIDENTE)
- Converte contactos e endereços
- Mapeia data de admissão

### 3.3 TurmaMapper
**Localização**: `domain/mapper/TurmaMapper.java`

**Métodos**:
- `toDTO(CatequeseTurmaCatequese entity)`: Converte entidade para DTO
- `toDTOList(List<CatequeseTurmaCatequese> entities)`: Converte lista de entidades
- `toEntity(TurmaDTO dto)`: Converte DTO para entidade

**Características**:
- Mapeia relacionamentos (ano letivo, etapa, centro, horário, sala)
- Calcula total de catecumenos
- Obtém informações de horário (hora início/fim, dia semana)
- Obtém capacidade da sala

### 3.4 InscricaoMapper
**Localização**: `domain/mapper/InscricaoMapper.java`

**Métodos**:
- `toDTO(CatequeseInscricoes entity)`: Converte entidade para DTO
- `toDTOList(List<CatequeseInscricoes> entities)`: Converte lista de entidades
- `toEntity(InscricaoDTO dto)`: Converte DTO para entidade

**Características**:
- Distingue inscrições de catecumenos e catequistas
- Mapeia tipo de inscrição (NOVA/RENOVACAO)
- Mapeia tipo de residência para catequistas
- Trata status da inscrição

### 3.5 PresencaMapper
**Localização**: `domain/mapper/PresencaMapper.java`

**Métodos**:
- `toDTO(CatequesePresenca entity)`: Converte entidade para DTO
- `toDTOList(List<CatequesePresenca> entities)`: Converte lista de entidades
- `toEntity(PresencaDTO dto)`: Converte DTO para entidade

**Características**:
- Obtém nome do catecumeno
- Obtém designação da turma
- Mapeia status da presença
- Trata justificativas

### 3.6 AnoLetivoMapper
**Localização**: `domain/mapper/AnoLetivoMapper.java`

**Métodos**:
- `toDTO(CatequeseAnoLetivo entity)`: Converte entidade para DTO
- `toDTOList(List<CatequeseAnoLetivo> entities)`: Converte lista de entidades
- `toEntity(AnoLetivoDTO dto)`: Converte DTO para entidade

**Características**:
- Mapper simples sem relacionamentos complexos
- Mapeia datas de início e fim
- Trata status ativo

### 3.7 CentroCatequeseMapper
**Localização**: `domain/mapper/CentroCatequeseMapper.java`

**Métodos**:
- `toDTO(CatequeseCentroCatequese entity)`: Converte entidade para DTO
- `toDTOList(List<CatequeseCentroCatequese> entities)`: Converte lista de entidades
- `toEntity(CentroCatequeseDTO dto)`: Converte DTO para entidade

**Características**:
- Mapeia informações da paróquia
- Trata dados de contacto (telefone, email)
- Mapeia responsável pelo centro

### 3.8 UtilizadorMapper
**Localização**: `domain/mapper/UtilizadorMapper.java`

**Métodos**:
- `toDTO(SegurancaUtilizador entity)`: Converte entidade para DTO
- `toDTOList(List<SegurancaUtilizador> entities)`: Converte lista de entidades
- `toEntity(UtilizadorDTO dto)`: Converte DTO para entidade

**Características**:
- Mapeia perfil de acesso
- Converte status em boolean ativo
- Trata informações de segurança

---

## 4. PADRÕES UTILIZADOS

### 4.1 Anotações Lombok
Todos os DTOs utilizam:
- `@Data`: Gera getters, setters, equals, hashCode e toString
- `@Builder`: Permite construção fluente de objetos
- `@NoArgsConstructor`: Construtor sem argumentos
- `@AllArgsConstructor`: Construtor com todos os argumentos

### 4.2 Componente Spring
Todos os Mappers são anotados com `@Component` para injeção de dependência.

### 4.3 Tratamento de Nulos
Todos os mappers verificam se o objeto é nulo antes de converter.

### 4.4 Conversão de Listas
Todos os mappers possuem método `toDTOList()` para converter listas.

---

## 5. BENEFÍCIOS DA IMPLEMENTAÇÃO

### 5.1 Separação de Responsabilidades
- DTOs isolam a camada de apresentação da camada de domínio
- Mappers centralizam a lógica de conversão

### 5.2 Segurança
- DTOs não expõem dados sensíveis (como senhas)
- Controle preciso sobre quais dados são transferidos

### 5.3 Performance
- DTOs reduzem tráfego de rede
- Evitam lazy loading exceptions

### 5.4 Manutenibilidade
- Código centralizado facilita mudanças
- Testes unitários mais simples

---

## 6. PRÓXIMOS PASSOS

1. **Testes Unitários**: Criar testes para todos os mappers
2. **Validações**: Adicionar validações nos DTOs (@Valid, @NotNull, etc.)
3. **Documentação API**: Adicionar Swagger/OpenAPI
4. **DTOs Adicionais**: Criar DTOs para relatórios e estatísticas

---

## 7. ESTRUTURA DE DIRETÓRIOS

```
src/main/java/co/ao/sigp/catequese/domain/
├── dto/
│   ├── CatecumenoDTO.java
│   ├── CatequistaDTO.java
│   ├── TurmaDTO.java
│   ├── InscricaoDTO.java
│   ├── PresencaDTO.java
│   ├── AnoLetivoDTO.java
│   ├── CentroCatequeseDTO.java
│   └── UtilizadorDTO.java
└── mapper/
    ├── CatecumenoMapper.java
    ├── CatequistaMapper.java
    ├── TurmaMapper.java
    ├── InscricaoMapper.java
    ├── PresencaMapper.java
    ├── AnoLetivoMapper.java
    ├── CentroCatequeseMapper.java
    └── UtilizadorMapper.java
```

---

## 8. CONCLUSÃO

Todos os DTOs e Mappers da Fase 2 foram implementados com sucesso. A estrutura está preparada para suportar as operações CRUD e facilitar a comunicação entre as camadas da aplicação.

**Status**: ✅ CONCLUÍDO

---

**Documento gerado em**: 2025-11-18  
**Autor**: Sistema SIGP-Catequese
