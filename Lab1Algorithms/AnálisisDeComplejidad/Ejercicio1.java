public class Ejercicio1 {

    // Método recursivo para sumar números del 1 al n
    static int sum(int n){
        // Caso base: si n es 1, devolvemos 1
        if(n == 1)
            return 1; // Esta línea termina la recursión
        else
            // Llamada recursiva: sumamos n + suma de los anteriores
            return n + sum(n - 1);
            // Cada vez que llamamos a sum(n-1), Java guarda el estado actual en la pila (stack)
            // Esto sigue hasta llegar al caso base
    }

    public static void main(String[] args){
        System.out.println(sum(4)); // Resultado esperado: 10
    }
}

/*
Explicación de Big O:

- Notación O(f(n)): describe cómo crece el tiempo de ejecución del algoritmo 
  a medida que el tamaño de la entrada n aumenta, ignorando constantes y términos menores.

- Temporal: O(n) 
  - Justificación: cada llamada recursiva reduce n en 1, hasta llegar a 1.
  - Por ejemplo, para n = 4, hacemos sum(4), sum(3), sum(2), sum(1) → 4 llamadas.
  - Si n aumenta, el número de llamadas crece linealmente con n → O(n).

- Espacial: O(n) 
  - Cada llamada se guarda en la pila hasta llegar al caso base.
  - La pila tendrá como máximo n elementos → O(n) de memoria usada.

Resumen:
- O(n) significa "crecimiento lineal": si n se duplica, el tiempo y memoria aproximados también se duplican.
*/