public class App {
    public static void main(String[] args) throws Exception {
        int[] numeros = new int[100];

        for(int i = 0; i < numeros.length; i++){
            numeros[i] = (int) (Math.random()*501);
        }

        System.out.println("Array generado:");
        for(int n : numeros){
            System.out.print(n + " ");
        }

        boolean Maximo = Math.random() < 0.5;

        System.out.println("\nElección automática: " + (Maximo ? "máximo" : "mínimo"));

        int desataca = numeros[0];

        if (Maximo) {
            for( int n : numeros){
                if (n > desataca) {
                    desataca = n;
                }
            }
        }else{
            for(int n : numeros){
                if (n < desataca) {
                    desataca = n;
                }
            }
        }

        System.out.println("Array con el número destacado:");
        for(int n : numeros){
            if (n == desataca) {
                System.out.print("**"+ n +"** ");
            }else{
                System.out.print(n + " ");
            }
        }
    }
}
