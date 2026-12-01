import java.util.Scanner;

public class Ejercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[7];

        for (int i = 0; i < 7; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 6; j++) {
                if (numeros[j] < numeros[j + 1]) {
                    int aux = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = aux;
                }
            }
        }

        System.out.println("Numeros ordenados de mayor a menor:");

        for (int i = 0; i < 7; i++) {
            System.out.println(numeros[i]);
        }

        sc.close();
    }
}