
public class Ejercicio2 {

    // Método recursivo para contar dígitos de un número
    static int digi(int num){
        // Caso base: si el número es 0 o negativo, no hay más dígitos
        if(num <= 0)
            return 0;
        // Llamada recursiva: contamos 1 dígito + los dígitos del número dividido entre 10
        return 1 + digi(num / 10);
        // Cada llamada reduce el número dividiéndolo entre 10 → logaritmo base 10
    }

    public static void main(String[] args){
        int n = 1111;
        System.out.println(n + " tiene " + digi(n) + " dígitos"); // Resultado esperado: 4
    }
}

/*
Explicación de Big O:

- Temporal: O(log n)
  - Justificación: cada llamada divide num entre 10.
  - La cantidad de veces que podemos dividir n entre 10 hasta llegar a 0 ≈ log10(n).
  - Por ejemplo, n = 1000 → 4 llamadas (1000 → 100 → 10 → 1 → 0)

- Espacial: O(log n)
  - Cada llamada se guarda en la pila.
  - Número máximo de llamadas simultáneas ≈ log10(n) → O(log n) de memoria.

- Nota: logaritmo significa que aunque n crezca mucho, el número de operaciones crece muy lentamente.
*/

