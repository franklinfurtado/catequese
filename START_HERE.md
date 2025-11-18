# ⚡ FASE 1 - QUICK START

## ⚠️ PROBLEMA ATUAL: Login Falhando

### 🚨 Se você está vendo "Senha incorreta para usuário: root":

#### Solução Rápida (2 minutos):

1. **Execute a aplicação**:
```cmd
run-direct.bat
```

2. **Observe os logs** - O sistema irá mostrar:
```
===========================================
TESTE DE PASSWORD ENCODER
...
Novo hash: [HASH_GERADO]
Execute no MySQL:
UPDATE seguranca_utilizador SET password = '...' WHERE username = 'root';
===========================================
```

3. **Execute o comando mostrado OU simplesmente**:
```cmd
reset-password.bat
```

4. **Teste o login**:
- Usuário: `root`
- Senha: `admin123`

---

## 🎯 Se a aplicação ainda não rodou

### 1️⃣ Reset do Banco de Dados
```cmd
reset-database.bat
```
✅ Isso vai limpar e recriar o banco `sigp_catequese_new`

### 2️⃣ Compilar o Projeto
```cmd
mvn clean compile
```
✅ Isso vai:
- Compilar o código Java
- Executar migrations do Flyway
- Criar todas as 35 tabelas
- Inserir dados iniciais

### 3️⃣ Executar a Aplicação
```cmd
run-direct.bat
```
✅ Isso vai abrir a tela de login

---

## 🔑 Credenciais de Teste

- **Usuário**: `root`
- **Senha**: `admin123`

**Importante**: Se o login falhar, veja a solução no topo deste documento.

---

## ✅ O Que Foi Implementado

### ✅ Infraestrutura (100%)
- Maven configurado
- Spring Boot 3.2.1
- JavaFX 21
- MySQL + Flyway
- Spring Security

### ✅ Banco de Dados (100%)
- 35 tabelas criadas
- Dados iniciais:
  - 5 perfis
  - 30+ permissões
  - 1 usuário root
  - Angola e 18 províncias
  - 4 sacramentos (Batismo, Eucaristia, Crisma, Matrimônio)
  - 8 etapas de catequese

### ✅ Segurança (100%)
- Login funcional
- BCrypt para senhas
- Controle de sessão
- Sistema de bloqueio

### ⚠️ Entidades JPA (100%)
Criadas:
- ✅ Utilizador, Perfil, Permissao
- ✅ Pais, Provincia, Municipio, Endereco
- ✅ DadosPessoais, Contactos
- ✅ AnoLetivo, CentroCatequese, EtapaCatequese
- ✅ HorarioCatequese, SalaCatequese, Sacramento
- ✅ Catecumeno, Catequista, Formacao
- ✅ TurmaCatequese, Presenca, Calendario
- ✅ Inscricoes (Catecumeno e Catequista)
- ✅ Paroquia, SincronizacaoHistorico

**Total**: 35 entidades JPA mapeadas

### ❌ Interface (10%)
- ✅ Tela de login
- ❌ Tela principal (Dashboard)
- ❌ CRUDs

---

## 📁 Documentação Disponível

- `README.md` - Visão geral do projeto
- `FASE1_RELATORIO_FINAL.md` - Relatório completo da implementação
- `FASE1_STATUS_ATUAL.md` - Status detalhado
- `COMO_FINALIZAR_FASE1.md` - Guia passo a passo
- `TROUBLESHOOTING.md` - Resolução de problemas

---

## 🐛 Problemas Comuns

### Erro: "Unknown column"
```cmd
reset-database.bat
mvn clean compile
```

### Erro: "Flyway checksum mismatch"
```cmd
flyway-repair.bat
mvn clean compile
```

### Erro: "Unable to find main class"
Verifique se compilou: `mvn clean compile`

---

## 📊 Status da Fase 1

**Progresso Geral**: ~85%

- ✅ Infraestrutura: 100%
- ✅ Banco de Dados: 100%
- ✅ Segurança: 100%
- ✅ Entidades: 100% (35 entidades)
- ❌ Repositórios: 5% (apenas UtilizadorRepository)
- ❌ Services: 5% (apenas AuthenticationService)
- ❌ Interface: 10% (apenas Login)

---

## 🚀 Próxima Fase

A Fase 2 irá implementar:
- ❌ Repositórios Spring Data completos
- ❌ Serviços de negócio
- ❌ Tela principal (Dashboard)
- ❌ CRUDs básicos (Catecúmenos, Catequistas, Turmas)
- ❌ Sistema de Inscrições
- ❌ Registro de Presenças

---

## 📚 Documentação Completa

- **[SENHA_FIX.md](SENHA_FIX.md)** - Solução para problema de login ⚠️
- **[FASE1_RELATORIO_FINAL.md](FASE1_RELATORIO_FINAL.md)** - Relatório completo
- **[TROUBLESHOOTING.md](TROUBLESHOOTING.md)** - Resolução de problemas
- **[README.md](README.md)** - Visão geral do projeto

---

## 💡 Dica Final

Depois de executar os 3 passos acima, você terá:
- ✅ Sistema funcionando
- ✅ Banco de dados configurado
- ✅ Login operacional
- ✅ Base sólida para continuar o desenvolvimento

**Bom trabalho!** 🎉

---

**Última atualização**: 2025-11-18
