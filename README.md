# eMarketPro - Modulo CRUD

[![Java](https://img.shields.io/badge/Java-17-orange)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.9+-blue)](https://maven.apache.org/)
[![MySQL](https://img.shields.io/badge/MySQL-9.x-blue)](https://www.mysql.com/)

Modulo de software desarrollado en Java aplicando arquitectura **MVC** (Modelo-Vista-Controlador), conexion a base de datos mediante **JDBC** y operaciones **CRUD** completas sobre tres entidades relacionadas (Producto, Cliente, Venta).

> **Evidencia academica:** GA7-220501096-AA2-EV01 - Codificacion de modulos del software - SENA

---

## Equipo de desarrollo

| Integrante | Rol |
|---|---|
| Cristian Camilo Bravo Barrera | Desarrollador |
| Samuel Alejandro Castillo Reyes | Desarrollador |

**Equipo:** eMarketPro

---

## Tabla de contenidos

1. [Tecnologias](#tecnologias)
2. [Arquitectura](#arquitectura)
3. [Modelo de datos](#modelo-de-datos)
4. [Estructura del proyecto](#estructura-del-proyecto)
5. [Requisitos previos](#requisitos-previos)
6. [Instalacion y configuracion](#instalacion-y-configuracion)
7. [Ejecucion](#ejecucion)
8. [Funcionalidades CRUD](#funcionalidades-crud)
9. [Estandares de codificacion](#estandares-de-codificacion)
10. [Seguridad](#seguridad)

---

## Tecnologias

- **Lenguaje:** Java 17
- **Gestor de dependencias:** Apache Maven 3.9+
- **Base de datos:** MySQL 9.x
- **Conector JDBC:** mysql-connector-j 9.1.0
- **Pruebas:** JUnit 5
- **Control de versiones:** Git + GitHub

---

## Arquitectura

El proyecto sigue el patron **MVC** distribuido en cinco capas:

| Capa | Paquete | Responsabilidad |
|---|---|---|
| Modelo | `com.emarketpro.model` | Entidades del dominio (POJOs) |
| Repositorio | `com.emarketpro.repository` | Acceso a datos via JDBC |
| Servicio | `com.emarketpro.service` | Logica de negocio y validaciones |
| Controlador | `com.emarketpro.controller` | Orquestacion de casos de uso |
| Utilitario | `com.emarketpro.util` | Conexion a base de datos |

Flujo de una operacion: `Main -> Controller -> Service -> Repository -> ConexionDB -> MySQL`

---

## Modelo de datos

Tres entidades con relaciones mediante claves foraneas:

```
producto (1) <----- (N) venta (N) -----> (1) cliente
```

| Tabla | Atributos clave |
|---|---|
| `producto` | id_producto, nombre_articulo, precio_unitario, cantidad_stock, activo |
| `cliente` | id_cliente, nombre_cliente, correo, telefono, activo |
| `venta` | id_venta, id_cliente (FK), id_producto (FK), cantidad, total, fecha_venta, activo |

Todas las tablas implementan **borrado logico** mediante el campo `activo`.

---

## Estructura del proyecto

```
GA7-220501096-AA2-EV01/
|
|-- database/
|   `-- schema.sql
|
|-- emarketpro-crud/
|   |-- pom.xml
|   `-- src/
|       |-- main/
|       |   |-- java/com/emarketpro/
|       |   |   |-- Main.java
|       |   |   |-- controller/
|       |   |   |-- service/
|       |   |   |-- repository/
|       |   |   |-- model/
|       |   |   `-- util/
|       |   `-- resources/
|       |       |-- db.properties.example
|       |       `-- db.properties
|       `-- test/java/com/emarketpro/
|
|-- .gitignore
`-- README.md
```

---

## Requisitos previos

- Java 17 o superior
- Apache Maven 3.9 o superior
- MySQL 8.0 o superior (probado con MySQL 9.6)
- Git

Verificacion rapida:

```bash
java -version
mvn -version
mysql --version
git --version
```

---

## Instalacion y configuracion

### 1. Clonar el repositorio

```bash
git clone https://github.com/kmilo19/eMarketPro-AA2-EV01.git
cd eMarketPro-AA2-EV01
```

### 2. Crear la base de datos

```bash
mysql -u root -p < database/schema.sql
```

Esto crea la BD `emarketpro_db`, las tres tablas y datos de prueba.

### 3. Configurar credenciales

Copia la plantilla y ajusta los valores:

```bash
cd emarketpro-crud
cp src/main/resources/db.properties.example src/main/resources/db.properties
```

Edita `db.properties` con tu usuario y contrasena de MySQL:

```properties
db.url=jdbc:mysql://localhost:3306/emarketpro_db?useSSL=false&serverTimezone=America/Bogota&allowPublicKeyRetrieval=true
db.user=root
db.password=TU_PASSWORD
db.driver=com.mysql.cj.jdbc.Driver
```

> **Importante:** El archivo `db.properties` esta listado en `.gitignore` y NO se sube al repositorio.

### 4. Compilar el proyecto

```bash
mvn clean compile
```

---

## Ejecucion

Desde la carpeta `emarketpro-crud/`:

```bash
mvn exec:java
```

Esto ejecuta la clase `Main` que demuestra todas las operaciones CRUD sobre las tres entidades.

---

## Funcionalidades CRUD

Cada entidad implementa las cinco operaciones requeridas:

| Operacion | Metodo | SQL subyacente |
|---|---|---|
| **CREATE** | `registrarProducto(...)` | `INSERT INTO producto ...` |
| **READ all** | `consultarProductos()` | `SELECT ... WHERE activo = TRUE` |
| **READ by id** | `consultarProductoPorId(id)` | `SELECT ... WHERE id = ? AND activo = TRUE` |
| **UPDATE** | `modificarProducto(...)` | `UPDATE producto SET ... WHERE id = ?` |
| **DELETE logico** | `darDeBajaProducto(id)` | `UPDATE producto SET activo = FALSE WHERE id = ?` |

Las mismas operaciones aplican para `Cliente` y `Venta`.

---

## Estandares de codificacion

Se siguen las **Java Code Conventions**:

| Elemento | Convencion | Ejemplo |
|---|---|---|
| Paquetes | minusculas, dominio inverso | `com.emarketpro.model` |
| Clases | UpperCamelCase | `ProductoController` |
| Metodos | lowerCamelCase, inician con verbo | `insertarProducto()` |
| Variables | lowerCamelCase, descriptivas | `precioUnitario` |
| Constantes | UPPER_SNAKE_CASE | `ARCHIVO_PROPIEDADES` |

---

## Seguridad

Practicas de seguridad implementadas (alineadas con OWASP Top 10):

- **A03 - Injection:** Todas las consultas usan `PreparedStatement` con parametros, nunca concatenacion de strings.
- **A05 - Security Misconfiguration:** Las credenciales NO estan en el codigo fuente; se cargan desde `db.properties`, archivo excluido del repositorio.
- **Validaciones en capa de servicio:** Datos validados antes de tocar la BD (defensa en profundidad).
- **Constraints en BD:** `CHECK` constraints validan integridad a nivel de motor de base de datos.
- **Borrado logico:** Preserva el historial de datos en lugar de eliminacion fisica.

---

## Ramas del repositorio

| Rama | Proposito |
|---|---|
| `main` | Codigo estable y entregable final |
| `develop` | Integracion de nuevas funcionalidades |
| `feature/modulo-producto` | Desarrollo del CRUD de productos |
| `feature/modulo-cliente` | Desarrollo del CRUD de clientes |
| `feature/modulo-venta` | Desarrollo del CRUD de ventas |

---

## Licencia

Proyecto academico. Uso libre para fines educativos.