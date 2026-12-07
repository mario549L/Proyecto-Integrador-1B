# Casos de Prueba Manuales — Problema 1 (Módulo Financiero)

Se realizaron diez corridas de prueba manuales para comprobar el funcionamiento del programa y verificar que los porcentajes de impuesto (IVA) se apliquen correctamente de acuerdo con el precio base y las condiciones lógicas ingresadas ($p$: credencial de estudiante, $q$: producto educativo).

| Caso | Descripción de la prueba | Precio base | Condición $p$ (Estudiante) | Condición $q$ (Prod. Educativo) | Porcentaje aplicado | Cálculo manual del impuesto | Total esperado |
| :---: | :--- | :---: | :---: | :---: | :---: | :--- | :---: |
| **1** | Ambas condiciones verdaderas | $10,000.00 | 1 (Sí) | 1 (Sí) | 0% | $10,000 × 0.00 = $0.00 | **$10,000.00** |
| **2** | Solamente la condición $p$ es verdadera | $10,000.00 | 1 (Sí) | 0 (No) | 8% | $10,000 × 0.08 = $800.00 | **$10,800.00** |
| **3** | Solamente la condición $q$ es verdadera | $10,000.00 | 0 (No) | 1 (Sí) | 8% | $10,000 × 0.08 = $800.00 | **$10,800.00** |
| **4** | Ambas condiciones falsas | $10,000.00 | 0 (No) | 0 (No) | 16% | $10,000 × 0.16 = $1,600.00 | **$11,600.00** |
| **5** | Equipo de $5,000 con ambas verdaderas | $5,000.00 | 1 (Sí) | 1 (Sí) | 0% | $5,000 × 0.00 = $0.00 | **$5,000.00** |
| **6** | Equipo de $5,000 con una verdadera ($p$) | $5,000.00 | 1 (Sí) | 0 (No) | 8% | $5,000 × 0.08 = $400.00 | **$5,400.00** |
| **7** | Equipo de $8,500 con una verdadera ($q$) | $8,500.00 | 0 (No) | 1 (Sí) | 8% | $8,500 × 0.08 = $680.00 | **$9,180.00** |
| **8** | Equipo de $8,500 con ambas falsas | $8,500.00 | 0 (No) | 0 (No) | 16% | $8,500 × 0.16 = $1,360.00 | **$9,860.00** |
| **9** | Equipo de $12,500 con una verdadera ($p$) | $12,500.00 | 1 (Sí) | 0 (No) | 8% | $12,500 × 0.08 = $1,000.00 | **$13,500.00** |
| **10** | Equipo de $15,000 con ambas falsas | $15,000.00 | 0 (No) | 0 (No) | 16% | $15,000 × 0.16 = $2,400.00 | **$17,400.00** |

## Conclusión de las pruebas

Se plantearon diez casos de prueba utilizando diferentes montos y combinaciones de las condiciones $p$ y $q$. Los resultados esperados permiten comprobar que el programa aplica correctamente las tasas del 0%, 8% y 16%, además de calcular con exactitud el monto del impuesto y el total a pagar[cite: 14].
