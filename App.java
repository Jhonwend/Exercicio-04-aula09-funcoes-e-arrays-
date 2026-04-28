//Nome: Jonathan Espindola
//Matrícula: 1252211620392

public class App {

    public static int contarPares(int[] numeros) {
        int contador = 0;
        for (int i = 0; i < numeros.length; i++) {
           if (numeros[i] % 2 == 0) {
            contador++;
           }
        }
        return contador;

    }

    public static void main(String[] args) throws Exception {
        int[] valores = {13, 58, 46, 4, 9};
        int resultado = contarPares(valores);

        System.out.println("Quantidade de pares: " + resultado);

    }
}
