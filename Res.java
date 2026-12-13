public class Res{
    public static void main(String args[]){
        int arr[] = { 4,6,7,8};

        int size = 3;
        int delete = 1;

        System.out.print("Before delete element arrays element :- ");
        for(int i = 0; i< size; i++){
            System.out.print(arr[i] + " ");
        }
        
        // Delete operation
        for(int i = delete; i< size; i++){
            arr[i] = arr[i + 1];
        }
        size--;

        System.out.print(", After delete print arrays element: ");

        for(int i = 0; i < size; i++){
            System.out.print(arr[i] + " ");
        }
    
    }
}