# Sistema de Proyectos - Uso de Embeddables en JPA

## 📌 Descripción

Este proyecto implementa un modelo básico de gestión de proyectos utilizando **Spring Boot** y **JPA (Hibernate)**.

El objetivo principal es demostrar el uso de **objetos embebidos (`@Embeddable`)** para modelar información relacionada sin necesidad de crear tablas adicionales en la base de datos.

---

## 🧱 Estructura del Modelo

### 🔹 Clase Base (`BaseEntity`)

```java
@MappedSuperclass
public abstract class BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaCreacion = LocalDateTime.now();
}
```

---

### 🔹 Entidad `Proyecto`

```java
@Entity
@Table(name = "proyectos")
public class Proyecto extends BaseEntity {

    @Embedded
    private ContactoCliente contactoCliente;

    @Enumerated(EnumType.STRING)
    private EstadoProyecto estadoProyecto;

    @Enumerated(EnumType.STRING)
    private Prioridad prioridad;
}
```

---

### 🔹 Objeto Embebido `ContactoCliente`

```java
@Embeddable
public class ContactoCliente {

    private String nombreRepresentante;
    private String emailContacto;
    private String telefono;
}
```

---

## 🧠 Uso de Embeddables

* `@Embeddable`: define una clase reutilizable sin identidad propia
* `@Embedded`: inserta sus campos dentro de otra entidad

👉 No se crea una tabla adicional
👉 Los datos se almacenan en la misma tabla (`proyectos`)

---

## 🗄️ Base de Datos

El sistema utiliza **PostgreSQL** como base de datos.

La base de datos está alojada en un servicio gestionado (Prisma), pero el acceso se realiza directamente mediante **JPA/Hibernate**, sin usar Prisma ORM.

---

## 🔌 Configuración de Conexión

La conexión a la base de datos se maneja mediante variables de entorno definidas en un archivo `.env`:

```properties
DB_URL=jdbc:postgresql://...
DB_USERNAME=...
DB_PASSWORD=...
```

Estas variables son cargadas en la aplicación mediante:

```properties
spring.config.import=optional:file:.env[.properties]
```

---

## ⚙️ Configuración JPA

```properties
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

## 🚀 Ejecución del Proyecto

```bash
mvn spring-boot:run
```

O con Maven Wrapper:

```bash
./mvnw spring-boot:run
```

---

## ⚠️ Consideraciones

* `ContactoCliente` no es una entidad independiente
* No se pueden hacer consultas directas sobre el embebido
* Los enums se almacenan como texto (`EnumType.STRING`)
* `fechaCreacion` se asigna al instanciar el objeto
* El archivo `.env` está excluido del repositorio por seguridad

---

## 🎯 Conclusión

El uso de `@Embeddable` permite modelar relaciones de composición de forma simple y eficiente, evitando complejidad innecesaria en la base de datos.
