public class Ejercicio3 {
    public static void main(String[] args){
        int n = 5;
        increIterativo(n);
    }

    static void increIterativo(int n){
        for(int i = 1; i <= n; i++){
            System.out.print(i);
        }
        System.out.println();
    }   
}
