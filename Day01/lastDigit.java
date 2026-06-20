import java.util.Scanner;


public class lastDigit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Last digit of "+n+" is "+(n%10));
    }
    
}
