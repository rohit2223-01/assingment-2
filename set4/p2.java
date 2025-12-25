 import java.util.Scanner;
 class p2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter No1");
        int a =sc.nextInt();
        System.out.println("Enter No2");
        int b =sc.nextInt();

        int fact =1;
        for(int i=a; i<=b ; i++){
            fact= fact *i;
            System.out.println(i + "! = " + fact);

        }
    } 
    
}
