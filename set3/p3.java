 import java.util.Scanner;

 class p3 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Distance = ");
        double distance = sc.nextDouble();

        System.out.println("Time = ");
        double time = sc.nextDouble();

        double velocity = distance/time;

        System.out.println("Velocity = "+ velocity + "m/s");

        
    }
}
