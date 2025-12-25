import java.util.Scanner;

public class p1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number : ");
        int No=sc.nextInt();
        int sum = 0;
    
        for(int i = 1;i<=No/2;i++ ){
        if(No%i==0){
            sum=sum+i;
        }
        }
        if(sum==No && No !=0){
            System.out.println(+No +  " is perfect no");

        }else{
            System.out.println(+No +  " is not a perfect no");
        }
    }
    
}
