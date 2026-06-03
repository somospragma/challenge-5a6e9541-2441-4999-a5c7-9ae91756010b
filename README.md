# Diseño y desarrollo de microservicios en un sistema de gestión de préstamos

Estás trabajando en un sistema de gestión de préstamos para un banco. El sistema debe manejar solicitudes de préstamos, evaluar la elegibilidad de los clientes y gestionar la aprobación o rechazo de las solicitudes. Necesitas diseñar y desarrollar un microservicio que maneje las solicitudes de préstamos, utilizando Spring Boot y siguiendo buenas prácticas de arquitectura de microservicios.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Microservicios con Spring Boot |
| **Nivel** | junior-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Obtener el proyecto base funcional enviando el Código Base a un asistente de IA, que lo analizará, corregirá errores y generará un ZIP listo para usar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Asegúrate de tener instalado para ejecutar el proyecto: Un IDE o editor de código.
- Copia todo el contenido del campo **Código Base** de este reto — incluyendo el texto de instrucciones que aparece al inicio.
- Abre un asistente de IA (Claude en claude.ai, ChatGPT o Gemini — se recomienda Claude), pega el contenido copiado en el chat y envíalo.
- El asistente analizará los archivos, corregirá errores y generará un archivo ZIP descargable. Descárgalo y extráelo en la carpeta donde quieras trabajar.
- Verifica que el proyecto arranca sin errores.

**Entregable:** El proyecto compila/arranca sin errores.

<details>
<summary>Pistas de conocimiento</summary>

- Copia el Código Base completo incluyendo el texto de instrucciones al inicio — esas instrucciones le indican al asistente exactamente qué hacer con los archivos.
- Si el asistente no genera el ZIP automáticamente al terminar el análisis, escríbele: "genera el ZIP ahora".
- Si el proyecto tiene errores al arrancar, comparte el mensaje de error con el mismo asistente para que lo corrija.

</details>

### Fase 1: Definición del dominio y requisitos del microservicio

**Objetivo:** Identificar los actores, fuentes, sumideros y propiedades operativas del dominio, y definir los requisitos del microservicio.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Identifica los actores involucrados en el proceso de solicitud de préstamos (ej. cliente, sistema de evaluación de riesgo, sistema de aprobación).
- Define las fuentes y sumideros de datos para el microservicio (ej. base de datos de clientes, servicio de evaluación de riesgo).
- Especifica las propiedades operativas del microservicio, incluyendo umbrales numéricos del dominio (ej. latencia máxima de respuesta, volumen de solicitudes por segundo).
- Describe la razón de negocio para el microservicio y cómo se integra con otros componentes del sistema.

**Entregable:** Documento de requisitos del microservicio, incluyendo actores, fuentes, sumideros, propiedades operativas y razón de negocio.

<details>
<summary>Pistas de conocimiento</summary>

- Considera las interacciones entre el microservicio y otros componentes del sistema.
- Piensa en los posibles edge cases y cómo el microservicio debe manejarlos.

</details>

### Fase 2: Diseño del microservicio

**Objetivo:** Diseñar la estructura y las interacciones del microservicio, considerando patrones de diseño y buenas prácticas.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Diseña la estructura del microservicio, incluyendo los componentes principales y sus responsabilidades.
- Define las interacciones entre el microservicio y otros componentes del sistema, considerando patrones de diseño como REST, CQRS o Event Sourcing.
- Identifica posibles errores comunes y cómo el microservicio debe manejarlos.
- Considera trade-offs entre consistencia y disponibilidad, y decide cómo estructurar el microservicio para manejar estos trade-offs.

**Entregable:** Diagrama de componentes del microservicio y descripción de las interacciones y patrones de diseño utilizados.

<details>
<summary>Pistas de conocimiento</summary>

- Piensa en cómo el microservicio puede escalar y mantenerse disponible bajo carga.
- Considera la idempotencia y cómo garantizarla en las operaciones del microservicio.

</details>

### Fase 3: Implementación del microservicio

**Objetivo:** Implementar el microservicio siguiendo el diseño y las buenas prácticas de desarrollo.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Implementa el microservicio utilizando Spring Boot, siguiendo el diseño y las buenas prácticas de desarrollo.
- Asegura que el microservicio maneje las solicitudes de préstamos de acuerdo con los requisitos definidos en la fase 1.
- Implementa mecanismos para manejar errores comunes y garantizar la idempotencia en las operaciones del microservicio.
- Considera la escalabilidad y la disponibilidad del microservicio bajo carga.

**Entregable:** Código fuente del microservicio implementado, incluyendo pruebas unitarias y de integración.

<details>
<summary>Pistas de conocimiento</summary>

- Utiliza buenas prácticas de desarrollo, como pruebas unitarias y de integración, y documentación clara.
- Considera la utilización de herramientas de monitoreo y logging para el microservicio.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un microservicio y cuáles son sus componentes principales?
- **paraQueSirve**: ¿Para qué sirve el microservicio de solicitud de préstamos en el sistema general?
- **comoSeUsa**: ¿Cómo se usa el microservicio para manejar solicitudes de préstamos?
- **erroresComunes**: ¿Cuáles son los errores comunes que puede encontrar el microservicio y cómo los maneja?
- **queDecisionesImplica**: ¿Qué decisiones de diseño y trade-offs consideras al implementar el microservicio?

## Criterios de Evaluacion

- Definición clara de los requisitos del microservicio, incluyendo actores, fuentes, sumideros y propiedades operativas.
- Diseño del microservicio que considera patrones de diseño y buenas prácticas.
- Implementación del microservicio que sigue el diseño y las buenas prácticas de desarrollo.
- Manejo de errores comunes y garantía de idempotencia en las operaciones del microservicio.
- Consideración de la escalabilidad y la disponibilidad del microservicio bajo carga.

---

*Reto generado automaticamente por Challenge Generator - Pragma*
