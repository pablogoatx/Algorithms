
public class Ejercicio5 {

    // Método recursivo para calcular base^exp
    static int poten(int base, int exp){
        // Caso base: cualquier número elevado a 0 es 1
        if(exp == 0) 
            return 1;
        // Caso base: si exp = 1, devolvemos la base
        else if(exp == 1)
            return base;
        else
            // Llamada recursiva: multiplicamos la base por base^(exp-1)
            return base * poten(base, exp - 1);
            // Cada llamada reduce exp en 1 hasta llegar a 0
    }

    public static void main(String[] args){
        int base = 2;
        int exp = 3;
        System.out.println(base + " elevado a " + exp + " = " + poten(base, exp)); // Resultado esperado: 8
    }
}

/*
Explicación de Big O:

- Temporal: O(exp)
  - Justificación: cada llamada reduce exp en 1.
  - Si exp = 3 → llamadas: poten(3), poten(2), poten(1) → 3 llamadas.
  - Si exp aumenta, el número de operaciones crece linealmente → O(exp).

- Espacial: O(exp)
  - Cada llamada se guarda en la pila hasta llegar al caso base.
  - Memoria máxima usada ≈ exp → O(exp).

Resumen:
- O(f(n)) nos ayuda a predecir cómo crece el tiempo de ejecución y la memoria cuando la entrada aumenta.
- En este ejemplo, f(n) = exp, porque el número de operaciones depende directamente del exponente.
*/

