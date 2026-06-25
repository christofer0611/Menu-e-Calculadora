import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o número que deseja multiplicar:");
        int N = sc.nextInt();

        int M = 0;

        System.out.println("Digite até qual número quer que a tabuada vá:");
        int limite = sc.nextInt();

        System.out.println("Tabuada do " + N + " de 0 até " + limite + ":");


        while( M <= limite){
            int resultado = N * M;
            System.out.println(N + "x" + M + "=" + resultado);
            M++;
        }
        sc.close();
    }
}
