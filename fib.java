import java.util.Scanner;
public class fib {
    public static void main(String[] args){
        Scanner Sc = new Scanner(System.in);
        int n= Sc.nextInt();
        int a=0;
        int b=1;
        for(int i=1;i<=n;i++){
            System.out.print(a+" ");
            int c=a+b;
            a=b;
            b=c;
        }
    }
    
}
