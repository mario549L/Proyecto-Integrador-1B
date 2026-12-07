# Casos de Prueba Manuales — Problema 2 (Módulo Geométrico)

Se realizaron diez corridas de prueba manuales para verificar la exactitud del cálculo de incrementos cartesianos ($\Delta x = x_2 - x_1$, $\Delta y = y_2 - y_1$) y la distancia euclidiana ($d = \sqrt{\Delta x^2 + \Delta y^2}$) entre dos puntos $P_1(x_1, y_1)$ y $P_2(x_2, y_2)$ en el plano bidimensional.

| Caso | Punto 1 ($x_1, y_1$) | Punto 2 ($x_2, y_2$) | Proceso ($\Delta x, \Delta y$) | Resultado ($d$) | ¿Coincide? |
| :---: | :---: | :---: | :---: | :---: | :---: |
| **G1** | $x_1 = 2$<br>$y_1 = 3$ | $x_2 = 6$<br>$y_2 = 6$ | $\Delta x = 4.00$<br>$\Delta y = 3.00$ | **5.0000 u** | Sí |
| **G2** | $x_1 = 5$<br>$y_1 = 2$ | $x_2 = 1$<br>$y_2 = 2$ | $\Delta x = -4.00$<br>$\Delta y = 0.00$ | **4.0000 u** | Sí |
| **G3** | $x_1 = 4.5$<br>$y_1 = 2.5$ | $x_2 = 1.5$<br>$y_2 = 4.9$ | $\Delta x = -3.00$<br>$\Delta y = 2.40$ | **3.8419 u** | Sí |
| **G4** | $x_1 = 0$<br>$y_1 = 0$ | $x_2 = 3$<br>$y_2 = 4$ | $\Delta x = 3.00$<br>$\Delta y = 4.00$ | **5.0000 u** | Sí |
| **G5** | $x_1 = 1$<br>$y_1 = 1$ | $x_2 = 4$<br>$y_2 = 5$ | $\Delta x = 3.00$<br>$\Delta y = 4.00$ | **5.0000 u** | Sí |
| **G6** | $x_1 = -0.15$<br>$y_1 = 0.04$ | $x_2 = 0.25$<br>$y_2 = -0.08$ | $\Delta x = 0.40$<br>$\Delta y = -0.12$ | **0.4176 u** | Sí |
| **G7** | $x_1 = 1000.5$<br>$y_1 = -750.25$ | $x_2 = -120.4$<br>$y_2 = 300.8$ | $\Delta x = -1120.90$<br>$\Delta y = 1051.05$ | **1536.5946 u** | Sí |
| **G8** | $x_1 = 0.02$<br>$y_1 = -0.5$ | $x_2 = 125.7$<br>$y_2 = 80.25$ | $\Delta x = 125.68$<br>$\Delta y = 80.75$ | **149.3855 u** | Sí |
| **G9** | $x_1 = -250$<br>$y_1 = 14.8$ | $x_2 = 35.6$<br>$y_2 = -92.3$ | $\Delta x = 285.60$<br>$\Delta y = -107.10$ | **305.0209 u** | Sí |
| **G10** | $x_1 = 1.2$<br>$y_1 = -3.4$ | $x_2 = 1.205$<br>$y_2 = -3.399$ | $\Delta x = 0.01$<br>$\Delta y = 0.00$ | **0.0051 u** | Sí |

## Conclusión de las pruebas

Las diez corridas ejecutadas con coordenadas enteras, decimales, valores negativos, magnitudes grandes (G7) y diferencias mínimas en milésimas (G10) confirmaron un **100% de coincidencia** entre el cálculo manual y la salida desplegada por el programa[cite: 12].