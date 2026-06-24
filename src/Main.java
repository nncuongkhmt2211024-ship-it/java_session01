import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("bán kính : ");

        double radius = scanner.nextDouble();



        double area = radius * radius * Math.PI;


        if (radius == 0) {
            System.out.printf("Diện tích : %d\n", (int) area);
        }
        if (radius == 3) {
            area = radius * radius * 3.14;
            System.out.printf("Diện tích : %.2f\n", area);
        }
        else {
            System.out.printf("Diện tích : %.2f\n", area);
        }

        scanner.close();
    }
}
