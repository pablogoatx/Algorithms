public class Ejercico4 {
    public static void main(String[] args){
        int n = 5;
        decreIterativo(n);
    }

    static void decreIterativo(int n){
        for(int i = n; i > 0; i--){
            System.out.print(i);
        }
        System.out.println();
    }
}
