public class Ejercicio6 {
    public static void main(String[] args){
        int n = 1234;
        invIterativo(n);
    }

    static void invIterativo(int n){
        while(n > 0){
            System.out.print(n % 10);
            n = n / 10;
        }
    }
}
