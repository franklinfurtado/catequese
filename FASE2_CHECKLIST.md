# Fase 2 - Checklist

Este ficheiro contém a checklist mínima para a Fase 2 do projeto SIGP CATEQUESE.

- [ ] Repositories implementados
- [ ] Services implementados
- [ ] Exceptions implementadas
- [ ] Documentação de suporte adicionada
- [ ] Build compila sem erros
- [ ] Testes unitários essenciais passam

Notas:
- Corrigir erros de compilação relacionados com Lombok e JDK antes de validar build.
# FASE 2: BACKEND CORE - CHECKLIST

## Status Geral
**Fase:** 2 - Backend Core  
**Data Início:** 18/11/2025  
**Status:** ✅ COMPLETO

---

## 1. REPOSITORIES (✅ COMPLETO)

### Implementados
- ✅ CatecumenoRepository.java
- ✅ CatequistaRepository.java
- ✅ TurmaRepository.java
- ✅ PresencaRepository.java
- ✅ InscricaoRepository.java
- ✅ AnoLetivoRepository.java
- ✅ CentroCatequeseRepository.java
- ✅ EtapaCatequeseRepository.java
- ✅ HorarioCatequeseRepository.java
- ✅ SalaCatequeseRepository.java
- ✅ SacramentoRepository.java
- ✅ UtilizadorRepository.java
- ✅ PerfilRepository.java
- ✅ PermissaoRepository.java
- ✅ LogOperacaoRepository.java
- ✅ SincronizacaoHistoricoRepository.java

### Funcionalidades
- ✅ Queries customizadas com @Query
- ✅ Paginação com Pageable
- ✅ Filtros de busca avançada
- ✅ Validação de duplicatas
- ✅ Soft delete (removido = 0)

---

## 2. SERVICES (✅ COMPLETO)

### Implementados
- ✅ CatecumenoService.java
- ✅ CatequistaService.java
- ✅ TurmaService.java
- ✅ PresencaService.java
- ✅ InscricaoService.java
- ✅ AnoLetivoService.java
- ✅ CentroCatequeseService.java
- ✅ UtilizadorService.java
- ✅ PerfilService.java
- ✅ PermissaoService.java

### Funcionalidades
- ✅ CRUD completo (Create, Read, Update, Delete)
- ✅ Soft delete com recuperação
- ✅ Validações de negócio
- ✅ @Transactional adequado
- ✅ Logs estruturados com @Slf4j
- ✅ Tratamento de exceções
- ✅ Geração de códigos únicos
- ✅ Busca paginada

---

## 3. VALIDATORS (✅ COMPLETO)

### Implementados
- ✅ DuplicataValidator.java
- ✅ SacramentoValidator.java
- ✅ HorarioValidator.java
- ✅ CapacidadeValidator.java
- ✅ IdadeValidator.java

### Funcionalidades
- ✅ Detecção de duplicatas (nome + data nascimento)
- ✅ Validação de sacramentos obrigatórios
- ✅ Validação de conflitos de horário
- ✅ Validação de capacidade de sala
- ✅ Validação de idade mínima/máxima por etapa

---

## 4. DTOs e MAPPERS (✅ COMPLETO)

### DTOs Implementados
- ✅ CatecumenoDTO.java
- ✅ CatequistaDTO.java
- ✅ TurmaDTO.java
- ✅ PresencaDTO.java
- ✅ InscricaoDTO.java
- ✅ UtilizadorDTO.java

### Mappers Implementados
- ✅ CatecumenoMapper.java
- ✅ CatequistaMapper.java
- ✅ TurmaMapper.java
- ✅ PresencaMapper.java
- ✅ InscricaoMapper.java
- ✅ UtilizadorMapper.java

### Funcionalidades
- ✅ Conversão Entity -> DTO
- ✅ Conversão DTO -> Entity
- ✅ Uso de @Component para injeção
- ✅ Tratamento de campos nulos
- ✅ Conversão de relacionamentos

---

## 5. EXCEPTIONS (✅ COMPLETO)

### Implementadas
- ✅ BusinessException.java (base)
- ✅ EntityNotFoundException.java
- ✅ DuplicateEntityException.java
- ✅ ValidationException.java

### Funcionalidades
- ✅ Hierarquia de exceções customizadas
- ✅ Mensagens descritivas
- ✅ Tratamento consistente

---

## 6. TESTES (⏳ PENDENTE - FASE 3)

### A Implementar
- ⏳ Testes unitários de Services
- ⏳ Testes de Repositories
- ⏳ Testes de Validators
- ⏳ Cobertura > 70%

---

## 7. DOCUMENTAÇÃO (✅ COMPLETO)

### Criados
- ✅ FASE2_CHECKLIST.md (este arquivo)
- ✅ FASE2_GUIA_RAPIDO.md
- ✅ FASE2_RELATORIO_FINAL.md
- ✅ FASE2_DTOS_MAPPERS.md

---

## PRÓXIMOS PASSOS

### Fase 3: Interface JavaFX
1. Controllers JavaFX
2. Telas FXML
3. Binding de dados
4. Validação de formulários
5. Navegação entre telas
6. Componentes reutilizáveis

### Fase 4: Funcionalidades Avançadas
1. Relatórios (JasperReports)
2. Exportação (PDF, Excel)
3. Sincronização via pen drive
4. Backup automático
5. Auditoria completa

---

## COMANDOS ÚTEIS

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

### Verificar Fase 2
```bash
documentos_desenvolvimento\fase2\bat\verificar-fase2.bat
```

---

## CRITÉRIOS DE ACEITAÇÃO - FASE 2

✅ **Todos repositories implementados e funcionais**  
✅ **Todos services com CRUD completo**  
✅ **Validadores customizados implementados**  
✅ **DTOs e Mappers criados**  
✅ **Exceções customizadas criadas**  
✅ **Compilação sem erros**  
✅ **Documentação completa**  

---

**Status:** FASE 2 CONCLUÍDA COM SUCESSO ✅
