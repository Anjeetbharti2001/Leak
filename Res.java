public class Res{
    public static void main(String args[]){
        int arr[] = { 4,5,6,7,62,9,7,3};
        int sum = 0;

        for(int i = 0; i<arr.length; i++){
           sum += arr[i];
          
        }
         System.out.print("Total sum of element :- " + sum);
    }
}