# Kata 1 - Familiarización con IntelliJ IDEA y flujo básico de trabajo

## Objetivo

En esta práctica he aprendido el funcionamiento básico de IntelliJ IDEA y el flujo de trabajo con Git y GitHub. Para ello he construido varias veces un microproyecto en Java con una clase de dominio, Person, que calcula la letra del DNI a partir del número de identificación.

La idea no es resolver un problema complejo, sino ganar soltura con el entorno: crear el proyecto, ejecutarlo, depurarlo, refactorizarlo y subirlo a GitHub.

## Dependencias y versión de JDK

- JDK 27
- Maven, que gestiona la compilación a través del pom.xml
- IntelliJ IDEA Community
- No se usan librerías externas

En el pom.xml se ha ajustado la versión del artefacto a 1.0 (groupId software.ulpgc, artifactId kata1).

## Cómo compilar y ejecutar

Desde IntelliJ IDEA:

1. Abrir la carpeta del proyecto.
2. Abrir src/main/java/software/ulpgc/kata1/Main.java.
3. Ejecutar con Shift + F10 o con el botón verde que aparece junto al método main.

Desde la terminal (hace falta tener Maven instalado):

```bash
mvn compile
java -cp target/classes software.ulpgc.kata1.Main
```

## Estructura

```
kata1/
├── pom.xml
├── README.md
├── .gitignore
└── src/main/java/software/ulpgc/kata1/
    ├── Person.java
    └── Main.java
```

El paquete base es software.ulpgc, con el subpaquete kata1.

### Clases

Person es la clase de dominio. Guarda el nombre, el apellido y el número de identificación como atributos privados y final, así que el objeto no cambia una vez creado.

- El constructor comprueba que el identificador tenga exactamente 8 dígitos. Si no, lanza una IllegalArgumentException, de forma que nunca llega a existir una persona con datos incorrectos.
- calculateDNI() es el valor derivado: calcula la letra con el resto de dividir el número entre 23 y la tabla oficial de letras.
- El identificador se guarda como String para no perder los ceros a la izquierda (por ejemplo 01234567).
- La tabla de letras está en una constante (DNI_LETTERS) y el 23 se obtiene de su longitud, para no tener números mágicos en el código.

Main solo orquesta el ejemplo: crea varias personas, con casos válidos e inválidos, y muestra el resultado por consola.

Java también ofrece records para clases inmutables como esta, y enums para conjuntos cerrados de valores. En esta kata se ha mantenido una clase normal para practicar constructor, getters y validación escritos a mano.

## Verificación

He comprobado a mano la salida del programa con casos normales y de borde:

| Caso | Identificador | Resultado esperado |
| --- | --- | --- |
| Normal | 54782103 | 54782103J |
| Empieza por cero | 01234567 | 01234567L |
| Todo ceros | 00000000 | 00000000T |
| Demasiado corto | 123 | Error |
| Demasiado largo | 123456789 | Error |
| Contiene letras | 12AB5678 | Error |
| Vacío | "" | Error |
| Nulo | null | Error |

Salida obtenida:

```
=== Casos válidos ===
Pedro García → DNI 54782103J
Ana López → DNI 01234567L
Luis Pérez → DNI 00000000T
=== Casos inválidos ===
Marta Ruiz → ERROR: ID must contain exactly 8 digits: 123
Juan Díaz → ERROR: ID must contain exactly 8 digits: 123456789
Eva Sanz → ERROR: ID must contain exactly 8 digits: 12AB5678
Raúl Gil → ERROR: ID must contain exactly 8 digits: 
Sara Vega → ERROR: ID must contain exactly 8 digits: null
```

Depuración:

- Breakpoint en el constructor de Person, para ver los valores que llegan y en qué casos salta la validación.
- Breakpoint en calculateDNI(), para ver el valor de index (el resto entre 23) y la letra que sale.

## Atajos de IntelliJ usados

| Atajo | Para qué sirve |
| --- | --- |
| Ctrl + K | Abrir la ventana de commits |
| Ctrl + Alt + L | Formatear el código |
| Ctrl + Alt + O | Quitar los imports que no se usan |
| Alt + Enter | Ver y aplicar correcciones rápidas |
| Shift + F6 | Renombrar clases, métodos o variables |
| Shift + F10 | Ejecutar |
| Shift + F9 | Ejecutar en modo depuración |
| Ctrl + F8 | Poner o quitar un breakpoint |
| Tab / Enter | Aceptar una sugerencia de autocompletado |
| Ctrl + B | Ir a la declaración de una clase o método |
| Shift + Shift | Buscar en todo el proyecto |

## Flujo Git y GitHub

He seguido una versión sencilla de Gitflow, la metodología de trabajo con ramas en Git:

- main: versión final que funciona.
- develop: rama donde se trabaja. Solo se pasa a main cuando todo funciona.

Pasos:

1. git init y primer commit en main con la estructura del proyecto (pom.xml, .gitignore y un Main vacío).
2. Creación de la rama develop y trabajo en ella con commits pequeños:
   - implementación de Person y del cálculo del DNI,
   - refactorización: renombrado de createDNI a calculateDNI con Shift + F6,
   - documentación en el README.
3. Integración de develop en main con git merge.
4. Conexión con el repositorio de GitHub (desde IntelliJ se puede hacer en Git > Manage Remotes) y subida de las dos ramas con git push.

El .gitignore excluye la carpeta .idea, que es configuración local del IDE, y todo lo que genera la compilación (la carpeta target y los ficheros .class y .jar), para no subir binarios al repositorio.

## Comprobación desde una copia limpia

Para comprobar que funciona fuera de la carpeta original:

```bash
git clone https://github.com/Sergii2337/kata1.git
cd kata1
mvn compile
java -cp target/classes software.ulpgc.kata1.Main
```

## Repeticiones de la kata

- Repetición 1 (01/12/2026): al usar los atajos de teclado el código queda más limpio y coherente.
