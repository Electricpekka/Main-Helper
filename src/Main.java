import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Escribe una palabra o frase:");
        String palabra = sc.nextLine();

        System.out.printf("Numero de caracteres: %d%n", Helper.numCaracter(palabra));
        System.out.printf("Numero de vocales: %d%n", Helper.numVocal(palabra));
        System.out.printf("Numero de consonantes: %d%n", Helper.numCons(palabra));
        System.out.printf("Numero de palabras: %d%n", Helper.numPalabras(palabra));

        System.out.println("Busca una palabra:");
        String buscaPalabra = sc.nextLine();

        System.out.println(Helper.contPalabra(palabra, buscaPalabra));
    }
}
