# CH15Gen

Repositorio de ejercicios, prácticas y proyectos desarrollados durante el **Bootcamp de Desarrollo de Software de Generation Colombia**.

El contenido está organizado por etapas de aprendizaje y cubre fundamentos de JavaScript, programación en Java, desarrollo de interfaces web, pruebas automatizadas y construcción de una API REST con Spring Boot y PostgreSQL.

## Índice

- [Tecnologías](#tecnologías)
- [Estructura del repositorio](#estructura-del-repositorio)
- [Fundamentos de JavaScript](#fundamentos-de-javascript)
- [Java básico](#java-básico)
- [Desarrollo web con JavaScript](#desarrollo-web-con-javascript)
- [API REST con Spring Boot](#api-rest-con-spring-boot)
- [Requisitos generales](#requisitos-generales)
- [Cómo empezar](#cómo-empezar)
- [Pruebas](#pruebas)
- [Arquitectura del proyecto web café-origen](#arquitectura-del-proyecto-web-café-origen)
- [Arquitectura de la API](#arquitectura-de-la-api)
- [Estado del proyecto](#estado-del-proyecto)

## Tecnologías

| Tecnología | Uso |
|---|---|
| JavaScript | Fundamentos del lenguaje, lógica de negocio, DOM y almacenamiento del navegador |
| HTML5 | Estructura de las aplicaciones web |
| CSS3 | Estilos y diseño responsivo |
| Bootstrap | Maquetación y componentes visuales |
| Node.js | Ejecución de JavaScript y entorno de pruebas |
| Jest | Pruebas unitarias |
| Java 17 | Ejercicios de sintaxis, POO y colecciones |
| Spring Boot 4 | Construcción de la API REST |
| Spring Data JPA | Persistencia de entidades |
| PostgreSQL | Base de datos relacional |
| Maven | Compilación y gestión de dependencias Java |

## Estructura del repositorio

```text
CH15Gen/
├── FundamentosJavaScript/
├── Java-Basico/
│   └── src/src/
├── JavaScriptWeb-1/
│   ├── interactuandoConHtml/
│   ├── cafe-origen/
│   ├── cafe-origen-bootstrap/
│   ├── LocalStorage/
│   └── Testing/
└── JavaWeb-api/
    └── cafe-origen-api/
```

Cada carpeta representa una etapa o práctica distinta. Los ejercicios están pensados para ejecutarse de forma independiente y no dependen de un único punto de entrada global.

## Fundamentos de JavaScript

La carpeta `FundamentosJavaScript` contiene ejercicios prácticos organizados por concepto.

### Temario incluido

| Carpeta | Contenido |
|---|---|
| `class1HelloWord` | Primer script y salida en consola |
| `Class2codeaToy` | Variables, tipos de datos, ejercicios de saludo y carnet |
| `Class3Variables` | Variables, inventarios, jugadores y una actividad con preguntas |
| `ControlFlow` | Condicionales, comparaciones, ciclos `for` y `while`, FizzBuzz y números pares e impares |
| `EstructuraDeDatos` | Alcance de variables, catálogos y filtros |
| `Funciones` | Declaración, uso y composición de funciones |
| `Poo` | Constructores, objetos, métodos, operaciones y uso de `this` |
| `Herencia` | Ejemplos de cuentas bancarias y relaciones entre clases |
| `Modulos` | Organización con CommonJS y ES Modules |
| `Apis` | Consumo y ejercicio de datos obtenidos desde APIs, incluyendo ejemplos relacionados con Simpsons y clima |

### Módulos JavaScript

La sección `Modulos` incluye dos sistemas de archivos separados:

- `comonJs`: módulos cargados con `require` y `module.exports`.
- `modules`: módulos cargados con sintaxis ES Module mediante `import` y `export`.

El ejemplo de módulos desarrolla una simulación bancaria con cuentas, ahorros, utilidades y operaciones compartidas.

### Ejecución de ejercicios

Los ejercicios que no utilizan el DOM se pueden ejecutar desde Node.js:

```bash
node FundamentosJavaScript/ControlFlow/FizzBuuz.js
node FundamentosJavaScript/Poo/molde.js
```

Para ejecutar los ejemplos con módulos ES, entra en la carpeta correspondiente:

```bash
cd FundamentosJavaScript/Modulos/modules
node index.js
```

## Java básico

La carpeta `Java-Basico` contiene ejercicios progresivos escritos en Java. Cada paquete representa una actividad de clase o una etapa del temario.

### Temario incluido

| Paquete | Tema |
|---|---|
| `cj4_HelloWord` | Entrada, salida y primeros programas |
| `cj6_Variables_tipos_datos` | Variables, tipos de datos y guía de envío |
| `cj7_Casteo` | Conversión de tipos, cotizador y reporte anual |
| `cj8_Control_Flow` | Condicionales, ciclos y liquidador de envíos |
| `colecciones` | Uso de listas, duraciones, pedidos y una tienda de ejemplo |
| `mj1_metodos` | Métodos, división y ejercicios de un restaurante |
| `mj2Poo` | Clases, objetos, productos y despachos |
| `mj4_herencia` | Herencia, membresías y polimorfismo de métodos de pago |
| `mj5_Interfaces` | Interfaces, empleados, contratistas, facturas y pagos |
| `ejemploCarro` | Ejemplo práctico de modelado con una clase `Carro` |

### Conceptos de POO representados

- Encapsulación mediante atributos y métodos.
- Constructores y creación de objetos.
- Herencia de clases base y especializadas.
- Polimorfismo con métodos de pago.
- Implementación de interfaces.
- Clases relacionadas entre sí.
- Uso de colecciones para administrar múltiples registros.

### Ejecución

No hay un archivo de compilación Maven en `Java-Basico`. Los ejemplos pueden abrirse como proyecto o carpeta fuente desde IntelliJ IDEA, Eclipse o VS Code.

Desde IntelliJ IDEA, Eclipse o VS Code:

1. Seleccionar `Java-Basico/src` como carpeta fuente.
2. Abrir la clase que tenga un método `main`.
3. Ejecutar la clase desde el IDE.

También es posible compilar una clase individual desde una terminal, si sus dependencias son locales:

```bash
cd Java-Basico/src
javac src/cj4_HelloWord/Main.java
java cj4_HelloWord.Main
```

## Desarrollo web con JavaScript

La carpeta `JavaScriptWeb-1` contiene prácticas que combinan HTML, CSS y JavaScript para manipular el navegador y gestionar estado.

### `interactuandoConHtml`

Ejemplo básico de integración entre JavaScript y una página HTML.

Incluye:

- Manipulación de elementos.
- Gestión de eventos.
- Modificación dinámica del DOM.
- Estilos asociados a la interacción.

### `cafe-origen`

Aplicación web para una tienda de café. Permite mostrar productos, administrar un pedido y conservar información del usuario.

Funcionalidades:

- Mostrar el estado abierto o cerrado según la hora.
- Listar productos y precios.
- Agregar productos al pedido.
- Aumentar o reducir cantidades.
- Eliminar líneas del pedido.
- Vaciar el pedido.
- Calcular el total.
- Marcar productos como favoritos.
- Filtrar entre todos los productos y favoritos.
- Confirmar un pedido.
- Guardar el último pedido.
- Repetir el último pedido.
- Guardar datos con `localStorage`.
- Guardar la vista actual con `sessionStorage`.

### `cafe-origen-bootstrap`

Versión de la interfaz de Café Origen creada con Bootstrap.

Sirve como práctica de:

- Uso de clases del framework.
- Organización visual.
- Componentes responsivos.
- Separación entre estructura HTML y estilos personalizados.

### `LocalStorage`

Ejemplo centrado en persistencia en el navegador.

Incluye:

- Lectura de datos almacenados.
- Escritura de valores mediante `localStorage`.
- Conversión entre objetos y JSON.
- Recuperación de estado después de una recarga.
- Manejo básico de datos corruptos o inexistentes.

### `Testing`

Ejemplo de pruebas unitarias de la lógica del negocio con Jest.

El proyecto contiene:

- `app.js`: interfaz y lógica de presentación.
- `negocio.js`: funciones independientes del negocio.
- `negocio.test.js`: pruebas unitarias.
- `package.json` y `package-lock.json`: dependencias y scripts.

Las pruebas cubren horario de atención, formato de precios, resumen y reconstrucción de pedidos, cálculo de totales y aplicación de descuentos.

### Ejecución de las aplicaciones web

No requieren compilación ni servidor. Puedes abrir el archivo `index.html` correspondiente desde el navegador.

Para trabajar con un servidor local, por ejemplo con la extensión Live Server de VS Code:

```text
JavaScriptWeb-1/cafe-origen/index.html
JavaScriptWeb-1/cafe-origen-bootstrap/index.html
JavaScriptWeb-1/LocalStorage/index.html
JavaScriptWeb-1/interactuandoConHtml/index.html
```

## API REST con Spring Boot

El proyecto `JavaWeb-api/cafe-origen-api` implementa una API REST para productos y categorías.

La aplicación utiliza Spring MVC, Spring Data JPA, PostgreSQL y documentación OpenAPI.

### Dependencias principales

- `spring-boot-starter-webmvc`
- `spring-boot-starter-data-jpa`
- `spring-boot-starter-webmvc-test`
- `spring-boot-devtools`
- `postgresql`
- `springdoc-openapi-starter-webmvc-ui`

### Requisitos

- Java 17
- Maven, incluido el Maven Wrapper del proyecto
- PostgreSQL

### Configuración de PostgreSQL

La configuración se encuentra en:

```text
src/main/resources/application.properties
```

Configura una base de datos PostgreSQL y ajusta las propiedades de conexión:

```properties
spring.application.name=cafe-origen-api
spring.datasource.url=jdbc:postgresql://localhost:5432/cafe_origen
spring.datasource.username=TU_USUARIO
spring.datasource.password=TU_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Para evitar almacenar credenciales locales en el repositorio, también puedes utilizar variables de entorno o un perfil específico de Spring.

### Ejecución

Linux o macOS:

```bash
cd JavaWeb-api/cafe-origen-api
./mvnw spring-boot:run
```

Windows:

```powershell
cd JavaWeb-api/cafe-origen-api
.\mvnw.cmd spring-boot:run
```

Alternativamente, si Maven está instalado globalmente:

```bash
cd JavaWeb-api/cafe-origen-api
mvn spring-boot:run
```

Por defecto, la API se inicia en:

```text
http://localhost:8080
```

### Endpoints de productos

| Método | Ruta | Respuesta o efecto |
|---|---|---|
| `GET` | `/api/productos` | Lista todos los productos |
| `GET` | `/api/productos/{id}` | Busca un producto por ID |
| `POST` | `/api/productos` | Crea un producto |
| `PUT` | `/api/productos/{id}` | Actualiza un producto existente |
| `DELETE` | `/api/productos/{id}` | Elimina un producto |

### Endpoints de categorías

| Método | Ruta | Respuesta |
|---|---|---|
| `GET` | `/api/categorias` | Lista todas las categorías |

### Ejemplo de producto

```json
{
  "nombre": "Capuchino de la casa",
  "descripcion": "Espresso de Huila con leche texturizada.",
  "precio": 8500,
  "categoriaId": 1
}
```

Los códigos HTTP utilizados incluyen respuestas `200`, `201`, `204`, `400` y `404`, según el resultado de cada operación.

### Documentación OpenAPI

Una vez iniciada la aplicación, la documentación Swagger puede encontrarse en la ruta configurada por Springdoc:

```text
http://localhost:8080/swagger-ui/index.html
```

## Requisitos generales

Instala las herramientas necesarias según el módulo que quieras utilizar.

### Para JavaScript

- Node.js
- npm

Verifica las instalaciones:

```bash
node --version
npm --version
```

### Para Java

- JDK 17
- IDE compatible con Java
- Maven para la API

Verifica la instalación:

```bash
java --version
javac -version
```

### Para PostgreSQL

- PostgreSQL ejecutándose en `localhost:5432`
- Base de datos `cafe_origen`
- Usuario con permisos para leer y modificar tablas

## Cómo empezar

1. Clona el repositorio:

```bash
git clone https://github.com/Andresflorezdev/CH15Gen.git
cd CH15Gen
```

2. Elige el módulo que quieras explorar.

3. Para JavaScript básico:

```bash
cd FundamentosJavaScript
node ControlFlow/FizzBuuz.js
```

4. Para las aplicaciones web:

```text
Abre el index.html correspondiente desde JavaScriptWeb-1.
```

5. Para ejecutar las pruebas:

```bash
cd JavaScriptWeb-1/Testing
npm install
npm test
```

6. Para iniciar la API:

```bash
cd JavaWeb-api/cafe-origen-api
./mvnw spring-boot:run
```

## Pruebas

### Pruebas JavaScript

Las pruebas del proyecto `Testing` utilizan Jest y pueden ejecutarse con:

```bash
cd JavaScriptWeb-1/Testing
npm install
npm test
```

Casos cubiertos:

- Horario de apertura y cierre.
- Formato de moneda colombiana.
- Resumen de pedidos.
- Cálculo de totales.
- Descuentos sobre umbral.
- Total final después de descuento.
- Pedidos vacíos.

### Pruebas Spring Boot

El módulo API incluye una clase de aplicación de prueba:

```text
src/test/java/com/cafeorigen/cafe_origen_api/
```

Ejecuta todas las pruebas con Maven:

```bash
cd JavaWeb-api/cafe-origen-api
./mvnw test
```

## Arquitectura del proyecto web café-origen

La aplicación separa conceptualmente cuatro partes:

1. **Datos del negocio**
   - Catálogo de productos.
   - Horario de atención.
   - Estado en memoria.

2. **Estado de la sesión**
   - Pedido actual.
   - Favoritos.
   - Vista seleccionada.
   - Nombre del cliente.
   - Último pedido confirmado.

3. **Persistencia**
   - `localStorage` para información persistente.
   - `sessionStorage` para la vista de la sesión.

4. **Presentación**
   - Renderizado del catálogo.
   - Renderizado del pedido.
   - Actualización de contadores y totales.
   - Gestión de eventos del usuario.

Las funciones de negocio pueden mantenerse separadas de la interfaz, como ocurre en el módulo `Testing`, lo que facilita las pruebas unitarias.

## Arquitectura de la API

La API sigue una división por responsabilidades basada en el patrón de capas:

```text
Controller
    └── recibe solicitudes HTTP y devuelve respuestas

Service
    └── contiene la lógica de negocio

Repository
    └── administra el acceso a datos

Model / Entity
    └── representa las entidades persistidas

DTO
    └── controla los datos de entrada y salida
```

Ejemplo de flujo:

```text
Cliente
  -> ProductoController
  -> ProductoService
  -> ProductoRepository
  -> PostgreSQL
  -> ProductoResponse
  -> Cliente
```

### Clases principales

- `CafeOrigenApiApplication`: punto de entrada de Spring Boot.
- `ProductoController`: operaciones HTTP de productos.
- `CategoriaController`: consulta de categorías.
- `ProductoService`: lógica de creación, búsqueda, actualización y eliminación.
- `Producto`, `Categoria`: entidades JPA.
- `ProductoRequest`: datos recibidos al crear o actualizar.
- `ProductoResponse`, `CategoriaResponse`: datos devueltos al cliente.
- `ProductoRepository`, `CategoriaRepository`: acceso a datos.

## Estado del proyecto

Este repositorio contiene ejercicios en evolución y prácticas independientes. Algunas áreas están completas como demostraciones, mientras que otras pueden seguir desarrollándose.

Actualmente incluye:

- Ejercicios funcionales de JavaScript.
- Ejercicios organizados por temas en Java.
- Interfaz web de Café Origen.
- Persistencia con almacenamiento del navegador.
- Pruebas unitarias con Jest.
- API REST de productos y categorías.
- Integración preparada para PostgreSQL.
- Documentación OpenAPI mediante Springdoc.

## Contribución

Para conservar el enfoque educativo del repositorio:

1. Crea una rama desde `main`.
2. Mantén los ejercicios organizados por carpeta y tema.
3. Usa nombres descriptivos para clases, métodos y archivos.
4. Añade pruebas cuando modifiques lógica de negocio.
5. Evita incluir contraseñas o credenciales reales.
6. Incluye una descripción breve del ejercicio agregado.
