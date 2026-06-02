import java.io.*;
import java.util.*;
 public class Main {
   public static void main(String[] args) {
    Scanner scn = new Scanner(System.in);
    int n = scn.nextInt();
    int[] a = new int[n];
    for(int i = 0;i<a.length;i++){
       a[i] = scn.nextInt();
    }
    int[] nge = solve (a);
    display(nge);
   }
    public static int[] solve(int[] a){
    Stack<Integer> st = new Stack<>();
      st.push(0);
   for(int i = 1;i<a.length;i++){
     while(st.size() > 0 && a[i] > a[st.peek()] ){
       int pos = st.peek();
       nge[pos] = a[i];
       st.pop();
     }
     st.push(i);
   }
   while(st.size()>0){
     int pos = st.peek();
     nge[pos]= -1;
     st.pop();
   }
   return nge;
  } 
}