public class nonRepDig {
    public static void main(String[] args) {
        int n=112234566;
        int count =0;
        int temp=n;
        for(int i=0;i<=9;i++){
            int tcount=0;
            temp=n;
        while(temp>0){
            int dig=temp%10;
          if(dig==i){
            tcount++;
          }
          temp /=10;
        }
        if(tcount==1){
            count++;
            System.out.print(i);
        }
        }
        System.out.println(count);

    }
    
}
