 ## 1. Descripción del problema

El programa consiste en un módulo financiero desarrollado en Java que fue diseñado para calcular el impuesto y el total a pagar por la adquisición de un equipo.

El porcentaje de impuesto depende de dos condiciones:

- p: La persona cuenta con una credencial de estudiante activa.
- q: El producto pertenece a la línea educativa.

De acuerdo con estas condiciones, se determina el porcentaje de impuesto correspondiente.

## 2. Entradas

El programa solicita los siguientes datos:

- Monto base del equipo en pesos mexicanos.
- Credencial de estudiante activa (1 = Sí, 0 = No).
- Producto perteneciente a la línea educativa (1 = Sí, 0 = No).

## 3. Salidas

El programa muestra:

- Subtotal o precio base.
- Estado de acreditación del estudiante.
- Tipo de catálogo del producto.
- Esquema fiscal aplicado.
- Monto del impuesto.
- Total a pagar.

## 4. Procedimiento

1. Se solicita al usuario el monto base del equipo.
2. Se verifica que el monto sea mayor a cero.
3. Se solicita si la persona cuenta con credencial de estudiante activa.
4. Se pregunta si el producto pertenece a la línea educativa.
5. Se evalúan las condiciones mediante operadores lógicos.
6. Se determina el porcentaje de impuesto:
   - Si p y q son verdaderas, se aplica 0%.
   - Si solamente una condición es verdadera, se aplica 8%.
   - Si ambas condiciones son falsas, se aplica 16%.
7. Se calcula el monto del impuesto.
8. Se suma el impuesto al precio base para obtener el total.
9. Finalmente, se muestran los resultados de la operación.

## 5. Fórmulas utilizadas

**Cálculo del impuesto:**

Monto del impuesto = Precio base × Porcentaje de impuesto

**Cálculo del total:**

Total a pagar = Precio base + Monto del impuesto

## 6. Operadores utilizados

- `&&` (AND): Comprueba que ambas condiciones sean verdaderas.
- `^` (XOR): Comprueba que solamente una condición sea verdadera.
=======
- `^` (OR): Comprueba que solamente una condición sea verdadera.
- `!`: Se utiliza para negar condiciones.
- `==`: Compara valores.

## 7. Ejemplo de ejecución

**Datos de entrada:**

- Monto del equipo: $10,000
- Credencial de estudiante: 1 (Sí)
- Producto educativo: 0 (No)

**Operación manual:**

Impuesto = 10,000 × 0.08

Impuesto = $800

Total = 10,000 + 800

Total = $10,800

**Resultado esperado:**

- Subtotal base: $10,000.00
- Estudiante: Acreditado
- Catálogo: Comercial
- Esquema fiscal: Tarifa Preferencial Educativa (8%)
- Impuesto: $800.00
- Total a pagar: $10,800.00

## 8. Validaciones

El programa incluye validaciones para:

- Evitar que se introduzcan datos que no sean numéricos.
- Evitar que el monto base sea menor o igual a cero.
- Permitir únicamente los valores 1 y 0 para las condiciones.