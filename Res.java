import java.util.*;
public class Res{
    public static void main(String args[]){
        LinkedList<String> list = new LinkedList<>();

        // Adding elements
        list.add("B");
        list.addFirst("A");
        list.addLast("C");
        list.add(1,"X");

        //Accessing Elements
        System.out.println("First:" + list.getFirst());//A
        System.out.println("Index 2: " + list.get(2));//B

        // Removing Elements
        list.removeFirst();
        list.remove("X");

        System.out.print(list);//output: [B,C]

    }
}