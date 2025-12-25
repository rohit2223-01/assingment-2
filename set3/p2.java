 import java.util.Scanner;

 class p2 {
public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     
     System.out.println("Enter no1 : ");
     int no1 = sc.nextInt();

     System.out.println("Enter no2 : ");
     int no2 = sc.nextInt();

     if(no1<no2){
        System.out.println("Minimum = " +no1);
     }else{
        System.out.println(no2);
     }
}
   

    
}
