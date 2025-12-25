import java.util.Scanner;
class p3 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println( "Enter Number :");
    int num =sc.nextInt();
    int cube = 0;
    int square = 0;
    for(int i = 1 ; i <= num ;i++ ){
        if (i%2==1){
            cube= i*i*i;
            square= i*i;
            System.out.println("cube of " + i + " : "+ cube +" square of " + i + ":"  + square );
        }
    }
}
}
