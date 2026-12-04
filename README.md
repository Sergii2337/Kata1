# Kata 1 - Familiarización con IntelliJ IDEA y flujo básico de trabajo

## Objetivo

En esta práctica he aprendido el funcionamiento básico de IntelliJ IDEA y el flujo de trabajo con Git y GitHub. Para ello he construido varias veces un microproyecto en Java con una clase de dominio, Person, que calcula un valor derivado a partir de sus datos. En la versión final calcula la edad a partir de la fecha de nacimiento.

La idea no es resolver un problema complejo, sino ganar soltura con el entorno: crear el proyecto, ejecutarlo, depurarlo, refactorizarlo y subirlo a GitHub.

## Dependencias y versión de JDK

- JDK 27
- Maven, que gestiona la compilación a través del pom.xml
- IntelliJ IDEA Community
- No se usan librerías externas

En el pom.xml se ha ajustado la versión del artefacto a 1.0 (groupId software.ulpgc, artifactId kata1).

## Cómo compilar y ejecutar

1. Abrir la carpeta del proyecto en IntelliJ IDEA.
2. Esperar a que IntelliJ cargue el proyecto Maven.
3. Abrir src/main/java/software/ulpgc/kata1/Main.java.
4. Ejecutar con Shift + F10 o con el botón verde que aparece junto al método main.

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

Person es la clase de dominio y está hecha como un record, porque solo guarda datos que no cambian: el nombre y la fecha de nacimiento (LocalDate). Java genera automáticamente los atributos privados y final, el constructor, los métodos de consulta name() y birthDate(), y también equals, hashCode y toString.

- age() es el valor derivado: calcula los años cumplidos hasta hoy. Resta los años y, si el cumpleaños de este año todavía no ha llegado, quita uno.
- No se añade validación en el constructor. Se evita la programación defensiva: quien crea una Person es responsable de pasarle una fecha de nacimiento válida.

Main solo orquesta el ejemplo: crea varias personas y muestra la edad de cada una.

Las fechas de las pruebas se calculan a partir del día de ejecución (LocalDate.now()), para que los resultados esperados sigan siendo correctos cualquier día que se ejecute.

## Verificación

He comprobado a mano la salida del programa con casos normales y de borde:

| Caso | Fecha de nacimiento | Resultado esperado |
| --- | --- | --- |
| Cumple hoy | hace 30 años exactos | 30 |
| Cumple mañana | hace 20 años menos un día | 19 |
| Cumplió ayer | hace 20 años y un día | 20 |
| Nace hoy | hoy | 0 |
| Cumple 1 año hoy | hace 1 año exacto | 1 |

Salida obtenida al ejecutarlo el 04/12/2026:

```
Pedro García (1996-12-04): 30 años
Ana López (2006-12-05): 19 años
Luis Pérez (2006-12-03): 20 años
Marta Ruiz (2026-12-04): 0 años
Hugo Ramos (2025-12-04): 1 años
```

Depuración:

- Breakpoint en la creación de cada Person en Main, para ver los valores con los que se construye.
- Breakpoint en age(), para ver cómo cambia la edad en los casos de cumpleaños pendiente y ya pasado. Con Ana López, por ejemplo, la resta de años da 20 y, como su cumpleaños es mañana, se queda en 19.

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

Pasos de la primera repetición:

1. git init y primer commit con la estructura del proyecto (pom.xml, .gitignore y un Main vacío).
2. Creación de la rama develop y trabajo en ella con commits pequeños:
   - implementación de Person y del cálculo de la letra del DNI,
   - refactorización: renombrado de createDNI a calculateDNI con Shift + F6,
   - documentación en el README.
3. Integración de develop en main con git merge.
4. Conexión con el repositorio de GitHub (desde IntelliJ, en Git > Manage Remotes) y subida de las dos ramas con git push.

Al crear el repositorio en GitHub se generó un README desde la web, así que el primer push fue rechazado. Lo resolví con git pull --allow-unrelated-histories, uniendo los dos historiales, y después ya pude subir las ramas.

En la segunda y tercera repetición seguí el mismo flujo: trabajo en develop, integración en main y push de las dos ramas. Cada repetición se puede identificar en el historial por los mensajes de los commits.

El .gitignore excluye la carpeta .idea, que es configuración local del IDE, y todo lo que genera la compilación (la carpeta target y los ficheros .class y .jar), para no subir binarios al repositorio.

## Comprobación desde una copia limpia

Para comprobar que funciona fuera de la carpeta original, cloné el repositorio en otra carpeta:

```bash
git clone https://github.com/Sergii2337/kata1.git
```

Después abrí esa carpeta en IntelliJ IDEA y ejecuté Main, obteniendo la misma salida.

## Repeticiones de la kata

Cada repetición se ha hecho en una sesión distinta y desde cero, sin copiar el código anterior.

- Repetición 1 (01/12/2026): clase Person que calcula la letra del DNI a partir de un número de 8 dígitos. Al usar los atajos de teclado el código queda más limpio y coherente. Al no estar familiarizado con el uso de GitHub para la subida de archivos y sus comandos mediante la terminal he tardado bastante tiempo en subir los archivos.
- Repetición 2 (02/12/2026): como variación, Person guarda la fecha de nacimiento y calcula la edad. He notado que al tener más interiorizado los comandos de git y los atajos, la creación de la clase y su posterior subida a GitHub fue más sencilla.
- Repetición 3 (04/12/2026): mismo cálculo de la edad, pero con Person como record. El record genera por sí solo el constructor y los métodos de consulta, así que la clase se reduce al cálculo de la edad. Se eliminó la validación del constructor para evitar código defensivo y, con ella, los casos de prueba de fecha futura y fecha nula.

Cada repetición tiene su propia rama en el repositorio, con el estado del código al terminarla: repeticion-1, repeticion-2 y repeticion-3.