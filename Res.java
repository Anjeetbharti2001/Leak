public class Res{
    public static void main(String args[]){
        int arr[] = {3,5,3,6};

        int arr1[] = new int[arr.length +  1];

        arr1[4] = 9;

        for(int i = 0; i<arr.length; i++){
            arr1[i] = arr[i];
        }
      
        for(int i = 0; i<arr1.length; i++){
            System.out.print(arr1[i] + " ");
        }

    }
}