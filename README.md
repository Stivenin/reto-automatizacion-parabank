# Reto Técnico de Automatización Web – ParaBank

## Descripción

Automatización de la aplicación de banca en línea [ParaBank](https://parabank.parasoft.com) con Java 17, Serenity BDD, Cucumber y el patrón Screenplay. Las pruebas validan el comportamiento funcional y la consistencia de los saldos después de cada operación.

## Estado de los escenarios

| # | Escenario | Validación | Estado |
|---|-----------|------------|--------|
| 1 | Registro de cliente | Se guardan usuario, contraseña y cuenta inicial | Automatizado |
| 2 | Apertura de cuenta SAVINGS | La cuenta origen disminuye y la nueva queda con el depósito inicial | Automatizado |
| 3 | Transferencia entre cuentas | La cuenta origen disminuye y la destino aumenta en el monto transferido | Automatizado |
| 4 | Pago de servicio (Bill Pay) | Descuento del saldo y consulta en Find Transactions | Pendiente |
| 5 | Préstamo con fondos insuficientes | Rechazo y mensaje esperado | Pendiente |

## Stack tecnológico

| Tecnología | Versión |
|------------|---------|
| Java | 17 o superior |
| Gradle (wrapper) | 9.6.0 |
| Serenity BDD | 4.0.12 |
| Cucumber | 7.14.0 |
| JUnit | 4.13.2 |
| Selenium WebDriver | Incluido por Serenity |

## Requisitos previos

- JDK 17 o superior (`java --version`)
- Git (`git --version`)
- Google Chrome
- Conexión a internet

No es necesario instalar Gradle, porque el proyecto usa el wrapper.

## Instalación

```bash
git clone <URL-del-repositorio>
cd CursoScreenplayCco
```

## Ejecución

En Windows (PowerShell):

```powershell
.\gradlew clean test aggregate
```

En Linux o macOS:

```bash
./gradlew clean test aggregate
```

## Reporte

Al terminar la ejecución, el reporte de Serenity queda en:

```text
target/site/serenity/index.html
```

## Estructura del proyecto

```text
src
├── main/java/com/co/banco
│   ├── questions        # Consultas sobre la aplicación
│   ├── tasks            # Acciones de negocio
│   ├── userinterfaces   # Localizadores (Targets)
│   └── utils            # Conversión de valores monetarios
└── test
    ├── java/com/co/banco
    │   ├── runners            # Ejecución de Cucumber
    │   └── stepsdefinitions   # Implementación de los pasos
    └── resources
        ├── features           # Escenarios Gherkin
        └── serenity.conf      # Configuración
```

## Diseño

- **Screenplay:** el actor ejecuta *Tasks*, interactúa con *Targets* y consulta el estado mediante *Questions*.
- **Escenarios independientes:** el `Background` registra un cliente nuevo antes de cada escenario.
- **Datos únicos:** el usuario se genera a partir de la hora de ejecución.
- **Memoria del actor:** los datos se comparten entre pasos con `remember` y `recall`.
- **Valores monetarios:** se manejan con `BigDecimal`. `ConversorMoneda` admite formatos como `$515.50` y `90,00 $`.
- **Esperas explícitas:** se usa `WaitUntil`, sin `Thread.sleep()`.

Datos guardados por el actor:

| Clave | Contenido |
|-------|-----------|
| `USUARIO`, `CONTRASENA` | Credenciales generadas |
| `CUENTA_INICIAL` | Cuenta asignada en el registro |
| `CUENTA_AHORROS` | Cuenta SAVINGS creada |
| `SALDO_INICIAL_CUENTA_1` | Saldo origen antes de la apertura |
| `DEPOSITO_APERTURA` | Depósito mínimo informado por el portal |
| `SALDO_ORIGEN_ANTES`, `SALDO_DESTINO_ANTES` | Saldos antes de la transferencia |
| `MONTO_TRANSFERENCIA` | Valor transferido |

## Flujo de Git

```text
main
 └── feature/automatizacion-parabank
```

1. Crear la rama hija.
2. Desarrollar de forma incremental con commits descriptivos.
3. Abrir el Pull Request o Merge Request hacia `main`.
4. Revisar y hacer merge.
