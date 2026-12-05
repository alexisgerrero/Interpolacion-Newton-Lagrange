# Interpolación: Lagrange vs. Diferencias Divididas de Newton

Práctica de la unidad 5 — SCC-1017 Métodos Numéricos
Instituto Tecnológico Superior de Xalapa — Ingeniería en Sistemas Computacionales

## Descripción
Proyecto en Java que implementa dos métodos de interpolación polinomial y los compara:
- `InterpolacionLagrange.java`: polinomio de Lagrange.
- `InterpolacionNewton.java`: diferencias divididas de Newton (imprime la tabla).
- `Main.java`: prueba con f(x) = ln(x), nodos 1..5, evaluación en x = 2.5, y una segunda prueba agregando el nodo x = 6.

## Requisitos
- Java JDK 11 o superior (probado con JDK 21)
- Cualquier IDE (NetBeans, IntelliJ, Eclipse, VS Code) o terminal

## Ejecución rápida
```bash
mkdir bin
javac -d bin src/interpolacion/*.java
java -cp bin interpolacion.Main
```

## Línea completada en Lagrange
```java
termino *= (xEval - x[j]) / (x[i] - x[j]);
```

## Autor
Nombre del alumno — Número de control
