# FASE 2: GUIA RÁPIDO DE IMPLEMENTAÇÃO

## ARQUIVOS JÁ CRIADOS (TEMPLATES)

### Repositories ✅
- `CatecumenoRepository.java` - Template completo com todas queries necessárias
- `CatequistaRepository.java` - Template completo
- `TurmaRepository.java` - Template completo  
- `PresencaRepository.java` - Template completo

### Services ✅
- `CatecumenoService.java` - Exemplo completo com todas validações

### Exceptions ✅
- `BusinessException.java` - Exceção base
- `EntityNotFoundException.java` - Entidade não encontrada
- `DuplicateEntityException.java` - Duplicatas
- `ValidationException.java` - Validações

---

## COMO USAR OS TEMPLATES

### 1. Criar Novo Repository

Copie `CatecumenoRepository.java` e adapte:

```java
// ANTES (template)
public interface CatecumenoRepository extends JpaRepository<CatequeseCatecumeno, Integer> {
    @Query("SELECT c FROM CatequeseCatecumeno c WHERE c.removido = 0")
    Page<CatequeseCatecumeno> findAllAtivos(Pageable pageable);
}

// DEPOIS (seu repository)
public interface InscricaoRepository extends JpaRepository<CatequeseInscricoes, Integer> {
    @Query("SELECT i FROM CatequeseInscricoes i WHERE i.removido = 0")
    Page<CatequeseInscricoes> findAllAtivos(Pageable pageable);
}
```

**Substituir:**
- Nome da classe
- Entidade nos generics
- Entidade nas queries

### 2. Criar Novo Service

Copie `CatecumenoService.java` e adapte:

```java
// ANTES
@Service
@Transactional
@Slf4j
public class CatecumenoService {
    @Autowired
    private CatecumenoRepository repository;
    
    public CatequeseCatecumeno salvar(CatequeseCatecumeno catecumeno) {
        // lógica
    }
}

// DEPOIS
@Service
@Transactional
@Slf4j
public class InscricaoService {
    @Autowired
    private InscricaoRepository repository;
    
    public CatequeseInscricoes salvar(CatequeseInscricoes inscricao) {
        // adaptar lógica
    }
}
```

---

## IMPLEMENTAÇÃO PASSO A PASSO

### PASSO 1: Repositories Restantes

Criar seguindo template de `CatecumenoRepository.java`:

```
✅ CatecumenoRepository.java (JÁ CRIADO)
✅ CatequistaRepository.java (JÁ CRIADO)
✅ TurmaRepository.java (JÁ CRIADO)
✅ PresencaRepository.java (JÁ CRIADO)

⏳ InscricaoRepository.java
⏳ AnoLetivoRepository.java
⏳ CentroCatequeseRepository.java
⏳ EtapaCatequeseRepository.java
⏳ HorarioCatequeseRepository.java
⏳ SalaCatequeseRepository.java
⏳ SacramentoRepository.java
⏳ FormacaoRepository.java
⏳ CatequistaFormacaoRepository.java
```

**Queries obrigatórias em todos:**
- `findAllAtivos(Pageable)` - paginado
- `findAllAtivos()` - lista completa
- `findByCodigo(String)` - busca por código
- `findByNomeContaining(String)` - busca por nome
- `countAtivos()` - contagem
- `existsByCodigo(String)` - verificação

### PASSO 2: Services Principais

Criar seguindo template de `CatecumenoService.java`:

```
✅ CatecumenoService.java (JÁ CRIADO - USE COMO MODELO)

⏳ CatequistaService.java
⏳ TurmaService.java
⏳ PresencaService.java
⏳ InscricaoService.java
⏳ AnoLetivoService.java
⏳ CentroCatequeseService.java
```

**Métodos obrigatórios em todos:**
```java
public Entity salvar(Entity entity)
public Optional<Entity> buscarPorId(Integer id)
public Entity buscarPorIdOuFalhar(Integer id)
public Page<Entity> listarAtivos(Pageable pageable)
public List<Entity> listarTodosAtivos()
public void remover(Integer id)
public void recuperar(Integer id)
public Long contarAtivos()
private void validarRegrasNegocio(Entity entity)
private String gerarCodigoUnico()
```

### PASSO 3: Validadores

Criar em `domain/validator/`:

#### DuplicataValidator.java
```java
@Component
@Slf4j
public class DuplicataValidator {
    
    @Autowired
    private CatecumenoRepository catecumenoRepository;
    
    @Autowired
    private CatequistaRepository catequistaRepository;
    
    public void validarCatecumeno(CatequeseCatecumeno catecumeno) {
        List<CatequeseCatecumeno> duplicatas = catecumenoRepository
            .findPossiveisDuplicatas(
                catecumeno.getIdDadosPessoais().getNomeCompleto(),
                catecumeno.getIdDadosPessoais().getDataNascimento()
            );
        
        if (!duplicatas.isEmpty()) {
            throw new DuplicateEntityException(
                "Já existe catecumeno com mesmo nome e data de nascimento"
            );
        }
    }
    
    public void validarCatequista(CatequeseCatequista catequista) {
        // Similar ao catecumeno
    }
}
```

#### IdadeValidator.java
```java
@Component
public class IdadeValidator {
    
    private static final int IDADE_MINIMA_CATECUMENO = 6;
    private static final int IDADE_MINIMA_CATEQUISTA = 18;
    
    public void validarCatecumeno(LocalDate dataNascimento) {
        int idade = calcularIdade(dataNascimento);
        if (idade < IDADE_MINIMA_CATECUMENO) {
            throw new ValidationException(
                "Catecumeno deve ter no mínimo " + IDADE_MINIMA_CATECUMENO + " anos"
            );
        }
    }
    
    public void validarCatequista(LocalDate dataNascimento) {
        int idade = calcularIdade(dataNascimento);
        if (idade < IDADE_MINIMA_CATEQUISTA) {
            throw new ValidationException(
                "Catequista deve ter no mínimo " + IDADE_MINIMA_CATEQUISTA + " anos"
            );
        }
    }
    
    public void validarIdadeParaEtapa(LocalDate dataNascimento, String etapa) {
        int idade = calcularIdade(dataNascimento);
        
        Map<String, Integer[]> faixasEtarias = Map.of(
            "Pré Catecumenado", new Integer[]{6, 7},
            "1º Catecumenado", new Integer[]{8, 9},
            "2º Catecumenado", new Integer[]{10, 11},
            "3º Catecumenado", new Integer[]{12, 13},
            "1º Crisma", new Integer[]{14, 15},
            "2º Crisma", new Integer[]{16, 17}
        );
        
        Integer[] faixa = faixasEtarias.get(etapa);
        if (faixa != null && (idade < faixa[0] || idade > faixa[1])) {
            throw new ValidationException(
                String.format("Idade %d não compatível com etapa %s (esperado: %d-%d anos)",
                    idade, etapa, faixa[0], faixa[1])
            );
        }
    }
    
    private int calcularIdade(LocalDate dataNascimento) {
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }
}
```

#### HorarioValidator.java
```java
@Component
@Slf4j
public class HorarioValidator {
    
    @Autowired
    private TurmaRepository turmaRepository;
    
    public void validarConflito(Integer horarioId, Integer salaId) {
        Boolean existeConflito = turmaRepository.existsConflito(horarioId, salaId);
        
        if (existeConflito) {
            throw new ValidationException(
                "Já existe turma neste horário e sala"
            );
        }
    }
}
```

#### CapacidadeValidator.java
```java
@Component
@Slf4j
public class CapacidadeValidator {
    
    @Autowired
    private TurmaRepository turmaRepository;
    
    public void validarCapacidade(Integer turmaId, Integer capacidadeSala) {
        Long totalCatecumenos = turmaRepository.countCatecumenos(turmaId);
        
        if (totalCatecumenos >= capacidadeSala) {
            throw new ValidationException(
                String.format("Capacidade da sala excedida: %d/%d",
                    totalCatecumenos, capacidadeSala)
            );
        }
        
        // Alertar quando atingir 80%
        if (totalCatecumenos >= (capacidadeSala * 0.8)) {
            log.warn("ATENÇÃO: Turma {} atingiu 80% da capacidade ({}/{})",
                turmaId, totalCatecumenos, capacidadeSala);
        }
    }
}
```

### PASSO 4: DTOs e Mappers

#### CatecumenoDTO.java
```java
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
    private List<String> telefones;
    private String email;
    private String turmaAtual;
    private String centroAtual;
    private EstadoDeInscricao estadoInscricao;
    private List<String> sacramentos;
}
```

#### CatecumenoMapper.java
```java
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
            .estadoInscricao(entity.getEstadoDeInscricao())
            .build();
    }
    
    public List<CatecumenoDTO> toDTO(List<CatequeseCatecumeno> entities) {
        return entities.stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }
    
    private Integer calcularIdade(LocalDate dataNascimento) {
        if (dataNascimento == null) return null;
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }
}
```

---

## REGRAS DE NEGÓCIO POR ENTIDADE

### Catecumeno
- ✅ Idade mínima: 6 anos
- ✅ Código automático: CAT{ANO}{0000}
- ✅ Validar duplicatas (nome + data nascimento)
- ✅ Obrigatório ter 1+ contacto
- ✅ Soft delete (removido = 1)

### Catequista
- Idade mínima: 18 anos
- Código automático: CTQ{ANO}{0000}
- AUXILIAR → só Pré-Catecumenato
- RESIDENTE → todas etapas
- Validar formações obrigatórias

### Turma
- Código automático: T{ANO}{ETAPA}{00}
- Capacidade máxima = capacidade sala
- Verificar conflito horário/sala
- Mínimo 1 catequista RESIDENTE

### Inscrição
- Catecumeno: Centro + Etapa + Horário
- Catequista: Centro + Horário
- Validar idade compatível com etapa
- Renovação anual

### Presença
- Não permitir duplicatas (catecumeno/turma/data)
- Registrar justificativa faltas
- Calcular percentual

---

## TESTES

### Criar para cada Service

```java
@SpringBootTest
@Transactional
class CatecumenoServiceTest {
    
    @Autowired
    private CatecumenoService service;
    
    @Test
    void deveSalvarCatecumenoComSucesso() {
        CatequeseCatecumeno catecumeno = criarCatecumenoValido();
        CatequeseCatecumeno salvo = service.salvar(catecumeno);
        
        assertNotNull(salvo.getId());
        assertNotNull(salvo.getCodigoCatecumeno());
    }
    
    @Test
    void deveRejeitarIdadeMenorQue6Anos() {
        CatequeseCatecumeno catecumeno = criarCatecumenoValido();
        catecumeno.getIdDadosPessoais()
            .setDataNascimento(LocalDate.now().minusYears(5));
        
        assertThrows(ValidationException.class,
            () -> service.salvar(catecumeno));
    }
    
    @Test
    void deveDetectarDuplicatas() {
        CatequeseCatecumeno primeiro = criarCatecumenoValido();
        service.salvar(primeiro);
        
        CatequeseCatecumeno duplicata = criarCatecumenoValido();
        
        assertThrows(DuplicateEntityException.class,
            () -> service.salvar(duplicata));
    }
    
    private CatequeseCatecumeno criarCatecumenoValido() {
        GeralDadosPessoais dados = new GeralDadosPessoais();
        dados.setNomeCompleto("João Silva");
        dados.setDataNascimento(LocalDate.now().minusYears(10));
        dados.setSexo("M");
        
        CatequeseContactos contacto = new CatequeseContactos();
        contacto.setTelefone1("923456789");
        dados.setContactos(List.of(contacto));
        
        CatequeseCatecumeno catecumeno = new CatequeseCatecumeno();
        catecumeno.setIdDadosPessoais(dados);
        catecumeno.setEstadoDeInscricao(EstadoDeInscricao.NOVA_INSCRICAO);
        
        return catecumeno;
    }
}
```

---

## COMANDOS

### Compilar
```bash
mvn clean compile
```

### Testar
```bash
mvn test
```

### Executar
```bash
run-direct.bat
```

### Verificar cobertura
```bash
mvn clean test jacoco:report
```

---

## PRÓXIMOS PASSOS

1. Criar repositories restantes (usar templates)
2. Criar services restantes (usar CatecumenoService)
3. Implementar validadores
4. Criar DTOs e Mappers
5. Escrever testes
6. Validar cobertura >70%

---

**IMPORTANTE:** Use os arquivos já criados como templates. Não invente, copie e adapte!

**Última Atualização:** 2025-11-18
