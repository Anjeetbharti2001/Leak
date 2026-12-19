import java.util.*;

public class Res{
    public static void main(String args[]){
        Queue<String> queue = new ArrayDeque<>();

        // add element to the back of the queue
        queue.offer("Customer 1");
        queue.offer("customer 2");
        queue.offer("customer 3");

        // View the front element without removing it (customer 1)
    //     System.out.println("Next up : " + queue.peek());


      // Remove and return the front element ("Customer 1")
        // System.out.println("Serving: " + queue.poll());

         // Remaining queue: [Customer 2, Customer 3]
        System.out.println("Remaining: " + queue);

     }
}
