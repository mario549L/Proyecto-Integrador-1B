# Proyecto-1b
# SimuVector-TIC
**Sistema de Cálculo Geométrico-Vectorial y Evaluador de Impuestos Tecnológicos mediante Operaciones Lógicas**

> Proyecto Integrador de Primer Semestre | Ingeniería en Tecnologías de la Información y Comunicaciones (1ºB) — **ITSOEH**

---

## Resumen

**SimuVector-TIC** es un programa de consola desarrollado en Java que integra cálculos geométricos y operaciones lógicas en una sola aplicación. El programa ofrece un menú principal con dos módulos:

- **Módulo financiero (Problema 1):** Asigna una tasa de impuesto (0%, 8% o 16%) a partir de dos condiciones lógicas (si el comprador es estudiante acreditado y si el equipo pertenece al catálogo educativo), calcula el impuesto y obtiene el total a pagar.
- **Módulo geométrico (Problema 2):** Calcula los incrementos $\Delta x$ y $\Delta y$, así como la distancia (magnitud del vector) entre dos puntos del plano cartesiano.

> **Nota sobre el orden:** Por decisión del equipo, en este repositorio el Módulo Financiero se documenta como "Problema 1" y el Módulo Geométrico como "Problema 2", invirtiendo el orden sugerido en la guía original.

---

## Integrantes

| Nombre completo | Matrícula | Correo institucional | GitHub | Página personal |
| :--- | :---: | :--- | :--- | :--- |
| Batxindeje Viveros Ruby | `260110282` | 260110282@itsoeh.edu.mx | [@260110282-hobi](https://github.com/260110282-hobi) | [260110282-hobi.github.io/mypage](https://260110282-hobi.github.io/mypage) |
| García González Félix Jesús | `260110066` | 260110066@itsoeh.edu.mx | [@260110066-creator](https://github.com/260110066-creator) | [260110066-creator.github.io/felix_Mi_pagina](https://260110066-creator.github.io/felix_Mi_pagina) |
| Hernández López Alan Fidel | `260110006` | 260110006@itsoeh.edu.mx | [@herl0p](https://github.com/herl0p) | [herl0p.github.io](https://herl0p.github.io) |
| Rodríguez Sánchez Kimberly | `260110548` | 260110548@itsoeh.edu.mx | [@kimmy-star777](https://github.com/kimmy-star777) | [kimmy-star777.github.io/Mi-p-gina-web---Kimmy](https://kimmy-star777.github.io/Mi-p-gina-web---Kimmy) |
| Soto Martínez Vanesa | `260110435` | 260110435@itsoeh.edu.mx | [@Vanesa-Soto](https://github.com/Vanesa-Soto) | [vanesa-soto.github.io/my-page](https://vanesa-soto.github.io/my-page) |

---

## Entregables

| Entregable | Descripción | Enlace |
| :--- | :--- | :--- |
| **Página web del proyecto** | Información del proyecto, tabla de integrantes, objetivo, problemática, metodología, resultados y conclusión | [index.html](https://github.com/260110282-hobi/Proyecto-1b/blob/main/index.html) |
| **Problema 1 (Módulo financiero)** | Código fuente, documentación y pruebas | [problemas/problema-1](https://github.com/260110282-hobi/Proyecto-1b/tree/main/problemas/problema-1) |
| **Problema 2 (Módulo geométrico)** | Código fuente, documentación y pruebas | [problemas/problema-2](https://github.com/260110282-hobi/Proyecto-1b/tree/main/problemas/problema-2) |
| **Casos de prueba (Problema 1)** | Diez casos manuales con cálculo previo y comparación de resultados | [CasosDePrueba.md](https://github.com/260110282-hobi/Proyecto-1b/blob/main/problemas/problema-1/CasosDePrueba.md) |
| **Casos de prueba (Problema 2)** | Diez casos manuales con cálculo previo y comparación de resultados | [Corridas_problema2.docx](https://github.com/260110282-hobi/Proyecto-1b/blob/main/problemas/problema-2/Corridas_problema2.docx) |
| **Presentación** | Versión final para exponer (12 minutos) | [docs/presentacion.pdf](https://github.com/260110282-hobi/Proyecto-1b/blob/main/docs/presentacion.pdf) |
| **Registro de tareas** | Lista de tareas, responsables, revisores, estado y enlaces a los Pull Requests | [TAREAS.md](https://github.com/260110282-hobi/Proyecto-1b/blob/main/TAREAS.md) |
| **Reporte completo** | Documento de investigación y desarrollo del proyecto | [Reporte-Documentacion.pdf](https://github.com/260110282-hobi/Proyecto-1b/blob/main/docs/Reporte-Documentacion.pdf) |

---

## Instrucciones de ejecución

### Requisitos
- JDK de Java (versión 8 o superior)
- Terminal o consola con soporte UTF-8

### Compilación y ejecución
Desde la carpeta raíz del repositorio:

```bash
# Compilar el Problema 1 (Módulo financiero)
javac problemas/problema-1/src/Problema1.java
java -cp problemas/problema-1/src Problema1

# Compilar el Problema 2 (Módulo geométrico)
javac problemas/problema-2/src/Problema2.java
java -cp problemas/problema-2/src Problema2
```

### Uso del programa
1. Al iniciar, el programa muestra un menú con tres opciones.
2. Selecciona `1` para el Módulo geométrico (cálculo de distancia entre dos puntos).
3. Selecciona `2` para el Módulo financiero (evaluación de tasa de impuesto).
4. Selecciona `3` para salir del programa.

---

## Metodología

El proyecto se desarrolló con el modelo de las **6D**:

| Etapa | Descripción |
| :--- | :--- |
| **1D · Descripción del problema** | Se definieron los dos módulos y sus restricciones |
| **2D · Datos y fórmulas** | Entradas, procesos, salidas, fórmulas y tabla de verdad |
| **3D · Diseño** | Pseudocódigo y diagramas de flujo en PSeInt |
| **4D · Código** | Implementación en Java con validación de entradas |
| **5D · Pruebas de escritorio** | 10 casos por problema con cálculo previo y comparación |
| **6D · Documentación** | Reporte, manual de usuario y repositorio en GitHub |

---

## Integración de asignaturas

| Asignatura | Contenido aplicado |
| :--- | :--- |
| **Fundamentos de Programación** | Variables, `Scanner`, `if-else`, `switch` y `do-while` |
| **Cálculo Diferencial** | Incrementos y cálculo de la magnitud del vector |
| **Matemáticas Discretas I** | Lógica proposicional: `AND`, `OR`, `NOT` y `XOR`; tablas de verdad |
| **Fundamentos de Investigación** | Búsqueda de fuentes, formato APA y metodología 6D |
| **Introducción a las TIC's** | Herramientas digitales y control de versiones con GitHub |
| **Taller de Ética** | Responsabilidad, honestidad académica y uso de datos |

---

## Licencia y disclaimer

Este proyecto es de carácter académico. Las tasas financieras utilizadas (0%, 8% y 16%) son parámetros de simulación y no constituyen asesoría fiscal ni determinación legal. El programa no almacena datos personales ni información financiera.

- **Coordinadora del proyecto integrador:** ELGI. Eunice Santiago Manzano
- **Docentes:** Pedro Jhoan Salazar Pérez, Yadira Eufemia Gaspar Morales, Giovany Humberto Neri Peréz, José Martín Oropeza Méndez, Javier Cuadros Romero, Eunice Santiago Manzano
