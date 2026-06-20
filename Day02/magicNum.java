import java.util.Scanner;
public class magicNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num =n;
        
        while (num>9) {
            int a=0;
        while(num>0){
            a = num%10;
            num /=10;
        }
        num =a;
    }
        System.out.println(num);
        if(num==1){
            System.out.println("magic number");
        }
        else{
            System.out.println("not a magic number");
        }
    }
    
}
