# 💡 EXEMPLO PRÁTICO DE USO DOS PROMPTS

## 🎯 Como Usar os Prompts com IA

Este documento mostra **EXATAMENTE** como usar os prompts fornecidos para implementar o sistema fase por fase.

---

## 📋 CENÁRIO EXEMPLO: IMPLEMENTANDO A FASE 1

### Situação
Você é um desenvolvedor que vai replicar o sistema SIGP-Catequese. Já leu a documentação e está pronto para começar a Fase 1.

---

## 🚀 PASSO A PASSO DETALHADO

### Passo 1: Preparar Ambiente (5 minutos)

```bash
# 1. Verificar Java
java -version
# Saída esperada: java version "17.0.x" ou superior

# 2. Verificar Maven
mvn -version
# Saída esperada: Apache Maven 3.8.x ou superior

# 3. Verificar MySQL
mysql --version
# Saída esperada: mysql Ver 8.0.x

# 4. Criar banco de dados
mysql -u root -p
# Digite sua senha
CREATE DATABASE sigp_catequese CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
SHOW DATABASES;
# Deve aparecer sigp_catequese na lista
EXIT;

# 5. Criar diretório do projeto
mkdir sigp-catequese-javafx
cd sigp-catequese-javafx

# 6. Inicializar Git
git init
git config user.name "Seu Nome"
git config user.email "seu@email.com"
```

---

### Passo 2: Abrir Documento de Engenharia (2 minutos)

1. Abra o arquivo `DOCUMENTO_ENGENHARIA_REPLICACAO_SISTEMA.md`
2. Navegue até a seção **"7. PROMPTS PARA IA - FASE POR FASE"**
3. Localize o **"PROMPT PARA IA - FASE 1: FUNDAÇÃO"**

---

### Passo 3: Copiar Prompt Completo (1 minuto)

Copie TODO o texto do prompt, desde:
```
PROMPT PARA IA - FASE 1: FUNDAÇÃO DO PROJETO
```

Até:
```
Implemente TUDO detalhadamente. Não omita código. Forneça arquivos completos.
```

**IMPORTANTE:** Copie o prompt COMPLETO, incluindo todas as instruções e exemplos.

---

### Passo 4: Abrir Chat da IA (1 minuto)

Opções de IA:
- **ChatGPT:** https://chat.openai.com (recomendado: GPT-4)
- **Claude:** https://claude.ai (recomendado: Claude 3)
- **Outras:** Gemini, Copilot, etc.

---

### Passo 5: Colar Prompt e Enviar (1 minuto)

1. Cole o prompt completo no chat
2. Pressione Enter
3. Aguarde a resposta (pode levar 2-5 minutos)

**Exemplo de como ficará:**

```
Você: [PROMPT COMPLETO DA FASE 1 COLADO AQUI]

IA: Vou implementar a Fase 1 do projeto SIGP-Catequese. 
    Começarei criando a estrutura do projeto Maven...
    
    [IA fornecerá código completo]
```

---

### Passo 6: Receber e Organizar Código (10-15 minutos)

A IA fornecerá vários arquivos. Organize-os na estrutura correta:

**Exemplo de resposta da IA:**

```
IA: Aqui está a implementação completa da Fase 1:

1. pom.xml
[código do pom.xml]

2. src/main/java/co/ao/sigp/catequese/SigpCatequeseApplication.java
[código da classe principal]

3. src/main/resources/application.properties
[configurações]

4. src/main/resources/db/migration/V001__criar_tabelas_iniciais.sql
[script SQL]

[... mais arquivos ...]
```

**Como organizar:**

```bash
# Criar estrutura de diretórios
mkdir -p src/main/java/co/ao/sigp/catequese
mkdir -p src/main/resources/db/migration
mkdir -p src/main/resources/fxml
mkdir -p src/main/resources/css

# Copiar cada arquivo para seu local correto
# Use sua IDE ou editor de texto favorito
```

---

### Passo 7: Compilar Projeto (2 minutos)

```bash
# Compilar projeto
mvn clean install

# Saída esperada:
# [INFO] BUILD SUCCESS
# [INFO] Total time: XX s
```

**Se houver erros:**
1. Leia a mensagem de erro
2. Volte ao chat da IA
3. Cole o erro e peça correção:

```
Você: Recebi o seguinte erro ao compilar:
[COLE O ERRO AQUI]

Por favor, corrija o problema.
```

---

### Passo 8: Executar Aplicação (2 minutos)

```bash
# Executar via Maven
mvn javafx:run

# OU via IDE:
# 1. Abra o projeto na IDE
# 2. Localize SigpCatequeseApplication.java
# 3. Clique com botão direito > Run
```

**Saída esperada:**
- Aplicação inicia
- Tela de login aparece
- Sem erros no console

---

### Passo 9: Testar Login (2 minutos)

Na tela de login:
```
Usuário: root
Senha: admin123
```

Clique em "Entrar"

**Resultado esperado:**
- Login bem-sucedido
- Redirecionamento para tela principal/dashboard
- Mensagem de boas-vindas

---

### Passo 10: Validar Banco de Dados (3 minutos)

```bash
# Conectar ao MySQL
mysql -u root -p sigp_catequese

# Verificar tabelas criadas
SHOW TABLES;

# Saída esperada: lista de 45+ tabelas
# seguranca_utilizador
# seguranca_perfil
# catequese_catecumeno
# catequese_catequista
# [... etc ...]

# Verificar usuário root criado
SELECT * FROM seguranca_utilizador;

# Deve aparecer o usuário root

EXIT;
```

---

### Passo 11: Commit no Git (2 minutos)

```bash
# Adicionar todos os arquivos
git add .

# Commit
git commit -m "Fase 1: Fundação do projeto completa

- Configuração Maven
- Estrutura de pacotes DDD
- Banco de dados com 45+ tabelas
- Entidades JPA completas
- Spring Security configurado
- Tela de login funcional
- Login testado com sucesso"

# Criar tag
git tag -a v1.0-fase1 -m "Fase 1 completa"
```

---

### Passo 12: Documentar Progresso (3 minutos)

Crie arquivo `PROGRESSO.md`:

```markdown
# Progresso do Projeto SIGP-Catequese

## Fase 1: Fundação ✅ COMPLETA
**Data:** 15/11/2025
**Duração:** 1 semana
**Status:** Aprovada

### Entregas:
- [x] Projeto Maven configurado
- [x] Banco de dados criado (45+ tabelas)
- [x] Entidades JPA mapeadas
- [x] Spring Security configurado
- [x] Tela de login funcional
- [x] Login testado com root/admin123

### Problemas Encontrados:
- Nenhum

### Próximos Passos:
- Iniciar Fase 2: Backend Core
- Prazo estimado: 6-8 semanas

---

## Fase 2: Backend Core 🔄 EM ANDAMENTO
**Data Início:** [A definir]
```

---

## 🎯 EXEMPLO DE INTERAÇÃO COM IA

### Conversa Típica

```
═══════════════════════════════════════════════════════════
VOCÊ:
═══════════════════════════════════════════════════════════
PROMPT PARA IA - FASE 1: FUNDAÇÃO DO PROJETO

Você é um engenheiro de software especializado em Java, Spring Boot e JavaFX.
Preciso que você implemente a FASE 1 do projeto SIGP-Catequese.

[... resto do prompt ...]

═══════════════════════════════════════════════════════════
IA:
═══════════════════════════════════════════════════════════
Vou implementar a Fase 1 completa do projeto SIGP-Catequese.
Começarei pela configuração do projeto Maven.

1. POM.XML
-----------
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.5.2</version>
    </parent>
    
    [... código completo ...]
</project>

2. CLASSE PRINCIPAL
-------------------
package co.ao.sigp.catequese;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SigpCatequeseApplication {
    public static void main(String[] args) {
        SpringApplication.run(SigpCatequeseApplication.class, args);
    }
}

[... mais arquivos ...]

═══════════════════════════════════════════════════════════
VOCÊ (se houver erro):
═══════════════════════════════════════════════════════════
Recebi o seguinte erro ao compilar:

[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.11.0:compile
[ERROR] package javafx.application does not exist

Por favor, corrija o problema.

═══════════════════════════════════════════════════════════
IA:
═══════════════════════════════════════════════════════════
O erro indica que as dependências do JavaFX não foram 
configuradas corretamente. Vou corrigir o pom.xml:

Adicione estas dependências:

<dependency>
    <groupId>org.openjfx</groupId>
    <artifactId>javafx-controls</artifactId>
    <version>21</version>
</dependency>
<dependency>
    <groupId>org.openjfx</groupId>
    <artifactId>javafx-fxml</artifactId>
    <version>21</version>
</dependency>

[... correção completa ...]

═══════════════════════════════════════════════════════════
```

---

## ✅ CHECKLIST DE VALIDAÇÃO DA FASE 1

Após implementar, verifique:

- [ ] Projeto compila sem erros (`mvn clean install`)
- [ ] Aplicação inicia sem erros (`mvn javafx:run`)
- [ ] Banco de dados criado automaticamente
- [ ] 45+ tabelas criadas no banco
- [ ] Tela de login aparece
- [ ] Login funciona com root/admin123
- [ ] Redirecionamento após login funciona
- [ ] Sem warnings críticos no console
- [ ] Código commitado no Git
- [ ] Tag criada (v1.0-fase1)

**Se todos os itens estão ✅, a Fase 1 está COMPLETA!**

---

## 🔄 REPETIR PARA PRÓXIMAS FASES

Para Fase 2, 3, 4... até 10:

1. Copie o prompt da fase correspondente
2. Cole no chat da IA
3. Receba implementação
4. Organize código
5. Compile e teste
6. Valide funcionalidades
7. Commit no Git
8. Avance para próxima fase

---

## 💡 DICAS IMPORTANTES

### Dica 1: Mantenha Contexto
Se a IA "esquecer" o contexto, relembre:
```
Você: Estamos implementando o sistema SIGP-Catequese.
Já completamos a Fase 1 (fundação).
Agora vamos para a Fase 2 (backend core).
```

### Dica 2: Peça Código Completo
Sempre enfatize:
```
Você: Por favor, forneça o código COMPLETO do arquivo,
não apenas trechos. Preciso copiar e colar diretamente.
```

### Dica 3: Teste Incrementalmente
Não implemente tudo de uma vez. Teste cada parte:
- Compilação
- Execução
- Funcionalidade específica
- Integração

### Dica 4: Documente Problemas
Se encontrar problemas, documente:
```markdown
## Problema: Erro ao iniciar JavaFX
**Data:** 15/11/2025
**Erro:** Application class not found
**Solução:** Adicionar plugin javafx-maven-plugin
**Status:** Resolvido
```

### Dica 5: Faça Backups
Antes de cada fase nova:
```bash
# Criar branch de backup
git checkout -b backup-fase-1
git checkout main

# Ou criar tag
git tag -a backup-fase-1 -m "Backup antes da Fase 2"
```

---

## 🎉 CONCLUSÃO

Seguindo este exemplo, você conseguirá:

✅ Implementar cada fase sistematicamente  
✅ Validar cada entrega  
✅ Manter controle de versão  
✅ Documentar progresso  
✅ Resolver problemas rapidamente  

**Agora você está pronto para começar!** 🚀

---

**Próximo Passo:** Copie o Prompt da Fase 1 e cole no chat da IA!

---
