## MÓDULO GEOMÉTRICO - VECTORIAL

## . Descripción del problema

El programa realiza el cálculo de los incrementos en los ejes X y Y, así como la distancia entre dos puntos en un plano cartesiano.

Para realizar estos cálculos, el usuario debe ingresar las coordenadas de dos puntos: P1 (X1, Y1) y P2 (X2, Y2).

El programa utiliza operaciones matemáticas y el teorema de Pitágoras para obtener la magnitud o distancia del vector que conecta ambos puntos.

## . Entradas

El programa solicita los siguientes datos:

X1: Coordenada horizontal del primer punto.

Y1: Coordenada vertical del primer punto.

X2: Coordenada horizontal del segundo punto.

Y2: Coordenada vertical del segundo punto.

Los datos se ingresan como números decimales.

## . Salidas

Al finalizar los cálculos, el programa muestra:

Coordenadas del punto P1.

Coordenadas del punto P2.

Incremento en el eje X (Delta X).

Incremento en el eje Y (Delta Y).

Distancia entre los dos puntos.

Los incrementos se muestran con dos decimales y la distancia con cuatro decimales.

## . Procedimiento

El programa realiza los siguientes pasos:

Se crea un objeto Scanner para recibir los datos ingresados por el usuario.

Se llama al método ejecutarModuloGeometrico() para iniciar el módulo.

Se solicitan las coordenadas X1, Y1, X2 y Y2.

Se calculan los incrementos de los ejes mediante las siguientes fórmulas:

Incremento en X:

ΔX = X2 - X1

Incremento en Y:

ΔY = Y2 - Y1

Se calcula la distancia entre los dos puntos aplicando el teorema de Pitágoras:

d = √((ΔX)² + (ΔY)²)

Se muestran en pantalla las coordenadas ingresadas, los incrementos y la distancia obtenida.

Se cierra el objeto Scanner al finalizar la ejecución.

## . Validación de datos

El programa utiliza el método leerNumero() para comprobar que el usuario ingrese valores numéricos.

Si se introduce un dato que no es válido, el programa muestra un mensaje de error y vuelve a solicitar el número hasta recibir una entrada correcta.

## . Ejemplo de ejecución

Datos de entrada:

X1 = 2

Y1 = 3

X2 = 5

Y2 = 7

Cálculos manuales:

ΔX = 5 - 2 = 3

ΔY = 7 - 3 = 4

Distancia:

d = √(3² + 4²)

d = √(9 + 16)

d = √25 = 5

Resultados obtenidos:

Coordenada P1: (2.00, 3.00)

Coordenada P2: (5.00, 7.00)

Delta X: 3.00

Delta Y: 4.00

Distancia: 5.0000 u

## . Conclusión

Este programa permite calcular de manera sencilla los incrementos y la distancia entre dos puntos en el plano cartesiano. Durante su desarrollo se utilizan variables, métodos, operaciones matemáticas y validación de datos para obtener resultados correctos y facilitar la interacción con el usuario.