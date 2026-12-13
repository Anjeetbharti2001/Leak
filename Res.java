public class Res{
    public static void main(String args[]){
        
        int arr[] = {5,7,2,3,6};

        int size = 5;

        int delete = 0;
       System.out.print("no detele print : -");
        for(int i = 0; i<size; i++){
            System.out.print(arr[i] + " ");
        }
    
        // Delete operation
        for(int i = delete; i<size -1; i++){
            arr[i] = arr[i + 1];

        }
        size--;
        System.out.print(", Delete then print element : - ");
        for(int i = 0; i<size; i++ ){
            System.out.print(arr[i] + " ");
        }

    }
}