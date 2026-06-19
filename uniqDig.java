public class uniqDig {
    public static void main(String[] args) {
        int n=1123345561;
        int count =0;
        int temp=n;
        while(temp>0){
            int d=temp%10;
            int num =temp/10;
            boolean f = false;

            while(num>0){
                if(num%10==d){
                    f=true;
                    break;
                }
                num /=10;

            }
            if(!f){
                count++;

            }
            temp /=10;
        }
        System.out.println(count);
    }
}
