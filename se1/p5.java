import java.util.Scanner;

class p5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number: ");
        int num = sc.nextInt();

        System.out.print("Perfect Divisors of " + num + " are: ");

        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                System.out.print(i + " ");
            }
        }
    }
}