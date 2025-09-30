import java.util.Scanner;

/**
 * Pediremos al usuario 2 numeros cualesquiera
 * Despues le pediremos un simbolo de operación (+, -, *, =)
 * realizaremos la operacion y mostraremos el resultado
 *
 */

public class _7Calculator {
    public static void main(String[] args) {
        calculator();

    }


    private static void calculator() {
        int num1 = askForNumber("Introduce el primer numero: ");
        int num2 = askForNumber("Introduce el segundo numero: ");
        String simbol = askForSimbol("Introduce uno de estos símbolos: +, -, * ó /");
        int resultado = doOperation(num1, simbol, num2);
        System.out.println("Los números son: " + num1 + ", " + num2 + " " + "y el símbolo es: " + simbol);
    }

    private static int doOperation(int num1, String simbol, int num2) {


        return 0;
    }

    private static String askForSimbol(String msg) {
        Scanner input = new Scanner(System.in);
        System.out.println(msg);
        String simbol = input.nextLine();
        return simbol;

    }

    private static int askForNumber(String msg) {
        Scanner sc = new Scanner(System.in);
        System.out.print(msg);
        int num = sc.nextInt();
        return num;
    }

}
