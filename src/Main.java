import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un numero: ");
        int n = sc.nextInt();

        if (n > 100 && n <= 200) {
            System.out.println("El número SÍ está entre 100  y 200");
        }
        else  {
            System.out.println("El número NO está entre 100 y 200");
        }
    }
}