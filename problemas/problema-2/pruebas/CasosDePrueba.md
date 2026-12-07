# Casos de prueba manuales — Problema 2 (Módulo Financiero-Lógico)

**Criterio de comparación decimal:** El programa presenta los resultados monetarios con dos cifras decimales mediante `%.2f`. Se compara el cálculo manual del impuesto y del total a pagar, redondeado a dos cifras decimales, contra la salida de consola, aceptando coincidencia exacta a dos cifras (`0.00` de diferencia).

**Reglas de evaluación lógica:**

- `p && q`: Si el comprador es estudiante acreditado y el equipo pertenece al catálogo educativo, se aplica un impuesto del 0%.
- `p || q`: Si solamente una de las dos condiciones es verdadera, se aplica un impuesto del 8%.
- `!p && !q`: Si ambas condiciones son falsas, se aplica un impuesto del 16%.

| **Caso** | **Entradas (Costo, p, q)** | **Cálculo manual** | **Esperado** | **Obtenido** | **Coincide** |
| -------- | -------------------------- | ----------------- | ------------ | ------------ | ------------ |
| 1 | `$1000.00`, `true`, `true` | `p && q = true`; impuesto = `0%`; monto = `1000 × 0.00 = 0`; total = `1000 + 0 = 1000` | `Impuesto=0%`, `Monto=$0.00`, `Total=$1000.00` | `Impuesto=0%`, `Monto=$0.00`, `Total=$1000.00` | Sí |
| 2 | `$1000.00`, `true`, `false` | `p || q = true`; impuesto = `8%`; monto = `1000 × 0.08 = 80`; total = `1000 + 80 = 1080` | `Impuesto=8%`, `Monto=$80.00`, `Total=$1080.00` | `Impuesto=8%`, `Monto=$80.00`, `Total=$1080.00` | Sí |
| 3 | `$1000.00`, `false`, `true` | `p || q = true`; impuesto = `8%`; monto = `1000 × 0.08 = 80`; total = `1000 + 80 = 1080` | `Impuesto=8%`, `Monto=$80.00`, `Total=$1080.00` | `Impuesto=8%`, `Monto=$80.00`, `Total=$1080.00` | Sí |
| 4 | `$1000.00`, `false`, `false` | `!p && !q = true`; impuesto = `16%`; monto = `1000 × 0.16 = 160`; total = `1000 + 160 = 1160` | `Impuesto=16%`, `Monto=$160.00`, `Total=$1160.00` | `Impuesto=16%`, `Monto=$160.00`, `Total=$1160.00` | Sí |
| 5 | `$2500.75`, `true`, `false` | `Impuesto=8%`; monto = `2500.75 × 0.08 = 200.06`; total = `2500.75 + 200.06 = 2700.81` | `Impuesto=8%`, `Monto=$200.06`, `Total=$2700.81` | `Impuesto=8%`, `Monto=$200.06`, `Total=$2700.81` | Sí |
| 6 | `$3999.99`, `false`, `true` | `Impuesto=8%`; monto = `3999.99 × 0.08 = 319.9992`; total = `3999.99 + 319.9992 = 4319.9892` | `Impuesto=8%`, `Monto=$320.00`, `Total=$4319.99` | `Impuesto=8%`, `Monto=$320.00`, `Total=$4319.99` | Sí |
| 7 | `$999.99`, `false`, `false` | `Impuesto=16%`; monto = `999.99 × 0.16 = 159.9984`; total = `999.99 + 159.9984 = 1159.9884` | `Impuesto=16%`, `Monto=$160.00`, `Total=$1159.99` | `Impuesto=16%`, `Monto=$160.00`, `Total=$1159.99` | Sí |
| 8 | `$0.00`, `false`, `false` | `Impuesto=16%`; monto = `0 × 0.16 = 0`; total = `0 + 0 = 0` | `Impuesto=16%`, `Monto=$0.00`, `Total=$0.00` | `Impuesto=16%`, `Monto=$0.00`, `Total=$0.00` | Sí |
| 9 | `$1000000.00`, `false`, `false` | `Impuesto=16%`; monto = `1000000 × 0.16 = 160000`; total = `1000000 + 160000 = 1160000` | `Impuesto=16%`, `Monto=$160000.00`, `Total=$1160000.00` | `Impuesto=16%`, `Monto=$160000.00`, `Total=$1160000.00` | Sí |
| 10 | `$12345.67`, `true`, `true` | `p && q = true`; impuesto = `0%`; monto = `12345.67 × 0.00 = 0`; total = `12345.67 + 0 = 12345.67` | `Impuesto=0%`, `Monto=$0.00`, `Total=$12345.67` | `Impuesto=0%`, `Monto=$0.00`, `Total=$12345.67` | Sí |

## Registro de observaciones y depuración

- **Prueba de ambas condiciones verdaderas:** Se verificó que cuando el comprador es estudiante acreditado y el equipo pertenece al catálogo educativo, se aplica correctamente el 0% de impuesto.
- **Prueba de la primera condición verdadera:** Se comprobó que cuando solamente el comprador es estudiante acreditado, se aplica el 8% de impuesto.
- **Prueba de la segunda condición verdadera:** Se verificó que cuando solamente el equipo pertenece al catálogo educativo, se aplica el 8% de impuesto.
- **Prueba de ambas condiciones falsas:** Se comprobó que cuando ninguna condición se cumple, el programa aplica correctamente el 16% de impuesto.
- **Prueba de cantidades decimales:** Se verificó el cálculo del impuesto y del total con costos que contienen centavos, considerando el redondeo a dos cifras decimales.
- **Prueba de costo igual a cero:** Se comprobó que el programa puede calcular el impuesto y el total cuando el costo del equipo es de $0.00.
- **Prueba de cantidades grandes:** Se verificó que las operaciones financieras se realizan correctamente con costos elevados.
- **Prueba de costo negativo (exploratoria):** Al ingresar un costo menor que cero, el programa debe rechazarlo mediante la validación correspondiente, ya que no se permiten costos negativos.

**Conclusión de las pruebas:** Los diez casos permiten comprobar el funcionamiento del módulo financiero-lógico, verificando las cuatro combinaciones de las condiciones booleanas, el cálculo de los porcentajes de impuesto, el monto correspondiente y el total de la compra. También se consideran cantidades decimales, valores grandes y el costo igual a cero.