# 🎯 GUIA COMPLETO - FINALIZAÇÃO DA FASE 1

## ⚠️ STATUS ATUAL
**40% Completo** - Faltam componentes críticos para funcionar

---

## 📋 O QUE JÁ FOI IMPLEMENTADO

### ✅ Infraestrutura Básica
1. **Projeto Maven configurado** (pom.xml completo)
2. **Banco de dados estruturado** (33 tabelas via Flyway)
3. **Configurações básicas** (application.properties, SecurityConfig, CacheConfig, FlywayConfig)
4. **Scripts de build e execução** (build.bat, run-direct.bat, flyway-repair.bat, etc)
5. **Migrations V001 e V002** com todas as tabelas e dados iniciais

### ✅ Funcionalidades Operacionais
- Spring Boot inicializa corretamente
- Conexão com MySQL funciona
- Flyway executa migrations
- Cache configurado
- Logs estruturados

---

## ❌ O QUE PRECISA SER IMPLEMENTADO

Para a FASE 1 estar 100% funcional, você precisa completar:

### 1️⃣ CRIAR ESTRUTURA DE DIRETÓRIOS (5 min)

Execute o script:
```cmd
powershell -ExecutionPolicy Bypass -File create-structure.ps1
```

Ou crie manualmente os diretórios:
```
src/main/java/co/ao/sigp/catequese/
├── domain/
│   ├── model/
│   │   └── enums/
│   ├── repository/
│   ├── service/
│   └── exception/
├── infrastructure/
│   ├── security/
│   └── javafx/
└── ui/
    ├── controller/
    └── component/

src/main/resources/
├── fxml/
├── css/
└── images/
```

### 2️⃣ IMPLEMENTAR ENUMS (15 min)

Criar 8 enums em `domain/model/enums/`:
1. `StatusUtilizador.java` - (ATIVO, INATIVO, BLOQUEADO, PENDENTE)
2. `TipoCatequista.java` - (RESIDENTE, AUXILIAR)
3. `StatusInscricao.java` - (PENDENTE, APROVADA, MATRICULADO, REJEITADA, CANCELADA)
4. `TipoInscricao.java` - (NOVA_INSCRICAO, CONFIRMACAO_MATRICULA)
5. `StatusPresenca.java` - (PRESENTE, AUSENTE, FALTA_JUSTIFICADA, ATRASADO)
6. `DiasSemana.java` - (SEGUNDA a DOMINGO)
7. `TipoContacto.java` - (TELEFONE_FIXO, TELEMOVEL, EMAIL, WHATSAPP)
8. `TipoPerfil.java` - (ADMIN, COORDENADOR, SECRETARIO, CATEQUISTA, VISUALIZADOR)

### 3️⃣ CRIAR ENTIDADES JPA PRINCIPAIS (2-3 horas)

Prioridade para fazer o login funcionar:

#### A) Entidades de Segurança (CRÍTICAS)
```java
// domain/model/Utilizador.java
@Entity
@Table(name = "seguranca_utilizador")
public class Utilizador {
    @Id @GeneratedValue
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String username;
    
    @Column(nullable = false)
    private String password;
    
    @Enumerated(EnumType.STRING)
    private StatusUtilizador status;
    
    @ManyToOne
    private Perfil perfil;
    
    private Integer tentativasLogin = 0;
    private LocalDateTime dataUltimoBloqueio;
    // ... getters/setters
}

// domain/model/Perfil.java
@Entity
@Table(name = "seguranca_perfil")
public class Perfil {
    @Id @GeneratedValue
    private Long id;
    private String nome;
    
    @Enumerated(EnumType.STRING)
    private TipoPerfil tipo;
    
    @ManyToMany
    @JoinTable(name = "seguranca_perfil_permissao")
    private Set<Permissao> permissoes;
    // ...
}

// domain/model/Permissao.java
@Entity
@Table(name = "seguranca_permissao")
public class Permissao {
    @Id @GeneratedValue
    private Long id;
    private String codigo;
    private String descricao;
    // ...
}
```

#### B) Repositories (CRÍTICOS)
```java
// domain/repository/UtilizadorRepository.java
public interface UtilizadorRepository extends JpaRepository<Utilizador, Long> {
    Optional<Utilizador> findByUsername(String username);
    Optional<Utilizador> findByUsernameAndStatus(String username, StatusUtilizador status);
}

// domain/repository/PerfilRepository.java
public interface PerfilRepository extends JpaRepository<Perfil, Long> {
}
```

### 4️⃣ IMPLEMENTAR SPRING SECURITY (1 hora)

#### A) UserDetailsService
```java
// infrastructure/security/UserDetailsServiceImpl.java
@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    
    @Autowired
    private UtilizadorRepository utilizadorRepository;
    
    @Override
    public UserDetails loadUserByUsername(String username) {
        Utilizador user = utilizadorRepository
            .findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
            
        if (user.getStatus() == StatusUtilizador.BLOQUEADO) {
            throw new LockedException("Usuário bloqueado");
        }
        
        return User.builder()
            .username(user.getUsername())
            .password(user.getPassword())
            .authorities(getAuthorities(user))
            .accountLocked(user.getStatus() == StatusUtilizador.BLOQUEADO)
            .build();
    }
    
    private Collection<? extends GrantedAuthority> getAuthorities(Utilizador user) {
        return user.getPerfil().getPermissoes().stream()
            .map(p -> new SimpleGrantedAuthority(p.getCodigo()))
            .collect(Collectors.toList());
    }
}
```

#### B) AuthenticationService
```java
// infrastructure/security/AuthenticationService.java
@Service
public class AuthenticationService {
    
    @Autowired
    private UtilizadorRepository utilizadorRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    private static final int MAX_TENTATIVAS = 5;
    
    public boolean authenticate(String username, String password) {
        Optional<Utilizador> userOpt = utilizadorRepository.findByUsername(username);
        
        if (userOpt.isEmpty()) {
            return false;
        }
        
        Utilizador user = userOpt.get();
        
        if (user.getStatus() == StatusUtilizador.BLOQUEADO) {
            throw new RuntimeException("Usuário bloqueado");
        }
        
        if (passwordEncoder.matches(password, user.getPassword())) {
            // Login bem-sucedido
            user.setTentativasLogin(0);
            user.setDataUltimoAcesso(LocalDateTime.now());
            utilizadorRepository.save(user);
            return true;
        } else {
            // Login falhou
            user.setTentativasLogin(user.getTentativasLogin() + 1);
            
            if (user.getTentativasLogin() >= MAX_TENTATIVAS) {
                user.setStatus(StatusUtilizador.BLOQUEADO);
                user.setDataUltimoBloqueio(LocalDateTime.now());
            }
            
            utilizadorRepository.save(user);
            return false;
        }
    }
}
```

### 5️⃣ IMPLEMENTAR INTEGRAÇÃO JAVAFX (1 hora)

#### A) StageManager
```java
// infrastructure/javafx/StageManager.java
@Component
public class StageManager {
    
    private Stage primaryStage;
    private final SpringContext springContext;
    
    @Autowired
    public StageManager(SpringContext springContext) {
        this.springContext = springContext;
    }
    
    public void setPrimaryStage(Stage stage) {
        this.primaryStage = stage;
    }
    
    public void switchScene(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            loader.setControllerFactory(springContext::getBean);
            
            Parent root = loader.load();
            Scene scene = new Scene(root);
            
            primaryStage.setTitle(title);
            primaryStage.setScene(scene);
            primaryStage.show();
            
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar tela: " + fxmlPath, e);
        }
    }
}
```

#### B) SpringContext (Helper)
```java
// infrastructure/javafx/SpringContext.java
@Component
public class SpringContext implements ApplicationContextAware {
    
    private static ApplicationContext context;
    
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        context = applicationContext;
    }
    
    public static <T> T getBean(Class<T> beanClass) {
        return context.getBean(beanClass);
    }
}
```

#### C) JavaFXApplication (Atualizar)
```java
// ui/JavaFXApplication.java
public class JavaFXApplication extends Application {
    
    private ConfigurableApplicationContext springContext;
    
    @Override
    public void init() {
        springContext = CatequeseApplication.getApplicationContext();
    }
    
    @Override
    public void start(Stage primaryStage) {
        StageManager stageManager = springContext.getBean(StageManager.class);
        stageManager.setPrimaryStage(primaryStage);
        stageManager.switchScene("/fxml/login.fxml", "SIGP Catequese - Login");
    }
    
    @Override
    public void stop() {
        springContext.close();
    }
}
```

### 6️⃣ CRIAR TELA DE LOGIN (1-2 horas)

#### A) login.fxml
```xml
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.layout.*?>
<?import javafx.scene.control.*?>
<?import javafx.geometry.Insets?>

<BorderPane xmlns:fx="http://javafx.com/fxml" 
            fx:controller="co.ao.sigp.catequese.ui.controller.LoginController"
            prefHeight="600" prefWidth="800"
            styleClass="root">
    
    <center>
        <VBox alignment="CENTER" spacing="20" styleClass="login-box">
            <padding>
                <Insets top="40" right="40" bottom="40" left="40"/>
            </padding>
            
            <Label text="SIGP Catequese" styleClass="title"/>
            <Label text="Sistema Integrado de Gestão Paroquial" styleClass="subtitle"/>
            
            <VBox spacing="10">
                <Label text="Utilizador:"/>
                <TextField fx:id="txtUsername" promptText="Digite seu usuário"/>
                
                <Label text="Senha:"/>
                <PasswordField fx:id="txtPassword" promptText="Digite sua senha"
                              onAction="#handleLogin"/>
                
                <Label fx:id="lblError" styleClass="error" visible="false"/>
            </VBox>
            
            <HBox spacing="10" alignment="CENTER">
                <Button text="Entrar" onAction="#handleLogin" 
                        styleClass="btn-primary" prefWidth="120"/>
                <Button text="Sair" onAction="#handleExit" 
                        styleClass="btn-secondary" prefWidth="120"/>
            </HBox>
            
            <Label text="v1.0.0 - © 2024" styleClass="version"/>
        </VBox>
    </center>
</BorderPane>
```

#### B) LoginController.java
```java
// ui/controller/LoginController.java
@Component
public class LoginController {
    
    @FXML
    private TextField txtUsername;
    
    @FXML
    private PasswordField txtPassword;
    
    @FXML
    private Label lblError;
    
    @Autowired
    private AuthenticationService authService;
    
    @Autowired
    private StageManager stageManager;
    
    @FXML
    public void handleLogin() {
        String username = txtUsername.getText();
        String password = txtPassword.getText();
        
        if (username.isEmpty() || password.isEmpty()) {
            showError("Por favor, preencha todos os campos");
            return;
        }
        
        try {
            if (authService.authenticate(username, password)) {
                // Login bem-sucedido
                stageManager.switchScene("/fxml/main.fxml", "SIGP Catequese - Principal");
            } else {
                showError("Usuário ou senha inválidos");
            }
        } catch (Exception e) {
            showError("Erro ao fazer login: " + e.getMessage());
        }
    }
    
    @FXML
    public void handleExit() {
        Platform.exit();
    }
    
    private void showError(String message) {
        lblError.setText(message);
        lblError.setVisible(true);
    }
}
```

#### C) login.css
```css
.root {
    -fx-background-color: linear-gradient(to bottom, #2196F3, #1976D2);
}

.login-box {
    -fx-background-color: white;
    -fx-background-radius: 10;
    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 10, 0, 0, 5);
    -fx-max-width: 400px;
}

.title {
    -fx-font-size: 32px;
    -fx-font-weight: bold;
    -fx-text-fill: #1976D2;
}

.subtitle {
    -fx-font-size: 14px;
    -fx-text-fill: #666;
}

.error {
    -fx-text-fill: #D32F2F;
    -fx-font-size: 12px;
}

.btn-primary {
    -fx-background-color: #2196F3;
    -fx-text-fill: white;
    -fx-font-size: 14px;
    -fx-cursor: hand;
}

.btn-primary:hover {
    -fx-background-color: #1976D2;
}

.btn-secondary {
    -fx-background-color: #9E9E9E;
    -fx-text-fill: white;
    -fx-font-size: 14px;
    -fx-cursor: hand;
}

.version {
    -fx-font-size: 10px;
    -fx-text-fill: #999;
}
```

### 7️⃣ CRIAR TELA PRINCIPAL BÁSICA (30 min)

#### main.fxml (provisório)
```xml
<?xml version="1.0" encoding="UTF-8"?>
<?import javafx.scene.layout.*?>
<?import javafx.scene.control.*?>

<BorderPane xmlns:fx="http://javafx.com/fxml" prefHeight="768" prefWidth="1024">
    <top>
        <MenuBar>
            <Menu text="Arquivo">
                <MenuItem text="Sair" onAction="#handleExit"/>
            </Menu>
            <Menu text="Catequese">
                <MenuItem text="Catecumenos"/>
                <MenuItem text="Catequistas"/>
                <MenuItem text="Turmas"/>
            </Menu>
        </MenuBar>
    </top>
    
    <center>
        <Label text="Bem-vindo ao SIGP Catequese!" 
               style="-fx-font-size: 24px; -fx-padding: 20;"/>
    </center>
</BorderPane>
```

---

## 🚀 ORDEM DE IMPLEMENTAÇÃO RECOMENDADA

### Passo 1: Estrutura
1. Execute `create-structure.ps1`
2. Verifique se todos os diretórios foram criados

### Passo 2: Enums
3. Crie os 8 arquivos enum em `domain/model/enums/`

### Passo 3: Entidades Básicas
4. Crie `Utilizador.java`
5. Crie `Perfil.java`
6. Crie `Permissao.java`

### Passo 4: Repositories
7. Crie `UtilizadorRepository.java`
8. Crie `PerfilRepository.java`

### Passo 5: Segurança
9. Crie `UserDetailsServiceImpl.java`
10. Crie `AuthenticationService.java`
11. Atualize `SecurityConfig.java`

### Passo 6: JavaFX
12. Crie `StageManager.java`
13. Crie `SpringContext.java`
14. Atualize `JavaFXApplication.java`

### Passo 7: Login
15. Crie `login.fxml`
16. Crie `login.css`
17. Crie `LoginController.java`
18. Crie `main.fxml` (básico)

### Passo 8: Testar
19. Execute `flyway-repair.bat` (se necessário)
20. Execute `build.bat`
21. Execute `run-direct.bat`
22. Teste login com: **root / admin123**

---

## ✅ CRITÉRIOS DE ACEITAÇÃO

Após implementar tudo acima:

- [x] Aplicação inicia sem erros
- [x] Tela de login aparece
- [x] Login com root/admin123 funciona
- [x] Redireciona para tela principal após login
- [x] Mensagens de erro aparecem corretamente
- [x] Banco tem todas as 33 tabelas criadas

---

## 📚 RECURSOS ADICIONAIS

### Dependências no pom.xml (já configuradas)
- Spring Boot 3.2.1
- JavaFX 21.0.1
- Spring Security
- Spring Data JPA
- Flyway
- MySQL Connector
- Lombok

### Configurações (já feitas)
- application.properties
- Flyway migrations V001 e V002
- Scripts de build e execução

### Próximas Fases
- **FASE 2:** CRUD de Catecumenos
- **FASE 3:** CRUD de Catequistas
- **FASE 4:** Gestão de Turmas
- **FASE 5:** Presença e Relatórios
- **FASE 6:** Sincronização via Pen Drive

---

## 🆘 TROUBLESHOOTING

Se encontrar problemas:

1. **Flyway checksum mismatch:** Execute `flyway-repair.bat`
2. **MySQL não conecta:** Verifique com `check-database.bat`
3. **Erro de compilação:** Execute `build.bat` novamente
4. **JavaFX não encontra FXML:** Verifique o caminho `/fxml/login.fxml`

---

**Documento criado em:** 2025-11-18
**Versão:** 1.0
**Autor:** Sistema SIGP
