# Reto Técnico de Automatización Web – ParaBank

## Descripción

Proyecto de automatización desarrollado para la aplicación web ParaBank utilizando Java 17, Serenity BDD, Cucumber y el patrón Screenplay.

La solución automatiza los principales flujos de negocio de una aplicación de banca en línea, validando no solo el comportamiento funcional sino también las reglas de negocio y la consistencia matemática de los saldos después de cada operación.

Aplicación bajo prueba:
https://parabank.parasoft.com

---

## Objetivos Automatizados

### Escenario 1 – Registro de Cliente

- Registro de clientes con datos únicos generados dinámicamente.
- Captura y almacenamiento de:
    - Usuario
    - Contraseña
    - Número de cuenta inicial

### Escenario 2 – Apertura de Cuenta

- Consulta de saldo inicial.
- Creación de cuenta tipo SAVINGS.
- Validación matemática del movimiento de fondos entre cuentas.

### Escenario 3 – Transferencia de Fondos

- Captura de saldos origen y destino.
- Transferencia de monto configurable.
- Validación de saldos resultantes utilizando BigDecimal.

### Escenario 4 – Pago de Servicios (Bill Pay)

- Pago de servicio por monto definido.
- Validación del descuento realizado.
- Verificación de la transacción mediante Find Transactions.

### Escenario 5 – Caso Negativo

- Solicitud de préstamo con fondos insuficientes.
- Validación de rechazo y mensaje esperado.

---

## Stack Tecnológico

| Tecnología | Versión |
|-----------|----------|
| Java | 17+ |
| Selenium WebDriver | Serenity Managed |
| Serenity BDD | Última compatible |
| Cucumber | Última compatible |
| Screenplay Pattern | Serenity BDD |
| Maven | 3.9+ |
| JUnit | Según Serenity |
| Git | Control de versiones |

---

## Requisitos Previos

Antes de ejecutar el proyecto debe tener instalado:

### Java

```bash
java --version
```

Versión requerida:

```text
Java 17 o superior
```

### Maven

```bash
mvn --version
```

Versión recomendada:

```text
Maven 3.9+
```

### Git

```bash
git --version
```

### Navegador

- Google Chrome
- Microsoft Edge

---

## Instalación

### Clonar el repositorio

```bash
git clone https://github.com/usuario/parabank-automation.git
```

### Ingresar al proyecto

```bash
cd parabank-automation
```

### Descargar dependencias

```bash
mvn clean install -DskipTests
```

---

## Ejecución de Pruebas

### Ejecutar todos los escenarios

```bash
mvn clean verify
```

### Ejecutar por tag

Ejemplo:

```bash
mvn clean verify -Dcucumber.filter.tags="@registro"
```

o

```bash
mvn clean verify -Dcucumber.filter.tags="@transferencia"
```

---

## Generación de Reportes

Serenity genera automáticamente los reportes al finalizar la ejecución.

Para regenerar los reportes:

```bash
mvn serenity:aggregate
```

Reporte disponible en:

```text
target/site/serenity/index.html
```

---

## Estructura del Proyecto

```text
src
├── test
│   ├── java
│   │   ├── runners
│   │   ├── stepdefinitions
│   │   ├── tasks
│   │   ├── interactions
│   │   ├── questions
│   │   ├── models
│   │   ├── utils
│   │   └── userinterfaces
│   │
│   └── resources
│       ├── features
│       │   ├── registro
│       │   ├── apertura_cuenta
│       │   ├── transferencias
│       │   ├── billpay
│       │   └── prestamos
│       │
│       └── serenity.conf
│
├── pom.xml
└── README.md
```

### Descripción de Carpetas

| Carpeta | Responsabilidad |
|----------|----------------|
| features | Escenarios Gherkin |
| stepdefinitions | Implementación de pasos |
| tasks | Acciones de negocio |
| interactions | Acciones reutilizables |
| questions | Obtención y validación de información |
| userinterfaces | Localizadores (Targets) |
| models | Objetos del dominio |
| utils | Utilidades generales |

---

## Patrón Implementado

El proyecto sigue el patrón **Screenplay**, separando claramente las responsabilidades:

- Actor
- Tasks
- Interactions
- Questions
- Targets

Esto permite mayor mantenibilidad, reutilización y legibilidad del código.

---

## Manejo de Datos

Los datos generados durante la ejecución son almacenados mediante la memoria del actor:

```java
actor.remember("USERNAME", username);
actor.remember("ACCOUNT_NUMBER", accountNumber);

String account =
actor.recall("ACCOUNT_NUMBER");
```

Información persistida:

- Usuario generado
- Contraseña generada
- Cuenta inicial
- Cuenta de ahorros creada
- Saldos
- Montos de transferencias
- Montos de pagos

---

## Validaciones Implementadas

### Validaciones Matemáticas

Todas las operaciones se validan mediante cálculos dinámicos con BigDecimal.

Ejemplo:

```java
BigDecimal expectedBalance =
initialBalance.subtract(transferAmount);
assertThat(currentBalance).isEqualByComparingTo(expectedBalance);
```

### Reglas de Negocio

- Apertura correcta de cuentas.
- Transferencias entre cuentas.
- Descuento correcto en pagos.
- Registro de transacciones.
- Rechazo de préstamos sin fondos suficientes.

---

## Buenas Prácticas Aplicadas

✅ Screenplay Pattern

✅ Principio de responsabilidad única

✅ Uso de BigDecimal para operaciones monetarias

✅ Esperas explícitas

✅ Datos únicos por ejecución

✅ Cero uso de Thread.sleep()

✅ Reutilización de componentes

✅ Reportes Serenity

✅ Versionamiento Git con ramas feature

---

## Flujo Git Utilizado

```text
main
 └── feature/reto-automatizacion
```

Proceso seguido:

1. Crear rama feature.
2. Desarrollo incremental.
3. Commits descriptivos.
4. Pull Request hacia main.
5. Revisión y merge.

---

## Autor

Desarrollado como solución al Reto Técnico de Automatización Web – ParaBank utilizando Serenity BDD, Selenium, Cucumber y Java.