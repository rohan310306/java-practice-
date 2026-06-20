import java.util.Scanner;
public class Uptoprime {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        Boolean isPrime = true;
        if(n<1)
            isPrime = false;
        for(int i=2;i<=n;i++){
            isPrime=true;
            for(int j=2;j<i;j++){
                if(i%j==0){
                    isPrime=false;
                    break;
                }
                
            }
            if(isPrime){
                System.out.print(i+" ");
            }

        }
    }
    
}
