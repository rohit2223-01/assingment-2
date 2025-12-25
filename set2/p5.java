import java.util.Scanner;
class p5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter No1 : ");
        int no1 =sc.nextInt();
        System.out.println("Enter No2 : ");
         int no2 =sc.nextInt();
        
         if(no1>no2){
            System.out.println("Maximum = " +no1);
         }else{
            System.out.println("Maximum = " +no2);
         }
    }
    
}
