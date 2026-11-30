public class Res{
    public static void main(String args[]){
        int arr[] = {4, 6,3,5,2,8};

        // int newArr[] = new int[arr.length + 1];

        // for(int i=0; i<arr.length; i++){
         //   newArr[i] = arr[i];
       // }

       int newArr[] = new int[arr.length + 1];

       for(int i = 0; i<arr.length; i++){
        newArr[i] = arr[i];
       }

       newArr[6] = 9;

        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }
}