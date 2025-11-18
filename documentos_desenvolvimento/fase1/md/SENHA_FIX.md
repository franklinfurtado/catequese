# Guia de Resolução do Problema de Senha

## Problema
Login com `root/admin123` falha com mensagem "Senha incorreta".

## Diagnóstico

O hash BCrypt padrão usado é:
```
$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy
```

## Passos para Resolver

### 1. Verificar senha atual no banco
```bash
check-password.bat
```

Isso mostrará o hash atual armazenado no banco de dados.

### 2. Executar a aplicação para gerar novo hash
```bash
run-direct.bat
```

A aplicação iniciará e o `PasswordTestConfig` irá:
- Testar se o hash atual funciona
- Se não funcionar, gerar um novo hash válido
- Mostrar o comando SQL para atualizar

### 3. Atualizar a senha no banco
Copie o comando SQL exibido nos logs e execute:

```sql
USE sigp_catequese_new;

UPDATE seguranca_utilizador 
SET password = '[NOVO_HASH_GERADO]', 
    tentativas_login = 0, 
    status = 'ATIVO' 
WHERE username = 'root';
```

Ou execute o script:
```bash
reset-password.bat
```

### 4. Testar o login novamente
- Usuário: `root`
- Senha: `admin123`

## Alternativa Rápida

Se preferir, execute diretamente no MySQL:

```sql
USE sigp_catequese_new;

-- Gerar novo hash BCrypt para 'admin123'
UPDATE seguranca_utilizador 
SET password = '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',
    tentativas_login = 0,
    status = 'ATIVO',
    data_ultimo_bloqueio = NULL
WHERE username = 'root';
```

## Possíveis Causas do Problema

1. **Encoding diferente**: O hash pode ter sido armazenado com encoding incorreto
2. **Espaços extras**: Pode haver espaços no início/fim da senha no banco
3. **Versão do BCrypt**: Diferenças entre versões do algoritmo
4. **Caracteres especiais**: Problemas com charset UTF-8

## Verificação Manual

Para testar manualmente se a senha está correta:

```java
BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
String senha = "admin123";
String hash = "$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy";
boolean matches = encoder.matches(senha, hash);
System.out.println("Matches: " + matches); // Deve ser true
```

## Após Resolver

Uma vez que o login funcionar, você pode remover a classe `PasswordTestConfig.java` que foi criada apenas para diagnóstico.

