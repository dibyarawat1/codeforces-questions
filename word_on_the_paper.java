import java.util.*;
public class word_on_the_paper {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
          int t = sc.nextInt();
          while(t > 0){
            
            for(int i = 0 ; i < 8; i++){
                 String s = sc.next();
                for(int j = 0 ; j< 8; j++){
                   
                    char ch = s.charAt(j);
                    
                    if(ch >= 'a' && ch <= 'z'){
                        System.out.print(ch);
                    }
                }
            }
          System.out.println();
            t--;
          }
          sc.close();
    }
}
