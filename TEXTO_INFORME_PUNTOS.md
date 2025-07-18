# TEXTO PARA INFORME - PUNTOS SOLICITADOS

## 1. ARQUITECTURA DE SOFTWARE: DAO, MVC, INYECCIÓN DE DEPENDENCIA, SOLID

### Patrón DAO (Data Access Object)
El proyecto implementa el patrón DAO a través de repositorios de Spring Data JPA. Cada entidad tiene su repositorio correspondiente que encapsula toda la lógica de acceso a datos. Los repositorios extienden de JpaRepository, proporcionando métodos CRUD básicos y permitiendo la definición de métodos personalizados. Esta implementación separa completamente la lógica de negocio de la lógica de acceso a datos, facilitando el mantenimiento y las pruebas.

### Patrón MVC (Model-View-Controller)
La aplicación sigue estrictamente el patrón MVC. El Modelo está representado por las entidades JPA (Usuario, Producto, Pago, etc.) que definen la estructura de datos. Los Controladores manejan las peticiones HTTP y coordinan entre la vista y el modelo. Las Vistas están implementadas con templates Thymeleaf que renderizan la interfaz de usuario. Esta separación permite una clara organización del código y facilita el desarrollo en equipo.

### Inyección de Dependencias
Spring Framework proporciona el contenedor IoC que gestiona automáticamente las dependencias. Se utiliza la anotación @Autowired para inyectar servicios en controladores y repositorios en servicios. También se configuran beans personalizados con @Bean en clases de configuración. Esta implementación reduce el acoplamiento entre componentes y facilita las pruebas unitarias.

### Principios SOLID
- **S (Single Responsibility)**: Cada clase tiene una única responsabilidad bien definida.
- **O (Open/Closed)**: El código está abierto para extensión pero cerrado para modificación.
- **L (Liskov Substitution)**: Las implementaciones pueden sustituir a las interfaces sin afectar el comportamiento.
- **I (Interface Segregation)**: Se definen interfaces específicas para cada funcionalidad.
- **D (Dependency Inversion)**: Los componentes dependen de abstracciones, no de implementaciones concretas.

## 2. USO DE MAVEN Y PATRONES DE DISEÑO

### Maven
Maven se utiliza para la gestión de dependencias y el ciclo de vida del proyecto. El archivo pom.xml define todas las dependencias necesarias como Spring Boot Starters, MySQL Connector, y Spring Security. Maven automatiza la compilación, pruebas y empaquetado del proyecto, asegurando consistencia en el entorno de desarrollo.

### Patrones de Diseño
- **Singleton**: Spring gestiona los beans como singletons por defecto.
- **Factory**: El contenedor IoC de Spring actúa como factory para crear y gestionar beans.
- **Strategy**: Se implementa para diferentes métodos de pago (Yape, Plin, PayPal).
- **Observer**: Spring Security implementa este patrón para eventos de autenticación.
- **Repository**: Encapsula la lógica de acceso a datos.

## 3. SEMINARIO DE USO DE CONTROL DE VERSIONES CON GIT Y GITHUB

### Git
Git se utiliza para el control de versiones del proyecto. Cada cambio significativo se registra en commits descriptivos que documentan las modificaciones realizadas. Se utilizan ramas para desarrollar nuevas funcionalidades y luego se integran a la rama principal mediante merge.

### GitHub
El repositorio remoto está alojado en GitHub, permitiendo colaboración y respaldo del código. El historial de commits muestra la evolución del proyecto desde la implementación básica hasta las funcionalidades avanzadas de administración. GitHub facilita el seguimiento de cambios y la gestión de versiones.

## 4. CÓDIGO E INTERFACES QUE PERMITAN EL ENVÍO Y RECEPCIÓN DE EMAILS EN JAVA USANDO MAIL API CON MAVEN

### Implementación Propuesta
Para implementar la funcionalidad de email se requiere agregar la dependencia spring-boot-starter-mail en el pom.xml. Se debe crear una clase de configuración EmailConfig que configure JavaMailSender con los parámetros del servidor SMTP. El EmailService implementará métodos para enviar emails de confirmación de pedidos, notificaciones y mensajes del sistema.

### Funcionalidades de Email
- Envío de confirmaciones de pedido con detalles de compra
- Notificaciones de cambio de estado de pedidos
- Emails de bienvenida para nuevos usuarios
- Alertas del sistema para administradores

### Integración
El EmailService se integrará en los controladores de pago y usuario para enviar automáticamente las notificaciones correspondientes cuando se realicen acciones específicas como completar una compra o registrar un nuevo usuario. 