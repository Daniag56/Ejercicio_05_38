import java.util.Scanner;

public class Reloj {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            int altura;

            do {
                System.out.println("Ingrese un número impar mayor que 3: ");
                altura = sc.nextInt();
            } while ((altura % 2 == 0) || (altura < 3));

            for (int i = 0; i < altura; i++) {
                int espacios;
                int asteriscos;

                if (i <= altura / 2) {
                    espacios = i;
                    asteriscos = altura - 2 * i;
                } else {
                    espacios = altura - i - 1;
                    asteriscos = 2 * (i - altura / 2) + 1;
                }

                
                for (int j = 0; j < espacios; j++) {
                    System.out.print(" ");
                }

                
                for (int j = 0; j < asteriscos; j++) {
                    System.out.print("*");
                }

                System.out.println();
            }
        }
    }
}
