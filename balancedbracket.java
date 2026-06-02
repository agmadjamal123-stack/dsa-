import java.util.*;
 public class Main {
   public static void main(String[] args) {
  Scanner scn = new Scanner(System.in);
   String str = scn.nextLine();
   Stack<Character> st = new Stack<>();
     for(int i=0;i < str.length();i++){
        char ch = str.charAt(i);
        if(ch == '(' || ch == '{'|| ch == '['){
          st.push(ch);
        }
        else if(ch == ')'){
         boolean val = handleclosing(st,'(');
         if(val == false){
           System.out.println(val);
         }
        }
        else if(ch == '}'){
          boolean val =  handleclosing(st, '{');
           if(val == false){
           System.out.println(val);
         }
        }
        else if(ch == ']'){
           boolean val = handleclosing(st,'[');
            if(val == false){
           System.out.println(val);
            }
        }
   }
      if(st.size()==0){
           System.out.println(true);
   }
   else{
      System.out.println(false);
   }
  } 
  public static boolean handleclosing(Stack<Character> st, char ch ){
     if(st.size() == 0){
           return false;
          }
          else if(st.peek()!= ch){
            return false;
          }
          else{
            st.pop();
            return true;
          }
  }
}