## Descripción del Proyecto
**Literalura** es un catálogo de libros que interactúa con la API de **Gutendex** para buscar libros y almacenarlos en una base de datos relacional. El proyecto se enfoca en el consumo de APIs, persistencia de datos con Spring Data JPA y validación de reglas de negocio en Java.

## Funcionalidades del proyecto

- `Búsqueda por Título`: Realiza consultas en tiempo real a la API externa para obtener detalles de libros (título, autor, idiomas, descargas).
- `Persistencia Inteligente`: Almacena libros y autores en PostgreSQL, evitando automáticamente la duplicidad de registros.
- `Gestión de Autores`: Permite listar todos los autores registrados con sus respectivas fechas de nacimiento y fallecimiento.
- `Filtro Histórico`: Capacidad de listar autores que se encontraban vivos en un año específico ingresado por el usuario.
- `Filtro por Idioma`: Clasifica y muestra los libros registrados según su código de idioma (es, en, fr, pt).
- `Estadísticas`: Muestra el conteo de descargas acumuladas de los libros buscados.

## Tecnologías utilizadas

* **Java 17**: Lenguaje principal de desarrollo.
* **Spring Boot**: Framework para la configuración y ejecución de la aplicación.
* **Spring Data JPA**: Para el mapeo objeto-relacional (ORM).
* **PostgreSQL**: Sistema de gestión de base de datos relacional.
* **Jackson**: Librería para el parseo de datos JSON a objetos Java (Records).
* **Maven**: Gestor de dependencias y construcción del proyecto.

## Acceso al proyecto

### Pre-requisitos
* Tener instalado el **JDK 17** o superior.
* Tener instalado y configurado **PostgreSQL**.
* Un IDE de preferencia (IntelliJ IDEA recomendado).

### Configurar la base de datos:
* Crea una base de datos en tu servidor de Postgres.

### Configurar variables de entorno:
* En tu archivo src/main/resources/application.properties, asegúrate de configurar tus credenciales:
  - spring.datasource.url=jdbc:postgresql://localhost:#numero_puerto/tu_database
  - spring.datasource.username=tu_usuario
  - spring.datasource.password=tu_contraseña

### Correr la aplicación:
* Ejecuta la clase LiteraluraApplication.java desde tu IDE o usa Maven:
    - mvn spring-boot:run