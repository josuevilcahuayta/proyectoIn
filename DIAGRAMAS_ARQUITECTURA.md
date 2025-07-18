# DIAGRAMAS DE ARQUITECTURA - PLAZACHINA
## Visualización de la Estructura del Proyecto

---

## 1. DIAGRAMA GENERAL DE ARQUITECTURA

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              PLAZACHINA E-COMMERCE                              │
│                              Sistema de Gestión                                 │
└─────────────────────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────────────────────┐
│                              CAPA DE PRESENTACIÓN                               │
├─────────────────────────────────────────────────────────────────────────────────┤
│  🌐 NAVEGADOR WEB                                                              │
│  ├── Página Principal (/)                                                       │
│  ├── Login (/login)                                                             │
│  ├── Registro (/registro)                                                       │
│  ├── Productos (/productos-publicos)                                            │
│  ├── Carrito (/carrito)                                                         │
│  ├── Pago (/pago)                                                               │
│  └── Panel Admin (/admin/*)                                                     │
└─────────────────────────────────────────────────────────────────────────────────┘
                                        │
                                        ▼
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              CAPA DE CONTROLADORES                              │
├─────────────────────────────────────────────────────────────────────────────────┤
│  🎮 SPRING CONTROLLERS                                                          │
│  ├── HomeController          → Página principal                                 │
│  ├── LoginController         → Autenticación                                    │
│  ├── RegistroController      → Registro de usuarios                             │
│  ├── ProductoController      → Gestión de productos                             │
│  ├── CarritoController       → Gestión del carrito                             │
│  ├── PagoController          → Procesamiento de pagos                          │
│  ├── AdminController         → Panel de administración                          │
│  ├── AdminProductoController → Gestión admin de productos                      │
│  ├── AdminUsuarioController  → Gestión admin de usuarios                       │
│  ├── AdminVentasController   → Gestión admin de ventas                         │
│  └── AdminDescuentoController→ Gestión admin de descuentos                     │
└─────────────────────────────────────────────────────────────────────────────────┘
                                        │
                                        ▼
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              CAPA DE SERVICIOS                                  │
├─────────────────────────────────────────────────────────────────────────────────┤
│  ⚙️ SPRING SERVICES (LÓGICA DE NEGOCIO)                                        │
│  ├── UsuarioService          → Gestión de usuarios                             │
│  ├── ProductoService         → Gestión de productos                            │
│  ├── CarritoService          → Gestión del carrito                             │
│  ├── PagoService             → Procesamiento de pagos                          │
│  ├── PasarelaPagoService     → Integración con pasarelas de pago               │
│  └── EmailService            → Envío de emails (PROPUESTO)                     │
└─────────────────────────────────────────────────────────────────────────────────┘
                                        │
                                        ▼
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              CAPA DE ACCESO A DATOS                             │
├─────────────────────────────────────────────────────────────────────────────────┤
│  🗄️ SPRING DATA JPA REPOSITORIES (DAO PATTERN)                                 │
│  ├── UsuarioRepository       → CRUD de usuarios                                │
│  ├── ProductoRepository      → CRUD de productos                               │
│  ├── CarritoRepository       → CRUD del carrito                                │
│  ├── PagoRepository          → CRUD de pagos                                   │
│  └── DetalleVentaRepository  → CRUD de detalles de venta                       │
└─────────────────────────────────────────────────────────────────────────────────┘
                                        │
                                        ▼
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              BASE DE DATOS                                      │
├─────────────────────────────────────────────────────────────────────────────────┤
│  🗃️ MYSQL DATABASE                                                             │
│  ├── usuarios                → Información de usuarios                         │
│  ├── productos               → Catálogo de productos                           │
│  ├── carritos                → Carritos de compra                              │
│  ├── pagos                   → Transacciones de pago                           │
│  └── detalles_venta          → Detalles de productos vendidos                  │
└─────────────────────────────────────────────────────────────────────────────────┘
```

---

## 2. DIAGRAMA DE INYECCIÓN DE DEPENDENCIAS

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              SPRING IOC CONTAINER                               │
│                              (ApplicationContext)                               │
└─────────────────────────────────────────────────────────────────────────────────┘

┌─────────────────┐    @Autowired    ┌─────────────────┐    @Autowired    ┌─────────────────┐
│   CONTROLLER    │─────────────────▶│    SERVICE      │─────────────────▶│   REPOSITORY    │
│                 │                  │                 │                  │                 │
│ • HomeController│                  │ • UsuarioService│                  │ • UsuarioRepo   │
│ • PagoController│                  │ • PagoService   │                  │ • PagoRepo      │
│ • AdminController│                 │ • ProductoService│                 │ • ProductoRepo  │
│ • LoginController│                 │ • CarritoService│                  │ • CarritoRepo   │
└─────────────────┘                  └─────────────────┘                  └─────────────────┘
         │                                    │                                    │
         │                                    │                                    │
         ▼                                    ▼                                    ▼
┌─────────────────┐                  ┌─────────────────┐                  ┌─────────────────┐
│   TEMPLATES     │                  │   CONFIGURATION │                  │   DATABASE      │
│                 │                  │                 │                  │                 │
│ • Thymeleaf     │                  │ • SecurityConfig│                  │ • MySQL         │
│ • HTML Views    │                  │ • EmailConfig   │                  │ • JPA Entities  │
│ • Static Assets │                  │ • Bean Definitions│                │ • Tables        │
└─────────────────┘                  └─────────────────┘                  └─────────────────┘
```

---

## 3. DIAGRAMA DEL PATRÓN MVC

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                                    MODEL                                        │
├─────────────────────────────────────────────────────────────────────────────────┤
│  📊 ENTIDADES JPA                                                               │
│  ┌─────────────────┐  ┌─────────────────┐  ┌─────────────────┐  ┌─────────────────┐
│  │     Usuario     │  │    Producto     │  │      Pago       │  │     Carrito     │
│  │                 │  │                 │  │                 │  │                 │
│  │ • id: Long      │  │ • id: Long      │  │ • id: Long      │  │ • id: Long      │
│  │ • dni: String   │  │ • nombre: String│  │ • monto: BigDecimal│ • usuario: Usuario│
│  │ • nombre: String│  │ • precio: BigDecimal│ • metodo: String│ • productos: List│
│  │ • correo: String│  │ • stock: int    │  │ • estado: Estado│  │ • fecha: LocalDateTime│
│  │ • tipo: TipoUsuario│ • categoria: String│ • fecha: LocalDateTime│  │                 │
│  └─────────────────┘  └─────────────────┘  └─────────────────┘  └─────────────────┘
└─────────────────────────────────────────────────────────────────────────────────┘
                                        │
                                        ▼
┌─────────────────────────────────────────────────────────────────────────────────┐
│                                   CONTROLLER                                    │
├─────────────────────────────────────────────────────────────────────────────────┤
│  🎮 CONTROLADORES SPRING                                                        │
│  ┌─────────────────┐  ┌─────────────────┐  ┌─────────────────┐  ┌─────────────────┐
│  │ HomeController  │  │ PagoController  │  │ AdminController │  │ LoginController │
│  │                 │  │                 │  │                 │  │                 │
│  │ @GetMapping("/")│  │ @PostMapping    │  │ @GetMapping     │  │ @GetMapping     │
│  │ public String   │  │ ("/procesar-pago")│ ("/admin/*")     │  │ ("/login")      │
│  │ home()          │  │ public String   │  │ public String   │  │ public String   │
│  │                 │  │ procesarPago()  │  │ adminPanel()    │  │ login()         │
│  └─────────────────┘  └─────────────────┘  └─────────────────┘  └─────────────────┘
└─────────────────────────────────────────────────────────────────────────────────┘
                                        │
                                        ▼
┌─────────────────────────────────────────────────────────────────────────────────┐
│                                     VIEW                                        │
├─────────────────────────────────────────────────────────────────────────────────┤
│  🎨 TEMPLATES THYMELEAF                                                         │
│  ┌─────────────────┐  ┌─────────────────┐  ┌─────────────────┐  ┌─────────────────┐
│  │    index.html   │  │   login.html    │  │ admin_ventas.html│  │  registro.html  │
│  │                 │  │                 │  │                 │  │                 │
│  │ • Página principal│ • Formulario     │  │ • Panel admin   │  │ • Formulario    │
│  │ • Catálogo      │  │   de login      │  │ • Gráficos      │  │   de registro   │
│  │ • Navegación    │  │ • Validación    │  │ • Tablas        │  │ • Validación    │
│  │ • Footer        │  │ • Mensajes error│  │ • Estadísticas  │  │ • Mensajes      │
│  └─────────────────┘  └─────────────────┘  └─────────────────┘  └─────────────────┘
└─────────────────────────────────────────────────────────────────────────────────┘
```

---

## 4. DIAGRAMA DE FLUJO DE PAGO

```
┌─────────────┐
│   USUARIO   │
│             │
│ Selecciona  │
│ productos   │
└─────────────┘
       │
       ▼
┌─────────────┐
│  CARRITO    │
│             │
│ Agrega      │
│ productos   │
└─────────────┘
       │
       ▼
┌─────────────┐    ┌─────────────┐    ┌─────────────┐
│ PAGO        │───▶│ PASARELA    │───▶│ BANCO/      │
│             │    │ DE PAGO     │    │ PAYPAL      │
│ • Yape      │    │             │    │             │
│ • Plin      │    │ • Valida    │    │ • Procesa   │
│ • PayPal    │    │ • Envía     │    │ • Confirma  │
└─────────────┘    └─────────────┘    └─────────────┘
       │                   │                   │
       ▼                   ▼                   ▼
┌─────────────┐    ┌─────────────┐    ┌─────────────┐
│ CONFIRMACIÓN│    │ EMAIL       │    │ BASE DE     │
│             │    │ SERVICE     │    │ DATOS       │
│ • Boleta    │    │             │    │             │
│ • Estado    │    │ • Envía     │    │ • Guarda    │
│ • Detalles  │    │   confirmación│   │   transacción│
└─────────────┘    └─────────────┘    └─────────────┘
```

---

## 5. DIAGRAMA DE SEGURIDAD (SPRING SECURITY)

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              SPRING SECURITY                                    │
└─────────────────────────────────────────────────────────────────────────────────┘

┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   REQUEST       │───▶│  SECURITY       │───▶│  AUTHORIZATION  │
│                 │    │  FILTER CHAIN   │    │                 │
│ • URL           │    │                 │    │ • ROLE_ADMIN    │
│ • Method        │    │ • Authentication│    │ • ROLE_USER     │
│ • Headers       │    │ • Authorization │    │ • Permissions   │
└─────────────────┘    └─────────────────┘    └─────────────────┘
                                │
                                ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   LOGIN         │    │  USER DETAILS   │    │  PASSWORD       │
│   FORM          │    │  SERVICE        │    │  ENCODER        │
│                 │    │                 │    │                 │
│ • Username      │    │ • Loads user    │    │ • BCrypt        │
│ • Password      │    │ • Validates     │    │ • Hashing       │
│ • Submit        │    │ • Returns roles │    │ • Verification  │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

---

## 6. DIAGRAMA DE PATRONES DE DISEÑO

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              PATRONES DE DISEÑO                                 │
└─────────────────────────────────────────────────────────────────────────────────┘

┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   SINGLETON     │    │    FACTORY      │    │    STRATEGY     │
│                 │    │                 │    │                 │
│ @Service        │    │ @Bean           │    │ PasarelaPago    │
│ @Repository     │    │ @Configuration  │    │ • Yape          │
│ @Controller     │    │ • Bean creation │    │ • Plin          │
│                 │    │ • IoC Container │    │ • PayPal        │
└─────────────────┘    └─────────────────┘    └─────────────────┘

┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   OBSERVER      │    │     DAO         │    │     MVC         │
│                 │    │                 │    │                 │
│ Event Listeners │    │ Repository      │    │ Model-View-     │
│ • Authentication│    │ Pattern         │    │ Controller      │
│ • Payment       │    │ • Data Access   │    │ • Separation    │
│ • Email         │    │ • Abstraction   │    │ • of Concerns   │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

---

## 7. DIAGRAMA DE GESTIÓN DE DEPENDENCIAS (MAVEN)

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                                    MAVEN                                        │
└─────────────────────────────────────────────────────────────────────────────────┘

┌─────────────────┐
│   pom.xml       │
│                 │
│ • Dependencies  │
│ • Plugins       │
│ • Properties    │
│ • Build config  │
└─────────────────┘
       │
       ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│ SPRING BOOT     │    │ SPRING DATA     │    │ SPRING SECURITY │
│ STARTER WEB     │    │ JPA             │    │                 │
│                 │    │                 │    │                 │
│ • Web MVC       │    │ • JPA           │    │ • Security      │
│ • Tomcat        │    │ • Hibernate     │    │ • Authentication│
│ • Jackson       │    │ • Repository    │    │ • Authorization │
└─────────────────┘    └─────────────────┘    └─────────────────┘

┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│ THYMELEAF       │    │ MYSQL CONNECTOR │    │ SPRING BOOT     │
│                 │    │                 │    │ DEVTOOLS        │
│ • Template      │    │ • Database      │    │                 │
│ • Engine        │    │ • Connection    │    │ • Hot reload    │
│ • Security      │    │ • Driver        │    │ • Development   │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

---

## 8. DIAGRAMA DE CONTROL DE VERSIONES (GIT)

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              GIT WORKFLOW                                       │
└─────────────────────────────────────────────────────────────────────────────────┘

┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   WORKING       │    │   STAGING       │    │   LOCAL         │
│   DIRECTORY     │    │   AREA          │    │   REPOSITORY    │
│                 │    │                 │    │                 │
│ • Modified files│    │ • git add       │    │ • git commit    │
│ • New files     │    │ • Staged files  │    │ • Commits       │
│ • Deleted files │    │ • Ready to commit│   │ • History       │
└─────────────────┘    └─────────────────┘    └─────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              REMOTE REPOSITORY                                  │
│                              (GitHub)                                           │
├─────────────────────────────────────────────────────────────────────────────────┤
│  🌐 https://github.com/soog-Guillermo/proyectoIn.git                           │
│                                                                                 │
│  📝 COMMIT HISTORY:                                                             │
│  • eda6007 - ultimos cambios aplicados para administrador                      │
│  • 7e2cb2b - se arreglaron los errores en admin/bienvenida                     │
│  • c685c7d - arreglando algunos errores en AdminController                     │
│  • 7129243 - proyecto con modificaciones simples                               │
│  • 1ac085c - se modificaron funcionalidades                                    │
│  • 3bba2b3 - Merge branch 'dd'                                                 │
│  • 64a33f9 - se han agregado nuevos html                                       │
│  • 524d2aa - se ha agregado el admin_descuento y admin_usuarios                │
│  • 9b1819e - se ha agregado el modo admin                                      │
│  • af1ad54 - se ha mejorado la pasarela de pago                                │
└─────────────────────────────────────────────────────────────────────────────────┘
```

---

## 9. DIAGRAMA DE FUNCIONALIDAD DE EMAIL (PROPUESTO)

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              EMAIL FUNCTIONALITY                                │
└─────────────────────────────────────────────────────────────────────────────────┘

┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   USER ACTION   │    │   EMAIL         │    │   EMAIL         │
│                 │    │   SERVICE       │    │   SERVER        │
│ • Completes     │    │                 │    │                 │
│   purchase      │    │ • Creates       │    │ • SMTP Server   │
│ • Triggers      │    │   message       │    │ • Authentication│
│   confirmation  │    │ • Sends email   │    │ • Delivery      │
└─────────────────┘    └─────────────────┘    └─────────────────┘
       │                       │                       │
       ▼                       ▼                       ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   CONTROLLER    │    │   JAVA MAIL     │    │   USER INBOX    │
│                 │    │   API           │    │                 │
│ • Calls         │    │                 │    │ • Receives      │
│   EmailService  │    │ • SimpleMailMessage│ • Confirmation   │
│ • Passes data   │    │ • MimeMessage   │    │ • Order details │
└─────────────────┘    └─────────────────┘    └─────────────────┘

┌─────────────────────────────────────────────────────────────────────────────────┐
│                              EMAIL TEMPLATES                                    │
├─────────────────────────────────────────────────────────────────────────────────┤
│  📧 EMAIL TYPES                                                                │
│  ┌─────────────────┐  ┌─────────────────┐  ┌─────────────────┐  ┌─────────────────┐
│  │ ORDER           │  │ PASSWORD        │  │ WELCOME         │  │ NOTIFICATION    │
│  │ CONFIRMATION    │  │ RESET           │  │ EMAIL           │  │ EMAIL           │
│  │                 │  │                 │  │                 │  │                 │
│  │ • Order number  │  │ • Reset link    │  │ • Welcome       │  │ • System        │
│  │ • Total amount  │  │ • Expiration    │  │   message       │  │   updates       │
│  │ • Product list  │  │ • Security      │  │ • Account info  │  │ • Maintenance   │
│  │ • Delivery info │  │   instructions  │  │ • Next steps    │  │   alerts        │
│  └─────────────────┘  └─────────────────┘  └─────────────────┘  └─────────────────┘
└─────────────────────────────────────────────────────────────────────────────────┘
```

---

## 10. DIAGRAMA DE PRINCIPIOS SOLID

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              PRINCIPIOS SOLID                                   │
└─────────────────────────────────────────────────────────────────────────────────┘

┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   S - SINGLE    │    │   O - OPEN/     │    │   L - LISKOV    │
│   RESPONSIBILITY│    │   CLOSED        │    │   SUBSTITUTION  │
│                 │    │                 │    │                 │
│ • One class,    │    │ • Open for      │    │ • Subtypes      │
│   one reason    │    │   extension     │    │   replaceable   │
│ • Clear purpose │    │ • Closed for    │    │ • Interface     │
│ • Easy to test  │    │   modification  │    │   compliance    │
└─────────────────┘    └─────────────────┘    └─────────────────┘

┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   I - INTERFACE │    │   D - DEPENDENCY│    │   IMPLEMENTATION│
│   SEGREGATION   │    │   INVERSION     │    │   IN PROJECT    │
│                 │    │                 │    │                 │
│ • Small,        │    │ • Depend on     │    │ • Service       │
│   focused       │    │   abstractions  │    │   interfaces    │
│   interfaces    │    │ • Not concrete  │    │ • Repository    │
│ • No forced     │    │   classes       │    │   pattern       │
│   methods       │    │ • IoC Container │    │ • Dependency    │
└─────────────────┘    └─────────────────┘    └─────────────────┘
```

---

## 11. DIAGRAMA DE ESTRUCTURA DE PAQUETES

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              ESTRUCTURA DE PAQUETES                             │
└─────────────────────────────────────────────────────────────────────────────────┘

src/main/java/com/example/demo/
├── 📁 controlador/
│   ├── HomeController.java
│   ├── LoginController.java
│   ├── RegistroController.java
│   ├── PagoController.java
│   ├── ProductoController.java
│   ├── CarritoController.java
│   ├── AdminController.java
│   ├── AdminProductoController.java
│   ├── AdminUsuarioController.java
│   ├── AdminVentasController.java
│   ├── AdminDescuentoController.java
│   ├── PagoRestController.java
│   └── CarritoRestController.java
│
├── 📁 servicio/
│   ├── UsuarioService.java (Interface)
│   ├── UsuarioServiceImpl.java
│   ├── ProductoService.java (Interface)
│   ├── ProductoServiceImpl.java
│   ├── PagoService.java (Interface)
│   ├── PagoServiceImpl.java
│   ├── CarritoService.java (Interface)
│   ├── CarritoServiceImpl.java
│   └── PasarelaPagoService.java
│
├── 📁 repositorio/
│   ├── UsuarioRepository.java
│   ├── ProductoRepository.java
│   ├── PagoRepository.java
│   ├── DetalleVentaRepository.java
│   └── CarritoRepository.java
│
├── 📁 modelo/
│   ├── Usuario.java
│   ├── Producto.java
│   ├── Pago.java
│   ├── DetalleVenta.java
│   └── Carrito.java
│
├── 📁 configuracion/
│   ├── SecurityConfig.java
│   └── PasarelaPagoConfig.java
│
└── DemoApplication.java
```

---

## 12. DIAGRAMA DE FLUJO DE USUARIO

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                              FLUJO DE USUARIO                                   │
└─────────────────────────────────────────────────────────────────────────────────┘

┌─────────────┐    ┌─────────────┐    ┌─────────────┐    ┌─────────────┐
│   VISITA    │───▶│   REGISTRO  │───▶│   LOGIN     │───▶│   BROWSE    │
│   SITE      │    │             │    │             │    │  PRODUCTS   │
│             │    │ • Create    │    │ • Authenticate│  │             │
│ • Home page │    │   account   │    │ • Validate  │    │ • View catalog│
└─────────────┘    └─────────────┘    └─────────────┘    └─────────────┘
                                                               │
                                                               ▼
┌─────────────┐    ┌─────────────┐    ┌─────────────┐    ┌─────────────┐
│   CONFIRM   │◀───│   PAYMENT   │◀───│   CHECKOUT  │◀───│   ADD TO    │
│   ORDER     │    │             │    │             │    │   CART      │
│             │    │ • Process   │    │ • Review    │    │             │
│ • Email     │    │   payment   │    │ • Confirm   │    │ • Add items │
│ • Receipt   │    │ • Validate  │    │ • Proceed   │    │ • Update    │
└─────────────┘    └─────────────┘    └─────────────┘    └─────────────┘
```

---

**Nota**: Estos diagramas representan la arquitectura actual del proyecto PlazaChina y pueden ser utilizados en presentaciones académicas o documentación técnica. Los diagramas están diseñados para ser claros y comprensibles, mostrando la estructura y flujos del sistema de manera visual. 