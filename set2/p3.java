import java.util.Scanner;

class p3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter No :");
        int No =sc.nextInt();
       
         
        for(int i =1; i<=No;i++){
            if(i%2==0){
               int Cube =i*i*i;
               int Square = i*i;
                System.out.println("cubes of " + i + " : " + Cube + "c sqaure of " + i + " : " + Square );
            
            }
         }
    }
    
}
