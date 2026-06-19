import java.util.Scanner;
public class checkMul {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers to check if first is multiple of second");
        int m = sc.nextInt();
        int n = sc.nextInt();
        if(m%n==0){
            System.out.println(m+" is a multiple of "+n);
        }
        else{
            System.out.println(m+" is not a multiple of "+n);
        }
    }
    
}
