import java.util.*;

public class Res{
    public static void main(String args[]){
        LinkedList<Integer> list = new LinkedList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        
        // Update value
        // list.set(1,40);

        //delete (remove)
        list.remove(2);
        System.out.println(list);
    }
}