import java.util.*;
public class And_then_there_were_k {
   public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
      int t = sc.nextInt();
      int ans= 0 ; 
      while(t > 0){
        int n  = sc.nextInt();
        while(n != 0){
            ans = (n-1);
            n =  n & ans;
        }
        System.out.println(ans);
        t--;
      }
      sc.close();
   } 
}
