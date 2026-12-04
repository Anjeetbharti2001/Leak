public class Res{
    public static void main(String args[]){
       int arr[] = {4,5,6,7};

       // add new element
       int newArr[] = new  int[arr.length + 1];

       for(int i = 0; i<arr.length; i++){
         newArr[i] = arr[i];
       }

      newArr[4] = 9;

       for(int i = 0; i<newArr.length; i++){
        System.out.print(newArr[i] + " ");
       }
    }
}