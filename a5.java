import java.util.Scanner;

public class a5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite numero de tres casas: ");
        int a = sc.nextInt();
        int d = (a / 10) % 10;
        System.out.println("Algarismo da casa das dezenas: " + d);
        sc.close();
    }
}
