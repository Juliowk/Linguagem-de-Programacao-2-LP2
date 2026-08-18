
public class App {

    public static void main(String[] args) {

    }
}

/*
 * Ex 02
 * 
 * 
 * import java.util.Scanner;
 * 
 * public class App {
 * 
 * public static void main(String[] args) throws Exception {
 * Scanner scanner = new Scanner(System.in);
 * 
 * int operator;
 * 
 * do {
 * int a = chooseNumber("a", scanner);
 * int b = chooseNumber("b", scanner);
 * 
 * header();
 * 
 * operator = getOperator(scanner);
 * operation(a, b, operator);
 * 
 * } while (operator != 0);
 * 
 * }
 * 
 * public static void header() {
 * System.out.println("1 - Soma; ");
 * System.out.println("2 - Subtração;");
 * System.out.println("3 - Divisão;");
 * System.out.println("4 - Multiplicação;");
 * System.out.println("0 - Sair;");
 * }
 * 
 * public static int chooseNumber(String letter, Scanner scanner) {
 * System.out.print("Choose the number " + letter.toUpperCase() + " : ");
 * return scanner.nextInt();
 * }
 * 
 * public static int getOperator(Scanner scanner) {
 * System.out.print("Choose de operation: ");
 * return scanner.nextInt();
 * }
 * 
 * public static void operation(int a, int b, int op) {
 * switch (op) {
 * case 1:
 * System.out.println(a + " + " + b + " = " + (a + b) + "\n");
 * break;
 * 
 * case 2:
 * System.out.println(a + " - " + b + " = " + (a - b) + "\n");
 * break;
 * 
 * case 3:
 * System.out.println(a + " / " + b + " = " + (a / b) + "\n");
 * break;
 * 
 * case 4:
 * System.out.println(a + " x " + b + " = " + (a * b) + "\n");
 * break;
 * 
 * case 0:
 * System.out.println("Saindo.");
 * break;
 * default:
 * System.out.println("Invalido." + "\n");
 * break;
 * }
 * }
 * }
 */

/*
 * Ex 01
 * 
 * import java.util.Scanner;
 * 
 * public class App {
 * public static void main(String[] args) throws Exception {
 * Scanner scanner = new Scanner(System.in);
 * int[] array = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
 * 
 * System.out.print("Procure o item: ");
 * int search = scanner.nextInt();
 * 
 * for (int item : array) {
 * if (item == search) {
 * System.out.println(search + " encontrado!");
 * 
 * scanner.close();
 * return;
 * }
 * }
 * 
 * System.out.println(search + " não encontrado!");
 * scanner.close();
 * }
 * }
 */