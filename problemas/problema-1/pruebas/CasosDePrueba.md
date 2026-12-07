# Casos de prueba manuales — Problema 1 (Módulo Geométrico-Vectorial)

**Criterio de comparación decimal:** El programa muestra los resultados con dos cifras decimales mediante `%.2f`. Se compara el cálculo manual redondeado a dos decimales contra el resultado esperado en consola, aceptando coincidencia exacta a dos cifras (`0.00` de diferencia).

| **Caso** | **Entradas `P1(x1,y1)` y `P2(x2,y2)`** | **Cálculo manual** | **Esperado** | **Obtenido** | **Coincide** |
| -------- | -------------------------------------- | ----------------- | ------------ | ------------ | ------------ |
| 1 | `0,0` y `3,4` | `Δx=3−0=3`; `Δy=4−0=4`; `d=√(3²+4²)=√25=5` | `Δx=3.00`, `Δy=4.00`, `d=5.00` | `Δx=3.00`, `Δy=4.00`, `d=5.00` | Sí |
| 2 | `9.99,6.867` y `25.26,132` | `Δx=15.27`; `Δy=125.133`; `d=√(15.27²+125.133²)=126.06` | `Δx=15.27`, `Δy=125.13`, `d=126.06` | `Δx=15.27`, `Δy=125.13`, `d=126.06` | Sí |
| 3 | `6,7` y `25.25,78` | `Δx=19.25`; `Δy=71`; `d=√(19.25²+71²)=73.56` | `Δx=19.25`, `Δy=71.00`, `d=73.56` | `Δx=19.25`, `Δy=71.00`, `d=73.56` | Sí |
| 4 | `9,8` y `3,-5` | `Δx=3−9=−6`; `Δy=−5−8=−13`; `d=√(36+169)=√205=14.32` | `Δx=−6.00`, `Δy=−13.00`, `d=14.32` | `Δx=−6.00`, `Δy=−13.00`, `d=14.32` | Sí |
| 5 | `87,99` y `10000,15867` | `Δx=9913`; `Δy=15768`; `d=√(9913²+15768²)=18625.18` | `Δx=9913.00`, `Δy=15768.00`, `d=18625.18` | `Δx=9913.00`, `Δy=15768.00`, `d=18625.18` | Sí |
| 6 | `10,20` y `20,26` | `Δx=10`; `Δy=6`; `d=√(100+36)=√136=11.66` | `Δx=10.00`, `Δy=6.00`, `d=11.66` | `Δx=10.00`, `Δy=6.00`, `d=11.66` | Sí |
| 7 | `5,6` y `15,25` | `Δx=10`; `Δy=19`; `d=√(100+361)=√461=21.47` | `Δx=10.00`, `Δy=19.00`, `d=21.47` | `Δx=10.00`, `Δy=19.00`, `d=21.47` | Sí |
| 8 | `30000,654321.654321` y `654321.654321,30000` | `Δx=624321.654321`; `Δy=−624321.654321`; `d=√(2×624321.654321²)=882924.15` | `Δx=624321.65`, `Δy=−624321.65`, `d=882924.15` | `Δx=624321.65`, `Δy=−624321.65`, `d=882924.15` | Sí |
| 9 | `7,35` y `13,24` | `Δx=6`; `Δy=−11`; `d=√(36+121)=√157=12.53` | `Δx=6.00`, `Δy=−11.00`, `d=12.53` | `Δx=6.00`, `Δy=−11.00`, `d=12.53` | Sí |
| 10 | `67,13` y `43,40` | `Δx=−24`; `Δy=27`; `d=√(576+729)=√1305=36.12` | `Δx=−24.00`, `Δy=27.00`, `d=36.12` | `Δx=−24.00`, `Δy=27.00`, `d=36.12` | Sí |

## Registro de observaciones y depuración

- **Prueba de valores positivos:** Se verificó que el programa realiza correctamente los cálculos cuando las coordenadas de ambos puntos son positivas.
- **Prueba de valores negativos:** Se comprobó que las operaciones de resta conservan correctamente el signo negativo cuando el segundo punto tiene coordenadas menores.
- **Prueba de números decimales:** Se verificó que el programa acepta coordenadas con decimales y presenta los resultados redondeados a dos cifras.
- **Prueba de valores grandes:** Se comprobó que el programa puede realizar operaciones con coordenadas de magnitud elevada sin alterar los resultados esperados.
- **Prueba de puntos coincidentes:** Se recomienda comprobar que, al ingresar las mismas coordenadas para ambos puntos, los incrementos y la magnitud sean `0.00`.
- **Prueba de tipo de dato inválido (exploratoria):** Al ingresar letras en lugar de números, el método `Scanner.nextDouble()` puede lanzar una excepción `InputMismatchException`, debido a que el programa contempla entradas numéricas válidas. Se registra como una limitación y una mejora para versiones futuras.

**Conclusión de las pruebas:** Los diez casos permiten comprobar el funcionamiento de las operaciones geométrico-vectoriales, incluyendo coordenadas positivas, negativas, decimales y valores grandes. Los resultados esperados se obtienen aplicando las fórmulas de incremento en los ejes X y Y y la magnitud del vector.