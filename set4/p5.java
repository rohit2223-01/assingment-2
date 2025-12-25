import java.util.Scanner;

class p5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int no1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int no2 = sc.nextInt();

        System.out.print("Enter third number: ");
        int no3 = sc.nextInt();

        int min;

        if (no1 <= no2 && no1 <= no3) {
            min = no1;
        } else if (no2 <= no1 && no2 <= no3) {
            min = no2;
        } else {
            min = no3;
        }

        System.out.println("Minimum = " + min);
    }
}
