import java.util.Scanner;

class p1{ 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Min = ");
        int Min = sc.nextInt();

        System.out.println("Max = ");
        int Max = sc.nextInt();

        for(int i = Min; i <= Max; i++ ){
            if(i%2==0){
                System.out.print(i+ " ");
            }
        }
}
}