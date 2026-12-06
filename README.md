# CH15Gen

Repositorio de ejercicios, prácticas y proyectos desarrollados durante el **Bootcamp de Desarrollo de Software de Generation Colombia**.

El contenido está organizado por etapas de aprendizaje y cubre fundamentos de JavaScript, programación en Java, desarrollo de interfaces web, pruebas automatizadas y dos APIs REST independientes con Spring Boot y PostgreSQL.

## Índice

- [Tecnologías](#tecnologías)
- [Estructura del repositorio](#estructura-del-repositorio)
- [Fundamentos de JavaScript](#fundamentos-de-javascript)
- [Java básico](#java-básico)
- [Desarrollo web con JavaScript](#desarrollo-web-con-javascript)
- [APIs REST con Spring Boot](#apis-rest-con-spring-boot)
- [Requisitos generales](#requisitos-generales)
- [Cómo empezar](#cómo-empezar)
- [Pruebas](#pruebas)
- [Arquitectura del proyecto web café-origen](#arquitectura-del-proyecto-web-café-origen)
- [Arquitectura de las APIs](#arquitectura-de-las-apis)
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
| Spring Boot 4 | Construcción de las APIs REST |
| Spring Data JPA | Persistencia de entidades |
| PostgreSQL | Base de datos relacional |
| Maven | Compilación y gestión de dependencias Java |
| Spring Security y JWT | Autenticación y autorización de la API de Boletería Central |
| Springdoc OpenAPI | Documentación interactiva de las APIs |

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
├── backend/
│   └── boleteria-api-base/
│       └── API REST de eventos, usuarios y boletas
└── JavaWeb-api/
    └── cafe-origen-api/
        └── API REST de productos y categorías de Café Origen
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

## APIs REST con Spring Boot

El repositorio contiene dos APIs independientes. Ambas usan Java 17, Spring Boot, Spring Data JPA, PostgreSQL, Maven Wrapper y Springdoc OpenAPI. Cada una debe configurarse y ejecutarse desde su propia carpeta; por defecto ambas usan el puerto `8080`, así que ejecútalas por separado o asigna un puerto distinto a una de ellas.

### Café Origen: productos y categorías

`JavaWeb-api/cafe-origen-api` expone operaciones CRUD para productos y consulta de categorías.

#### Configuración y ejecución

Requiere JDK 17 y PostgreSQL. Crea la base de datos `cafe_origen` y revisa la conexión en `src/main/resources/application.properties`. Configura allí las credenciales locales; no publiques contraseñas reales.

Desde la raíz del repositorio:

```powershell
cd JavaWeb-api/cafe-origen-api
.\mvnw.cmd spring-boot:run
```

En Linux o macOS:

```bash
cd JavaWeb-api/cafe-origen-api
./mvnw spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

#### Endpoints

| Método | Ruta | Descripción |
|---|---|---|
| `GET` | `/api/productos` | Lista los productos |
| `GET` | `/api/productos/{id}` | Consulta un producto |
| `POST` | `/api/productos` | Crea un producto asociado a una categoría existente |
| `PUT` | `/api/productos/{id}` | Actualiza un producto y su categoría |
| `DELETE` | `/api/productos/{id}` | Elimina un producto |
| `GET` | `/api/categorias` | Lista las categorías |

Ejemplo de cuerpo para crear o actualizar un producto:

```json
{
  "nombre": "Capuchino de la casa",
  "descripcion": "Espresso con leche texturizada.",
  "precio": 8500,
  "categoriaId": 1
}
```

El nombre es obligatorio y admite hasta 60 caracteres; el precio debe ser mayor que cero y la categoría debe existir. Las categorías solo tienen endpoint de consulta en la implementación actual. Swagger está disponible en `http://localhost:8080/swagger-ui/index.html`.

### Boletería Central: eventos y boletas

`backend/boleteria-api-base` permite consultar y administrar eventos, comprar y validar boletas, y registrar e iniciar sesión con cuentas de usuario. Usa JWT y roles para proteger las operaciones.

#### Configuración y ejecución

Requiere JDK 17 y PostgreSQL. Crea la base de datos `boleteria` y configura la conexión y el secreto JWT en `src/main/resources/application.properties`. Usa un secreto propio y seguro para el entorno local; no reutilices ni publiques secretos de desarrollo.

Desde la raíz del repositorio:

```powershell
cd backend/boleteria-api-base
.\mvnw.cmd spring-boot:run
```

En Linux o macOS:

```bash
cd backend/boleteria-api-base
./mvnw spring-boot:run
```

La API queda disponible en `http://localhost:8080`; Swagger está en `http://localhost:8080/swagger-ui/index.html`.

#### Endpoints y acceso

| Método | Ruta | Acceso |
|---|---|---|
| `POST` | `/api/auth/registro` | Público; crea cuentas con rol `CLIENTE` |
| `POST` | `/api/auth/login` | Público; devuelve un JWT |
| `GET` | `/api/usuarios/yo` | Requiere autenticación |
| `GET` | `/api/eventos` y `/api/eventos/{id}` | Público |
| `POST`, `PUT`, `DELETE` | `/api/eventos` y `/api/eventos/{id}` | Rol `ADMIN` |
| `POST` | `/api/boletas` | Requiere autenticación; compra para el usuario del token |
| `GET` | `/api/boletas/mias` | Requiere autenticación; consulta las boletas del usuario |
| `POST` | `/api/boletas/{codigo}/validar` | Rol `TAQUILLA` o `ADMIN` |

Para acceder a las rutas protegidas, inicia sesión y envía el token en la cabecera `Authorization: Bearer <token>`. El registro público asigna el rol `CLIENTE`; la API no expone un endpoint para asignar roles administrativos.

#### Reglas principales

- Los eventos deben tener una fecha futura y un aforo positivo.
- No se venden más boletas que el aforo; las boletas compradas no permiten eliminar el evento ni reducir el aforo por debajo de las ventas.
- Cada boleta tiene un código único y solo puede validarse una vez.
- Las contraseñas de las cuentas se almacenan con BCrypt.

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
- Maven Wrapper incluido en cada proyecto de API; no es necesario instalar Maven globalmente

Verifica la instalación:

```bash
java --version
javac -version
```

### Para PostgreSQL

- PostgreSQL ejecutándose en `localhost:5432`
- Crea `cafe_origen` para la API de Café Origen o `boleteria` para Boletería Central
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

6. Elige una de las APIs para iniciarla (ambas usan por defecto el puerto `8080`):

```bash
cd JavaWeb-api/cafe-origen-api
./mvnw spring-boot:run
```

Para iniciar Boletería Central en su lugar:

```bash
cd backend/boleteria-api-base
./mvnw spring-boot:run
```

En Windows, desde la raíz del repositorio, usa `.\mvnw.cmd spring-boot:run` dentro de la carpeta de la API elegida.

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

### Pruebas de las APIs Spring Boot

Cada API incluye una prueba de contexto de la aplicación:

```text
JavaWeb-api/cafe-origen-api/src/test/java/com/cafeorigen/cafe_origen_api/
backend/boleteria-api-base/src/test/java/co/boleteriacentral/boleteria_api/
```

Desde la carpeta del proyecto que quieras probar, ejecuta:

```bash
./mvnw test
```

En Windows, usa `.\mvnw.cmd test`. Repite el comando dentro de la otra carpeta para ejecutar también sus pruebas.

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

## Arquitectura de las APIs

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

### Café Origen

El recorrido de una operación de productos es:

```text
Cliente
  -> ProductoController
  -> ProductoService
  -> ProductoRepository
  -> PostgreSQL
  -> ProductoResponse
  -> Cliente
```

`ProductoController` gestiona las operaciones HTTP, `ProductoService` contiene la lógica de productos y los repositorios JPA acceden a PostgreSQL. `CategoriaController` consulta categorías directamente mediante `CategoriaRepository`. Los DTO separan los datos de entrada y salida de las entidades.

### Boletería Central

La API también está organizada por capas y agrega autenticación JWT y autorización por roles:

```text
Cliente
  -> Controller
  -> Service
  -> Repository
  -> PostgreSQL
```

Las cuentas nuevas reciben el rol `CLIENTE`; las operaciones de administración de eventos requieren `ADMIN` y la validación de boletas requiere `TAQUILLA` o `ADMIN`. `SecurityConfig` protege las rutas y `TokenService` genera tokens con vencimiento.

## Estado del proyecto

Este repositorio contiene ejercicios en evolución y prácticas independientes. Algunas áreas están completas como demostraciones, mientras que otras pueden seguir desarrollándose.

Actualmente incluye:

- Ejercicios funcionales de JavaScript.
- Ejercicios organizados por temas en Java.
- Interfaz web de Café Origen.
- Persistencia con almacenamiento del navegador.
- Pruebas unitarias con Jest.
- API REST de Café Origen para productos y categorías.
- API REST de Boletería Central para usuarios, eventos y boletas.
- Persistencia PostgreSQL en ambos proyectos.
- Documentación OpenAPI con Springdoc en ambas APIs.
- Autenticación JWT y autorización por roles en Boletería Central.

## Contribución

Para conservar el enfoque educativo del repositorio:

1. Crea una rama desde `main`.
2. Mantén los ejercicios organizados por carpeta y tema.
3. Usa nombres descriptivos para clases, métodos y archivos.
4. Añade pruebas cuando modifiques lógica de negocio.
5. Evita incluir contraseñas o credenciales reales.
6. Incluye una descripción breve del ejercicio agregado.
