 import java.util.Scanner;
 class p3 {
    //Implement Ohm’s Law. V = I * R
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("current = ");
        double current = sc.nextInt();

        System.out.println("resistance = ");
        double resistance = sc.nextInt();
        
        double voltage = current*resistance;

        System.out.println("voltage ="+ voltage );
    } 
}
