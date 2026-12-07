# Problema 2: Módulo Financiero-Lógico

## Enunciado y propósito

Desarrollar un módulo que permita calcular el impuesto tecnológico aplicado a la adquisición de equipos tecnológicos, mediante la evaluación de condiciones lógicas. El programa determina el porcentaje de impuesto correspondiente de acuerdo con las características del comprador y del equipo adquirido.

El propósito es automatizar el cálculo financiero y aplicar operadores lógicos para establecer el porcentaje de impuesto, evitando errores en operaciones manuales.

## Entradas y salidas

- **Entradas:**
  - Costo del equipo tecnológico.
  - Condición `p`: indica si el comprador es estudiante acreditado (`true` o `false`).
  - Condición `q`: indica si el equipo pertenece al catálogo educativo (`true` o `false`).

- **Salidas:**
  - Costo original del equipo.
  - Porcentaje de impuesto aplicado.
  - Monto del impuesto.
  - Total a pagar.

## Reglas de operación

El programa utiliza operadores lógicos para determinar el porcentaje de impuesto:

| Condición lógica | Porcentaje de impuesto | Descripción |
| ---------------- | ---------------------- | ----------- |
| `p && q` | 0% | Ambas condiciones son verdaderas. |
| `p || q` | 8% | Solamente una de las dos condiciones es verdadera. |
| `!p && !q` | 16% | Ambas condiciones son falsas. |

## Fórmulas utilizadas

Para calcular el monto del impuesto se utiliza la siguiente fórmula:

**Impuesto = Costo × Porcentaje de impuesto**

Para obtener el total de la compra:

**Total = Costo + Impuesto**

Los porcentajes se representan en forma decimal dentro del programa:

- 0% = 0.00
- 8% = 0.08
- 16% = 0.16

## Procedimiento del programa

1. Solicitar al usuario el costo del equipo tecnológico.
2. Solicitar si el comprador es estudiante acreditado.
3. Solicitar si el equipo pertenece al catálogo educativo.
4. Evaluar las condiciones mediante los operadores lógicos `&&` y `||`.
5. Determinar el porcentaje de impuesto correspondiente.
6. Calcular el monto del impuesto.
7. Calcular el total a pagar.
8. Mostrar los resultados en pantalla con dos cifras decimales.

## Operadores lógicos utilizados

- **AND (`&&`):** permite comprobar que ambas condiciones sean verdaderas.
- **OR (`||`):** permite comprobar si al menos una condición es verdadera.
- **NOT (`!`):** permite invertir el valor lógico de una condición.

## Ejemplo de ejecución

**Entradas:**

```text
Ingresa el costo del equipo tecnologico: $1000
¿El comprador es estudiante acreditado? (true/false): true
¿El equipo pertenece al catalogo educativo? (true/false): false
```

**Salida esperada:**

```text
========== RESULTADOS ==========
Costo del equipo: $1000.00
Porcentaje de impuesto: 8%
Monto del impuesto: $80.00
Total a pagar: $1080.00
================================
```

## Casos de prueba

Se realizarán pruebas manuales para verificar el funcionamiento del módulo, considerando las cuatro combinaciones posibles de las condiciones booleanas, diferentes costos, cantidades decimales y valores elevados.

Los casos de prueba se encuentran documentados en:

[casos-prueba.md](pruebas/casos-prueba.md).


## Limitaciones

- El programa requiere que el costo se introduzca como un valor numérico.
- Las condiciones lógicas deben introducirse utilizando `true` o `false`.
- El programa contempla las reglas de impuesto establecidas para este proyecto.
- Los resultados monetarios se presentan con dos cifras decimales.
- La validación de costos negativos y entradas incorrectas puede incorporarse como mejora en futuras versiones.

## Conclusión

El módulo Financiero-Lógico permite integrar conceptos de programación, matemáticas y lógica proposicional mediante un ejercicio práctico. A través de operadores lógicos y operaciones aritméticas, el programa determina el porcentaje de impuesto, calcula el monto correspondiente y obtiene el total de una adquisición tecnológica.
