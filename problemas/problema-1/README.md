# Problema 1: Módulo Geométrico-Vectorial

## Enunciado y propósito

Desarrollar un módulo que permita automatizar los cálculos geométricos y vectoriales entre dos puntos del plano cartesiano, identificando los incrementos en los ejes X y Y, así como la magnitud o distancia del vector formado entre ambos puntos.

El propósito es facilitar los cálculos matemáticos mediante un programa en Java, evitando errores al trabajar con coordenadas positivas, negativas y decimales.

## Entradas y salidas

- **Entradas:**
  - `x1`: Coordenada X del primer punto (número real).
  - `y1`: Coordenada Y del primer punto (número real).
  - `x2`: Coordenada X del segundo punto (número real).
  - `y2`: Coordenada Y del segundo punto (número real).

- **Salidas:**
  - Coordenadas registradas de los puntos P1 y P2.
  - Incremento en el eje X (`deltaX`).
  - Incremento en el eje Y (`deltaY`).
  - Magnitud del vector en unidades.

## Procedimiento de solución

1. Solicitar al usuario las coordenadas X y Y del primer punto (P1).
2. Solicitar las coordenadas X y Y del segundo punto (P2).
3. Calcular el incremento en X mediante la fórmula: `deltaX = x2 - x1`.
4. Calcular el incremento en Y mediante la fórmula: `deltaY = y2 - y1`.
5. Calcular la magnitud del vector utilizando la fórmula:

   `magnitud = Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2))`

6. Mostrar los resultados obtenidos: incrementos en X y Y, y magnitud del vector.

## Instrucciones de compilación y ejecución

Desde la raíz del repositorio, abrir la terminal y ejecutar los siguientes comandos:

```bash
javac problemas/problema-1/src/Problema1.java
java -cp problemas/problema-1/src Problema1
```

## Ejemplo explicado

Si se ingresan las siguientes coordenadas:

- **P1:** (2, 3)
- **P2:** (8, 11)

El programa realiza los siguientes cálculos:

- Incremento en X: `8 - 2 = 6`
- Incremento en Y: `11 - 3 = 8`
- Magnitud: `√(6² + 8²) = 10`

**Resultados esperados:**

```text
--- RESULTADOS ---
Incremento en X: 6.0
Incremento en Y: 8.0
Magnitud del vector: 10.0
```

## Pruebas manuales

Los casos de prueba permiten verificar el funcionamiento del módulo utilizando diferentes coordenadas, incluyendo valores positivos, negativos y decimales.

Consulta los diez casos de prueba documentados en:

Consultar [casos-prueba.md](pruebas/casos-prueba.md).
