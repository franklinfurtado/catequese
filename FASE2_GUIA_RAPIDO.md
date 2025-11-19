# Fase 2 - Guia Rápido

Guia rápido para validar e executar a verificação Fase 2.

1. Assegure que o `JAVA_HOME` aponta para um JDK compatível (recomendado: JDK 17).
2. Executar: `mvn -DskipTests=true compile` para validar compilação.
3. Se houver erros relacionados com Lombok em JDK > 17, ajuste o `JAVA_HOME` para JDK 17, ou atualize a versão do Lombok no `pom.xml`.
4. Rodar o script de verificação: `documentos_desenvolvimento\fase2\bat\verificar-fase2.bat`.

Observações:
- Este projeto usa Lombok; quando o compilador falhar com erros internos do Javac (ex.: `NoSuchFieldException`), isso normalmente indica incompatibilidade entre a versão do JDK e a versão do Lombok.
# FASE 2: GUIA RÁPIDO

## Visão Geral
Backend Core completo com Repositories, Services, Validators, DTOs e Mappers.

---

## ESTRUTURA IMPLEMENTADA

```
src/main/java/co/ao/sigp/catequese/
├── domain/
│   ├── repository/          ✅ 16 Repositories
│   ├── service/            ✅ 10 Services
│   ├── validator/          ✅ 5 Validators
│   ├── dto/                ✅ 6 DTOs
│   ├── mapper/             ✅ 6 Mappers
│   └── exception/          ✅ 4 Exceptions
```

---

## REPOSITORIES

### Localizados em:
`src/main/java/co/ao/sigp/catequese/domain/repository/`

### Principais:
- **CatecumenoRepository** - Gestão de catecumenos
- **CatequistaRepository** - Gestão de catequistas
- **TurmaRepository** - Gestão de turmas
- **PresencaRepository** - Controle de presenças
- **InscricaoRepository** - Gestão de inscrições

### Funcionalidades:
- Queries customizadas com `@Query`
- Paginação com `Pageable`
- Filtros avançados
- Validação de duplicatas
- Soft delete

### Exemplo de Uso:
```java
// Buscar todos ativos
Page<CatequeseCatecumeno> catecumenos = 
    catecumenoRepository.findAllAtivos(PageRequest.of(0, 10));

// Buscar por código
Optional<CatequeseCatecumeno> catecumeno = 
    catecumenoRepository.findByCodigo("CAT202400001");

// Buscar por nome
List<CatequeseCatecumeno> lista = 
    catecumenoRepository.findByNomeContaining("João");
```

---

## SERVICES

### Localizados em:
`src/main/java/co/ao/sigp/catequese/domain/service/`

### Principais:
- **CatecumenoService** - Lógica de negócio de catecumenos
- **CatequistaService** - Lógica de negócio de catequistas
- **TurmaService** - Lógica de gestão de turmas
- **PresencaService** - Lógica de controle de presenças
- **InscricaoService** - Lógica de inscrições

### Funcionalidades:
- CRUD completo
- Validações de negócio
- Transações (`@Transactional`)
- Logs estruturados
- Tratamento de exceções
- Geração de códigos únicos

### Exemplo de Uso:
```java
@Autowired
private CatecumenoService catecumenoService;

// Salvar
CatequeseCatecumeno catecumeno = new CatequeseCatecumeno();
catecumeno.prepararNovoRegisto();
catecumeno = catecumenoService.salvar(catecumeno);

// Listar
Page<CatequeseCatecumeno> lista = 
    catecumenoService.listarAtivos(PageRequest.of(0, 10));

// Buscar por ID
Optional<CatequeseCatecumeno> catecumeno = 
    catecumenoService.buscarPorId(1);

// Remover (soft delete)
catecumenoService.remover(1);

// Recuperar
catecumenoService.recuperar(1);
```

---

## VALIDATORS

### Localizados em:
`src/main/java/co/ao/sigp/catequese/domain/validator/`

### Implementados:

#### 1. DuplicataValidator
Detecta catecumenos/catequistas duplicados por nome e data de nascimento.
```java
@Autowired
private DuplicataValidator duplicataValidator;

duplicataValidator.validarCatecumeno(catecumeno);
```

#### 2. SacramentoValidator
Valida sacramentos obrigatórios (Batismo antes de Eucaristia/Crisma).
```java
@Autowired
private SacramentoValidator sacramentoValidator;

sacramentoValidator.validar(catecumeno, sacramentoSolicitado);
```

#### 3. HorarioValidator
Valida conflitos de horário para catequistas e salas.
```java
@Autowired
private HorarioValidator horarioValidator;

horarioValidator.validarCatequista(catequista, horario, diaSemana);
horarioValidator.validarSala(sala, horario, diaSemana);
```

#### 4. CapacidadeValidator
Valida capacidade máxima de sala.
```java
@Autowired
private CapacidadeValidator capacidadeValidator;

capacidadeValidator.validar(turma);
```

#### 5. IdadeValidator
Valida idade mínima/máxima por etapa.
```java
@Autowired
private IdadeValidator idadeValidator;

idadeValidator.validar(catecumeno, etapa);
```

---

## DTOs E MAPPERS

### Localizados em:
- DTOs: `src/main/java/co/ao/sigp/catequese/domain/dto/`
- Mappers: `src/main/java/co/ao/sigp/catequese/domain/mapper/`

### Principais:

#### CatecumenoDTO + CatecumenoMapper
```java
@Autowired
private CatecumenoMapper mapper;

// Entity -> DTO
CatecumenoDTO dto = mapper.toDTO(catecumeno);

// DTO -> Entity
CatequeseCatecumeno entity = mapper.toEntity(dto);

// Lista Entity -> Lista DTO
List<CatecumenoDTO> dtos = mapper.toDTO(catecumenos);
```

#### TurmaDTO + TurmaMapper
```java
@Autowired
private TurmaMapper mapper;

TurmaDTO dto = mapper.toDTO(turma);
CatequeseTurmaCatequese entity = mapper.toEntity(dto);
```

---

## EXCEPTIONS

### Localizadas em:
`src/main/java/co/ao/sigp/catequese/domain/exception/`

### Hierarquia:
```
BusinessException (base)
├── EntityNotFoundException
├── DuplicateEntityException
└── ValidationException
```

### Uso:
```java
// Lançar exceção
if (catecumeno == null) {
    throw new EntityNotFoundException("Catecumeno não encontrado");
}

if (duplicataEncontrada) {
    throw new DuplicateEntityException("Catecumeno duplicado");
}

if (idadeMenorQue6) {
    throw new ValidationException("Idade mínima: 6 anos");
}
```

---

## COMANDOS ÚTEIS

### Compilar
```bash
mvn clean compile
```

### Executar
```bash
run-direct.bat
```

### Verificar Fase 2
```bash
documentos_desenvolvimento\fase2\bat\verificar-fase2.bat
```

### Build completo
```bash
mvn clean install
```

---

## REGRAS DE NEGÓCIO IMPLEMENTADAS

### Catecumenos
- ✅ Idade mínima: 6 anos
- ✅ Código único gerado automaticamente
- ✅ Validação de duplicatas
- ✅ Pelo menos 1 contacto obrigatório
- ✅ Soft delete com recuperação

### Catequistas
- ✅ Tipo: Auxiliar ou Residente
- ✅ Auxiliares só podem Pré-Catecumenato
- ✅ Validação de conflitos de horário
- ✅ Formação registrada em tabela separada

### Turmas
- ✅ Validação de capacidade da sala
- ✅ Máximo 30 catecumenos por turma
- ✅ Horário sem conflitos
- ✅ Pelo menos 1 catequista residente

### Inscrições
- ✅ Catequistas: Centro + Horário
- ✅ Catecumenos: Centro + Etapa + Horário
- ✅ Nova inscrição vs Confirmação de matrícula

### Sacramentos
- ✅ Batismo obrigatório antes de Eucaristia
- ✅ Batismo e Eucaristia antes de Crisma
- ✅ Validação de ordem cronológica

---

## PRÓXIMOS PASSOS (FASE 3)

1. **Controllers JavaFX**
2. **Telas FXML**
3. **Binding de dados**
4. **Validação de formulários**
5. **Navegação entre telas**

---

**FASE 2 CONCLUÍDA ✅**
