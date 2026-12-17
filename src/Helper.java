public class Helper {
    public static int numCaracter(String palabra) {
        return(palabra.length());
    }


    public static int numVocal(String palabra) {
        int vocales = 0;
        for (char letra : palabra.toLowerCase().toCharArray()) {
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                vocales++;
            }
        }
        return(vocales);
    }


    public static int numCons(String palabra) {
        int consonante = 0;
        for (char letra : palabra.toLowerCase().toCharArray()) {
            if (letra != 'a' && letra != 'e' && letra != 'i' && letra != 'o' && letra != 'u' && letra >= 97 && letra <= 122) {
                consonante++;
            }
        }
        return(consonante);
    }


    public static int numPalabras(String palabra) {
        int palabras = 1;
        for (char letra : palabra.toCharArray()) {
            if (letra == ' ') {
                palabras++;
            }
        }
        return(palabras);
    }


    public static boolean contPalabra(String palabra, String buscaPalabra) {

        return(palabra.toLowerCase().contains(buscaPalabra.toLowerCase()));
    }
}
