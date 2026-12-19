import java.util.*;
public class Res{
    public static void main(String args[]){
        Stack<Integer> s = new Stack<>();

        //Push element onto the stack
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);

        // Pop element from the stack
        
        while(!s.isEmpty()){
            System.out.print(s.pop() + " ");
        }
    }
}