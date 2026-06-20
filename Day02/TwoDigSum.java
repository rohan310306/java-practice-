public class TwoDigSum {
    public static void main(String[] args) {
        int n = 6928;
        
        while(n>100){
            String s =String.valueOf(n);
              int temp =0;
              for(int i=0;i<s.length()-1;i++){
                int a =s.charAt(i)-'0';
                int b=s.charAt(i+1)-'0';
                temp = temp*10 + Math.abs(a-b);

              }
              n = temp;
              
        }
        System.out.println(n);
        
    }
    
}
