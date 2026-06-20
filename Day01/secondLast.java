import java.util.Scanner;
public class secondLast {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Second last of "+n+" is "+n/10%10);
    }
    
}
