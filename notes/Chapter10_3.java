import java.util.Scanner;

public class Chapter10_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("パンツの名前を入力してください: ");
        String name = scanner.nextLine();
        System.out.print("色を入力してください: ");
        String color = scanner.nextLine();
        System.out.print("見た目を入力してください: ");
        String looks = scanner.nextLine();

        Chapter10_2 obj = new Chapter10_2(name, color, looks);
        obj.printData();
    }
}
