import java.util.Scanner;

class p2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter no1 :");
        int no1 =sc.nextInt();
        System.out.println("Enter no2 :");
        int no2 =sc.nextInt();
        int temp;
       System.out.println("Before Swap : " +no1+ " " +no2);
            temp=no1;
            no1=no2;
            no2=temp;
        System.out.print("After Swap : " +no1+ " " +no2);
        }

    }
    

