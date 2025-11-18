# FASE 1 - GUIA DE FINALIZAÇÃO

## Status Atual (2025-11-18)

A estrutura base da Fase 1 está pronta. Para finalizar:

## 1. RESET DO BANCO DE DADOS

Execute o script para limpar e recriar o banco:

```cmd
reset-database.bat
```

Isso vai:
- Remover o banco `sigp_catequese_new` (se existir)
- Criar um novo banco limpo
- Preparar para as migrations do Flyway

## 2. RECOMPILAR O PROJETO

```cmd
mvn clean compile
```

Isso vai:
- Limpar arquivos antigos
- Compilar todas as classes Java
- Executar as migrations do Flyway
- Criar todas as tabelas no banco

## 3. TESTAR A APLICAÇÃO

```cmd
run-direct.bat
```

Credenciais de teste:
- **Usuário**: `root`
- **Senha**: `admin123`

## 4. ENTIDADES CRIADAS

✅ Entidades de Segurança:
- Utilizador
- Perfil
- Permissao

✅ Entidades Utilitárias:
- Pais
- Provincia
- Municipio
- Endereco

✅ Entidades Gerais:
- DadosPessoais
- Contactos

✅ Enums:
- StatusUtilizador
- TipoPerfil
- Sexo
- EstadoCivil

## 5. ENTIDADES PENDENTES (Criar conforme necessário)

Você pode criar as entidades restantes conforme for implementando cada funcionalidade:

### Catequese:
- AnoLetivo
- CentroCatequese
- EtapaCatequese
- HorarioCatequese
- SalaCatequese
- Sacramento
- Catecumeno
- Catequista
- TurmaCatequese
- CatecumenoTurma
- CatequistaTurma
- Presenca
- Calendario
- Inscricoes
- Formacao
- CatequisaFormacao

### Outras:
- Paroquia
- SincronizacaoHistorico

## 6. PRÓXIMAS ETAPAS (FASE 2)

Após confirmar que o login funciona:

1. Criar tela principal (Dashboard)
2. Implementar menu de navegação
3. Criar CRUDs das entidades principais
4. Implementar lógica de negócio nos Services

## 7. TROUBLESHOOTING

### Erro: "Unknown column"
- Execute `reset-database.bat`
- Execute `mvn clean compile`

### Erro: "Flyway checksum mismatch"
- Execute `flyway-repair.bat`
- Execute `mvn clean compile`

### Erro: "Unable to find main class"
- Verifique se o `pom.xml` tem:
  ```xml
  <mainClass>co.ao.sigp.catequese.CatequeseApplication</mainClass>
  ```

### JavaFX não inicia
- Verifique se o Java 17 está instalado
- Verifique as variáveis de ambiente JAVA_HOME

## 8. ARQUIVOS IMPORTANTES

- **pom.xml**: Dependências e plugins
- **application.properties**: Configurações
- **V001__criar_tabelas_iniciais.sql**: Migration inicial
- **CatequeseApplication.java**: Classe principal
- **SecurityConfig.java**: Configuração de segurança
- **LoginController.java**: Controlador de login

## 9. COMANDOS ÚTEIS

```cmd
# Compilar
mvn clean compile

# Executar
run-direct.bat

# Reset DB
reset-database.bat

# Repair Flyway
flyway-repair.bat

# Ver tabelas criadas
check-database.bat
```

## 10. VALIDAÇÃO DA FASE 1

✅ **Critérios de Aceitação:**

1. Aplicação inicia sem erros
2. Banco criado com todas as tabelas
3. Login funciona com usuário root/admin123
4. Mensagens de erro apropriadas

Execute os passos 1, 2 e 3 acima para validar!

---

**Autor**: GitHub Copilot CLI
**Data**: 2025-11-18
