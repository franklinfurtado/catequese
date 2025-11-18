# FASE 2: BACKEND CORE - CHECKLIST

Data de Início: 2025-11-18
Status: EM ANDAMENTO

## OBJETIVO
Implementar toda a camada de negócio (services, repositories, validações)

---

## 1. REPOSITÓRIOS JPA

### Status Atual
- ✅ CatecumenoRepository.java - COMPLETO
- ✅ CatequistaRepository.java - COMPLETO
- ✅ TurmaRepository.java - COMPLETO
- ✅ PresencaRepository.java - COMPLETO

### Pendentes
- ⏳ InscricaoRepository.java
- ⏳ AnoLetivoRepository.java
- ⏳ CentroCatequeseRepository.java
- ⏳ EtapaCatequeseRepository.java
- ⏳ HorarioCatequeseRepository.java
- ⏳ SalaCatequeseRepository.java
- ⏳ SacramentoRepository.java
- ⏳ UtilizadorRepository.java
- ⏳ PerfilRepository.java
- ⏳ PermissaoRepository.java
- ⏳ LogOperacaoRepository.java
- ⏳ SincronizacaoHistoricoRepository.java
- ⏳ FormacaoRepository.java
- ⏳ CatequistaFormacaoRepository.java

### Localização
```
src/main/java/co/ao/sigp/catequese/domain/repository/
```

### Padrões a Seguir
1. Extends JpaRepository<Entity, Integer>
2. Usar @Query para consultas customizadas
3. Incluir queries para:
   - findAllAtivos() - sem paginação
   - findAllAtivos(Pageable) - com paginação
   - findByCodigo() - busca por código único
   - findByNomeContaining() - busca por nome parcial
   - findPossiveisDuplicatas() - validação
   - countAtivos() - contagem
   - existsByCodigo() - verificação
4. Sempre filtrar removido = 0 nas queries

---

## 2. SERVIÇOS DE NEGÓCIO

### Status Atual
- ⏳ Nenhum serviço implementado ainda

### A Implementar
- ⏳ CatecumenoService.java
- ⏳ CatequistaService.java
- ⏳ TurmaService.java
- ⏳ PresencaService.java
- ⏳ InscricaoService.java
- ⏳ AnoLetivoService.java
- ⏳ CentroCatequeseService.java
- ⏳ SacramentoService.java
- ⏳ UtilizadorService.java
- ⏳ PerfilService.java
- ⏳ PermissaoService.java
- ⏳ FormacaoService.java

### Localização
```
src/main/java/co/ao/sigp/catequese/domain/service/
```

### Padrões a Seguir
1. Anotar com @Service e @Transactional
2. Usar @Slf4j para logs
3. Injetar repository via @Autowired
4. Métodos principais:
   ```java
   - salvar(Entity) - criar/atualizar
   - buscarPorId(Integer) - busca
   - listarAtivos(Pageable) - listagem paginada
   - remover(Integer) - soft delete
   - recuperar(Integer) - restaurar removido
   - validarRegrasNegocio(Entity) - validações
   - gerarCodigoUnico() - código automático
   ```
5. Sempre preparar entidade antes de salvar:
   - Novo: prepararNovoRegisto()
   - Edição: prepararEditarRegisto()
6. Implementar validações de negócio
7. Tratar exceções com mensagens claras

---

## 3. VALIDADORES CUSTOMIZADOS

### A Implementar
- ⏳ DuplicataValidator.java
- ⏳ SacramentoValidator.java
- ⏳ HorarioValidator.java
- ⏳ CapacidadeValidator.java
- ⏳ IdadeValidator.java
- ⏳ InscricaoValidator.java

### Localização
```
src/main/java/co/ao/sigp/catequese/domain/validator/
```

### DuplicataValidator - Exemplo
```java
@Component
@Slf4j
public class DuplicataValidator {
    
    @Autowired
    private CatecumenoRepository catecumenoRepository;
    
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
}
```

### IdadeValidator - Regras
- Catecumeno: idade mínima 6 anos
- Pré-Catecumenato: 6-7 anos
- 1º Catecumenado: 8-9 anos
- 2º Catecumenado: 10-11 anos
- 3º Catecumenado: 12-13 anos
- Crisma: mínimo 14 anos

### HorarioValidator - Regras
- Verificar conflitos de sala
- Verificar disponibilidade catequista
- Validar horário dentro do período permitido

### CapacidadeValidator - Regras
- Verificar capacidade máxima da sala
- Alertar quando atingir 80% da capacidade

---

## 4. DTOs E CONVERSORES

### A Implementar

#### DTOs
- ⏳ CatecumenoDTO.java
- ⏳ CatequistaDTO.java
- ⏳ TurmaDTO.java
- ⏳ PresencaDTO.java
- ⏳ InscricaoDTO.java

#### Conversores (Mappers)
- ⏳ CatecumenoMapper.java
- ⏳ CatequistaMapper.java
- ⏳ TurmaMapper.java
- ⏳ PresencaMapper.java

### Localização
```
src/main/java/co/ao/sigp/catequese/domain/dto/
src/main/java/co/ao/sigp/catequese/domain/mapper/
```

### Exemplo CatecumenoDTO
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
    private String sexo;
    private Integer idade;
    private List<String> telefones;
    private String email;
    private String turmaAtual;
    private String centroAtual;
    private String etapaAtual;
    private EstadoDeInscricao estadoInscricao;
    private List<String> sacramentos;
}
```

### Exemplo CatecumenoMapper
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
            .sexo(entity.getIdDadosPessoais().getSexo())
            .idade(calcularIdade(entity.getIdDadosPessoais().getDataNascimento()))
            .estadoInscricao(entity.getEstadoDeInscricao())
            .build();
    }
    
    private Integer calcularIdade(LocalDate dataNascimento) {
        if (dataNascimento == null) return null;
        return Period.between(dataNascimento, LocalDate.now()).getYears();
    }
}
```

---

## 5. EXCEÇÕES CUSTOMIZADAS

### Status
- ⏳ Pendente implementação

### A Implementar
```
src/main/java/co/ao/sigp/catequese/domain/exception/
├── BusinessException.java (base)
├── EntityNotFoundException.java
├── DuplicateEntityException.java
├── ValidationException.java
├── CapacidadeExcedidaException.java
├── HorarioConflitException.java
└── IdadeInvalidaException.java
```

### Hierarquia
```
RuntimeException
└── BusinessException (base para todas)
    ├── EntityNotFoundException
    ├── DuplicateEntityException
    ├── ValidationException
    ├── CapacidadeExcedidaException
    ├── HorarioConflitException
    └── IdadeInvalidaException
```

### Exemplo
```java
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
    
    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}

public class EntityNotFoundException extends BusinessException {
    public EntityNotFoundException(String entidade, Integer id) {
        super(String.format("%s com ID %d não encontrado(a)", entidade, id));
    }
}
```

---

## 6. TESTES UNITÁRIOS

### A Implementar
- ⏳ CatecumenoServiceTest.java
- ⏳ CatequistaServiceTest.java
- ⏳ TurmaServiceTest.java
- ⏳ PresencaServiceTest.java
- ⏳ ValidatorsTest.java

### Localização
```
src/test/java/co/ao/sigp/catequese/domain/service/
```

### Padrões
1. Usar @SpringBootTest
2. Usar @Transactional para rollback automático
3. Cobertura mínima: 70%
4. Testar casos de sucesso e falha
5. Usar métodos auxiliares para criar objetos de teste

### Exemplo
```java
@SpringBootTest
@Transactional
class CatecumenoServiceTest {
    
    @Autowired
    private CatecumenoService service;
    
    @Test
    void deveSalvarCatecumenoComSucesso() {
        // Arrange
        CatequeseCatecumeno catecumeno = criarCatecumenoValido();
        
        // Act
        CatequeseCatecumeno salvo = service.salvar(catecumeno);
        
        // Assert
        assertNotNull(salvo.getId());
        assertNotNull(salvo.getCodigoCatecumeno());
        assertNotNull(salvo.getDataCriacao());
    }
    
    @Test
    void deveRejeitarCatecumenoComIdadeMenorQue6Anos() {
        CatequeseCatecumeno catecumeno = criarCatecumenoValido();
        catecumeno.getIdDadosPessoais()
            .setDataNascimento(LocalDate.now().minusYears(5));
        
        assertThrows(ValidationException.class, 
            () -> service.salvar(catecumeno));
    }
    
    @Test
    void deveDetectarDuplicatas() {
        // Salvar primeiro catecumeno
        CatequeseCatecumeno primeiro = criarCatecumenoValido();
        service.salvar(primeiro);
        
        // Tentar salvar duplicata
        CatequeseCatecumeno duplicata = criarCatecumenoValido();
        
        assertThrows(DuplicateEntityException.class,
            () -> service.salvar(duplicata));
    }
    
    private CatequeseCatecumeno criarCatecumenoValido() {
        GeralDadosPessoais dados = new GeralDadosPessoais();
        dados.setNomeCompleto("João Silva");
        dados.setDataNascimento(LocalDate.now().minusYears(10));
        dados.setSexo("M");
        
        CatequeseCatecumeno catecumeno = new CatequeseCatecumeno();
        catecumeno.setIdDadosPessoais(dados);
        catecumeno.setEstadoDeInscricao(EstadoDeInscricao.NOVA_INSCRICAO);
        
        return catecumeno;
    }
}
```

---

## 7. REGRAS DE NEGÓCIO IMPORTANTES

### Catecumeno
1. Idade mínima: 6 anos
2. Obrigatório ter pelo menos 1 contacto
3. Verificar duplicatas antes de salvar
4. Código gerado automaticamente: CAT{ANO}{0000}
5. Soft delete (remov

ido = 1)

### Catequista
1. Tipo obrigatório: RESIDENTE ou AUXILIAR
2. Auxiliares só podem lecionar Pré-Catecumenato
3. Residentes podem lecionar todas as etapas
4. Código gerado automaticamente: CTQ{ANO}{0000}
5. Validar formações obrigatórias

### Turma
1. Capacidade máxima = capacidade da sala
2. Verificar conflito de horário/sala
3. Mínimo 1 catequista residente
4. Código gerado automaticamente: T{ANO}{ETAPA}{00}

### Inscrição
1. Catecumeno: obrigatório Centro + Etapa + Horário
2. Catequista: obrigatório Centro + Horário
3. Validar idade compatível com etapa
4. Renovação de matrícula anual

### Presença
1. Não permitir duplicatas (mesmo catecumeno/turma/data)
2. Registrar justificativa para faltas
3. Calcular percentual de presença

---

## 8. COMANDOS ÚTEIS

### Compilar
```batch
mvn clean compile
```

### Executar testes
```batch
mvn test
```

### Verificar cobertura
```batch
mvn clean test jacoco:report
```

### Executar aplicação
```batch
run-direct.bat
```

---

## PRÓXIMOS PASSOS

1. ✅ Criar repositórios restantes (seguir padrão dos já criados)
2. ⏳ Implementar todos os serviços
3. ⏳ Criar validadores customizados
4. ⏳ Implementar DTOs e Mappers
5. ⏳ Criar hierarquia de exceções
6. ⏳ Escrever testes unitários
7. ⏳ Documentar APIs
8. ⏳ Validar cobertura de testes (>70%)

---

## ARQUIVOS DE EXEMPLO CRIADOS

### Repositórios
- ✅ CatecumenoRepository.java - Template completo
- ✅ CatequistaRepository.java - Template completo
- ✅ TurmaRepository.java - Template completo
- ✅ PresencaRepository.java - Template completo

Use estes como referência para criar os demais!

---

## ENTREGÁVEIS FASE 2

- [ ] Todos repositórios implementados
- [ ] Todos serviços implementados
- [ ] Validadores customizados funcionais
- [ ] DTOs e conversores completos
- [ ] Exceções customizadas
- [ ] Testes unitários (cobertura > 70%)
- [ ] Documentação atualizada

---

## CRITÉRIOS DE ACEITAÇÃO

✅ Todos CRUDs funcionais
✅ Validações implementadas e testadas
✅ Testes passando (>70% cobertura)
✅ Exceções tratadas adequadamente
✅ Logs estruturados em todos os serviços
✅ Código documentado com JavaDoc

---

**Última Atualização:** 2025-11-18 14:11
**Responsável:** Equipe SIGP-Catequese
