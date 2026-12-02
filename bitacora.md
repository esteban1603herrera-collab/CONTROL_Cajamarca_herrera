# Bitácora de uso de GitHub Copilot

## Prompt 1

**Prompt utilizado:**

> Piensa como un estudiante de programación en Java que analiza el documento que te voy a proporcionar.

**Respuesta inicial:**

Copilot explicó el funcionamiento general del código `Main.java` y su estructura, pero todavía no había extraído los requerimientos ni generado el sistema de la clínica.

**Qué se corrigió:**

Se pidió seguir la entrevista completa y usarla como fuente principal para identificar las reglas del programa. También se añadió la necesidad de distinguir entre requisitos funcionales y funciones fuera de alcance.

## Prompt 2

**Prompt utilizado:**

> Este es el documento y necesito que extraigas de la entrevista los requerimientos que pide en el documento.

**Respuesta inicial:**

Copilot tuvo que revisar el brief completo y separar los requerimientos funcionales de la entrevista. La solución inicial debía mejorar la numeración y organizar cada regla en una lista clara.

**Qué se corrigió:**

Se creó el archivo `requisitos.md` con requisitos numerados desde RF01 hasta RF26. Además, se incluyó una sección de fuera de alcance y una tabla con las tarifas, descuentos y horarios constantes.

## Prompt 3

**Prompt utilizado:**

> Indícanos cuáles son los requerimientos.

**Respuesta inicial:**

Copilot presentó un resumen con los principales requerimientos, pero no debía limitarse a repetirlos sin relacionarlos con la implementación.

**Qué se corrigió:**

Se confirmó que el resumen debía incluir registro de pacientes, jerarquía por especies, agenda, turnos, cobros, búsqueda, cuadre y salida controlada del programa.

## Prompt 4

**Prompt utilizado:**

> Ahora, en base a los requerimientos, necesito que programes con las jerarquías correspondientes y diseñes cada clase tal y como dice el documento.

**Respuesta inicial:**

Copilot reemplazó el ejemplo anterior de tramos por el sistema de la clínica. Se creó una jerarquía con `Paciente` como clase base y `Perro`, `Gato` y `Conejo` como clases hijas.

**Qué se corrigió:**

Se añadieron las clases `Dueño`, `Turno`, `Agenda`, `Atencion` y `Recaudo`. También se implementaron las fichas consecutivas, las validaciones, las tarifas polimórficas, los descuentos, las vacunas, el menú y el cuadre del día.

## Prompt 5

**Prompt utilizado:**

> Puedes realizar una interfaz gráfica interactiva que sea fácil para los veterinarios.

**Respuesta inicial:**

Copilot transformó la aplicación de consola en una interfaz Swing. La interfaz se organizó en tres pestañas: pacientes, agenda y atención, y cuadre del día.

**Qué se corrigió:**

Se añadieron formularios con etiquetas claras, botones, tablas, validación de datos, lista desplegable de turnos disponibles y selección de pacientes. También se verificó que la interfaz pudiera abrirse y compilarse sin errores.

## Prompt 6

**Prompt utilizado:**

> Ahora necesito que realices la parte 4 del documento con todos los prompts que te he dado hasta ahora.

**Respuesta actual:**

Se crea este archivo `bitacora.md` con los 5 a 6 prompts funcionales más importantes, indicando qué respuesta produjo Copilot y qué corrección fue necesaria en cada caso.

**Qué se corrigió:**

Se excluyen mensajes administrativos o de seguimiento y se conserva la evolución real del proyecto: análisis del documento, extracción de requerimientos, programación con jerarquías e implementación de la interfaz gráfica.
