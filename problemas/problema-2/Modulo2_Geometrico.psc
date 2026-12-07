Algoritmo Modulo2_Geometrico
	
    Definir x1, y1, x2, y2 Como Real;
    Definir deltaX, deltaY, distancia Como Real;
	
    Escribir "     MODULO GEOMETRICO - ITSOEH";
	
    Escribir "Ingrese X1 (Punto 1):";
    Leer x1;
    Escribir "Ingrese Y1 (Punto 1):";
    Leer y1;
    Escribir "Ingrese X2 (Punto 2):";
    Leer x2;
    Escribir "Ingrese Y2 (Punto 2):";
    Leer y2;
	
    deltaX <- x2 - x1;
    deltaY <- y2 - y1;
	
    distancia <- RC((deltaX ^ 2) + (deltaY ^ 2));
	
    Escribir "========== RESULTADOS ==========";
    Escribir "Punto 1: (", x1, ", ", y1, ")";
    Escribir "Punto 2: (", x2, ", ", y2, ")";
    Escribir "Delta X: ", deltaX;
    Escribir "Delta Y: ", deltaY;
    Escribir "Distancia: ", distancia;
	
FinAlgoritmo
