# INFORME DE ARQUITECTURA DE SOFTWARE
## Proyecto: PlazaChina - Sistema de E-commerce

---

## 1. ARQUITECTURA DE SOFTWARE

### 1.1 Patrón DAO (Data Access Object)

El proyecto implementa el patrón DAO a través de los repositorios de Spring Data JPA:

```java
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByCorreo(String correo);
    Optional<Usuario> findByDni(String dni);
}
```

**Características del patrón DAO implementado:**
- **Separación de responsabilidades**: Los repositorios encapsulan toda la lógica de acceso a datos
- **Abstracción de la base de datos**: Los controladores y servicios no conocen los detalles de la persistencia
- **Métodos personalizados**: Cada repositorio define métodos específicos para su entidad
- **Herencia de JpaRepository**: Aprovecha los métodos CRUD predefinidos de Spring Data

**Repositorios implementados:**
- `UsuarioRepository` - Gestión de usuarios
- `ProductoRepository` - Gestión de productos  
- `PagoRepository` - Gestión de pagos
- `DetalleVentaRepository` - Gestión de detalles de venta
- `CarritoRepository` - Gestión del carrito de compras

### 1.2 Patrón MVC (Model-View-Controller)

El proyecto sigue estrictamente el patrón MVC:

#### **Model (Modelo)**
```java
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String dni;
    
    // ... otros campos y relaciones
}
```

#### **View (Vista)**
- **Templates Thymeleaf**: `src/main/resources/templates/`
- **Vistas principales**:
  - `admin_ventas.html` - Panel de administración de ventas
  - `index.html` - Página principal
  - `login.html` - Formulario de autenticación
  - `registro.html` - Formulario de registro

#### **Controller (Controlador)**
```java
@Controller
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "index";
    }
}
```

**Controladores implementados:**
- `HomeController` - Página principal
- `LoginController` - Autenticación
- `RegistroController` - Registro de usuarios
- `AdminController` - Panel de administración
- `PagoController` - Gestión de pagos
- `ProductoController` - Gestión de productos

### 1.3 Inyección de Dependencias

El proyecto utiliza la inyección de dependencias de Spring Framework:

#### **Inyección por Constructor (Recomendada)**
```java
@Service
public class UsuarioServiceImpl implements UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    
    @Autowired
    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, 
                            BCryptPasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }
}

#### **Inyección por Anotación @Autowired**

@Controller
public class PagoController {
    @Autowired
    private PagoService pagoService;
    
    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private CarritoService carritoService;
}

#### **Configuración de Beans**

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // Configuración de seguridad
    }
}
```

### 1.4 Principios SOLID

#### **S - Single Responsibility Principle (SRP)**
Cada clase tiene una única responsabilidad:
- `UsuarioRepository` - Solo acceso a datos de usuarios
- `PagoService` - Solo lógica de negocio de pagos
- `SecurityConfig` - Solo configuración de seguridad

#### **O - Open/Closed Principle (OCP)**
El código está abierto para extensión pero cerrado para modificación:
```java
public interface UsuarioService {
    // Métodos base
}

@Service
public class UsuarioServiceImpl implements UsuarioService {
    // Implementación específica
}
```

#### **L - Liskov Substitution Principle (LSP)**
Las implementaciones pueden sustituir a las interfaces:
```java
// Se puede inyectar cualquier implementación de UsuarioService
@Autowired
private UsuarioService usuarioService; // Puede ser UsuarioServiceImpl
```

#### **I - Interface Segregation Principle (ISP)**
Interfaces específicas para cada funcionalidad:
- `UsuarioService` - Operaciones de usuario
- `ProductoService` - Operaciones de producto
- `PagoService` - Operaciones de pago

#### **D - Dependency Inversion Principle (DIP)**
Depende de abstracciones, no de implementaciones concretas:
```java
// Depende de la interfaz, no de la implementación
private final UsuarioRepository usuarioRepository;
```

---

## 2. USO DE MAVEN Y PATRONES DE DISEÑO

### 2.1 Configuración Maven

#### **pom.xml - Gestión de Dependencias**
```xml
<dependencies>
    <!-- Spring Boot Starter Web -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    
    <!-- Spring Boot Starter Data JPA -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    
    <!-- Spring Boot Starter Security -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-security</artifactId>
    </dependency>
    
    <!-- MySQL Connector -->
    <dependency>
        <groupId>com.mysql</groupId>
        <artifactId>mysql-connector-j</artifactId>
        <scope>runtime</scope>
    </dependency>
</dependencies>
```

#### **Plugins Maven**
```xml
<build>
    <plugins>
        <plugin>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-maven-plugin</artifactId>
        </plugin>
    </plugins>
</build>
```

### 2.2 Patrones de Diseño Implementados

#### **Patrón Singleton**
Spring Framework gestiona automáticamente los beans como singletons:
```java
@Service // Bean singleton por defecto
public class UsuarioServiceImpl implements UsuarioService {
    // Una sola instancia en toda la aplicación
}
```

#### **Patrón Factory**
Spring IoC Container actúa como factory para crear beans:
```java
@Bean
public BCryptPasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}
```

#### **Patrón Strategy**
Diferentes estrategias de pago:
```java
@Service
public class PasarelaPagoService {
    // Estrategias para diferentes métodos de pago
    // Yape, Plin, PayPal
}
```

#### **Patrón Observer**
Spring Security implementa el patrón observer para eventos de autenticación:
```java
@Bean
public AuthenticationSuccessHandler authenticationSuccessHandler() {
    return (request, response, authentication) -> {
        // Manejo de eventos de autenticación exitosa
    };
}
```

---

## 3. CONTROL DE VERSIONES CON GIT Y GITHUB

### 3.1 Configuración del Repositorio

#### **Repositorio Remoto**
```
Origin: https://github.com/soog-Guillermo/proyectoIn.git
```

#### **Historial de Commits**
```
eda6007 - ultimos cambios aplicados para administrador
7e2cb2b - se arreglaron los errores en la ruta admin/bienvenida
c685c7d - arreglando algunos errores en AdminController
7129243 - proyecto con modificaciones simples
1ac085c - se modificaron funcionalidades
3bba2b3 - Merge branch 'dd'
64a33f9 - se han agregado nuevos html y modificamos algunas partes necesarias
524d2aa - se ha agregado el admin_descuento y admin_usuarios
9b1819e - se ha agregado el modo admin para gestionar los productos y ventas
af1ad54 - se ha mejorado la pasarela de pago en yape, plin y paypal
```

### 3.2 Flujo de Trabajo Git

#### **Ramas Utilizadas**
- `main` - Rama principal del proyecto
- `dd` - Rama de desarrollo (mergeada)

#### **Buenas Prácticas Implementadas**
- **Commits descriptivos**: Cada commit describe claramente los cambios
- **Merges organizados**: Uso de merge para integrar ramas de desarrollo
- **Historial limpio**: Commits atómicos y bien documentados

---

## 4. FUNCIONALIDAD DE EMAIL

### 4.1 Análisis de la Implementación Actual

**Estado**: La funcionalidad de email no está completamente implementada en el código actual.

**Evidencia encontrada**:
- No hay dependencias de JavaMail en `pom.xml`
- No hay clases de servicio de email
- Solo hay referencias a email en configuración de PayPal

### 4.2 Propuesta de Implementación

#### **4.2.1 Agregar Dependencias Maven**
```xml
<!-- JavaMail API -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-mail</artifactId>
</dependency>
```

#### **4.2.2 Configuración de Email**
```java
@Configuration
public class EmailConfig {
    @Bean
    public JavaMailSender javaMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost("smtp.gmail.com");
        mailSender.setPort(587);
        mailSender.setUsername("tu-email@gmail.com");
        mailSender.setPassword("tu-contraseña-de-aplicación");
        
        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.debug", "true");
        
        return mailSender;
    }
}
```

#### **4.2.3 Servicio de Email**
```java
@Service
public class EmailService {
    @Autowired
    private JavaMailSender emailSender;
    
    public void sendSimpleMessage(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        emailSender.send(message);
    }
    
    public void sendOrderConfirmation(String to, String orderNumber, BigDecimal total) {
        String subject = "Confirmación de Pedido - PlazaChina";
        String text = String.format(
            "Su pedido #%s ha sido confirmado.\nTotal: S/ %.2f\nGracias por su compra!",
            orderNumber, total
        );
        sendSimpleMessage(to, subject, text);
    }
}
```

#### **4.2.4 Integración en el Controlador de Pagos**
```java
@Controller
public class PagoController {
    @Autowired
    private EmailService emailService;
    
    @PostMapping("/procesar-pago")
    public String procesarPago(@ModelAttribute Pago pago, Model model) {
        // Lógica de procesamiento de pago
        
        // Enviar confirmación por email
        emailService.sendOrderConfirmation(
            pago.getUsuario().getCorreo(),
            pago.getNumeroBoleta(),
            pago.getMontoPagado()
        );
        
        return "redirect:/confirmacion";
    }
}
```

---

## 5. DIAGRAMAS DE ARQUITECTURA

### 5.1 Diagrama de Capas MVC

```
┌─────────────────────────────────────────────────────────────┐
│                    PRESENTACIÓN (VISTA)                     │
├─────────────────────────────────────────────────────────────┤
│  Thymeleaf Templates                                        │
│  • admin_ventas.html                                        │
│  • index.html                                               │
│  • login.html                                               │
│  • registro.html                                            │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                   CONTROLADORES                             │
├─────────────────────────────────────────────────────────────┤
│  • HomeController                                           │
│  • LoginController                                          │
│  • AdminController                                          │
│  • PagoController                                           │
│  • ProductoController                                       │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                    SERVICIOS (LÓGICA DE NEGOCIO)            │
├─────────────────────────────────────────────────────────────┤
│  • UsuarioService                                           │
│  • ProductoService                                          │
│  • PagoService                                              │
│  • CarritoService                                           │
│  • EmailService (Propuesto)                                 │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                    REPOSITORIOS (DAO)                       │
├─────────────────────────────────────────────────────────────┤
│  • UsuarioRepository                                        │
│  • ProductoRepository                                       │
│  • PagoRepository                                           │
│  • DetalleVentaRepository                                   │
│  • CarritoRepository                                        │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                    BASE DE DATOS                            │
├─────────────────────────────────────────────────────────────┤
│  MySQL Database                                             │
│  • usuarios                                                 │
│  • productos                                                │
│  • pagos                                                    │
│  • detalles_venta                                           │
│  • carritos                                                 │
└─────────────────────────────────────────────────────────────┘
```

### 5.2 Diagrama de Inyección de Dependencias

```
┌─────────────────┐    @Autowired    ┌─────────────────┐
│   Controller    │─────────────────▶│    Service      │
│                 │                  │                 │
│ • HomeController│                  │ • UsuarioService│
│ • PagoController│                  │ • PagoService   │
│ • AdminController│                 │ • ProductoService│
└─────────────────┘                  └─────────────────┘
                                              │
                                              ▼
                                     ┌─────────────────┐
                                     │   Repository    │
                                     │                 │
                                     │ • UsuarioRepo   │
                                     │ • PagoRepo      │
                                     │ • ProductoRepo  │
                                     └─────────────────┘
                                              │
                                              ▼
                                     ┌─────────────────┐
                                     │  Base de Datos  │
                                     │     MySQL       │
                                     └─────────────────┘
```

### 5.3 Diagrama de Flujo de Pago con Email

```
┌─────────────┐    ┌─────────────┐    ┌─────────────┐
│   Usuario   │───▶│  Controller │───▶│   Service   │
│             │    │             │    │             │
│ Realiza     │    │ PagoController│   │ PagoService │
│ Compra      │    │             │    │             │
└─────────────┘    └─────────────┘    └─────────────┘
                            │                │
                            ▼                ▼
                   ┌─────────────┐    ┌─────────────┐
                   │ Repository  │    │ EmailService│
                   │             │    │             │
                   │ PagoRepo    │    │ Envía       │
                   │             │    │ Confirmación│
                   └─────────────┘    └─────────────┘
                            │                │
                            ▼                ▼
                   ┌─────────────┐    ┌─────────────┐
                   │ Base de     │    │   Usuario   │
                   │ Datos       │    │ Recibe Email│
                   │ MySQL       │    │             │
                   └─────────────┘    └─────────────┘
```

---

## 6. CONCLUSIONES

### 6.1 Fortalezas de la Arquitectura

1. **Separación clara de responsabilidades** siguiendo el patrón MVC
2. **Inyección de dependencias** bien implementada con Spring Framework
3. **Patrón DAO** robusto usando Spring Data JPA
4. **Principios SOLID** aplicados correctamente
5. **Gestión de dependencias** eficiente con Maven
6. **Control de versiones** organizado con Git/GitHub

### 6.2 Áreas de Mejora

1. **Implementar funcionalidad de email** completa
2. **Agregar más patrones de diseño** como Observer para eventos
3. **Implementar logging** estructurado
4. **Agregar tests unitarios** y de integración
5. **Documentación de API** con Swagger/OpenAPI

### 6.3 Recomendaciones

1. **Completar la implementación de email** siguiendo la propuesta
2. **Implementar manejo de excepciones** más robusto
3. **Agregar validaciones** más exhaustivas
4. **Implementar cache** para mejorar rendimiento
5. **Configurar CI/CD** para automatizar despliegues

---

**Fecha de elaboración**: Diciembre 2024  
**Versión del proyecto**: 0.0.1-SNAPSHOT  
**Tecnologías principales**: Spring Boot 3.5.0, Java 17, MySQL, Thymeleaf, Spring Security 