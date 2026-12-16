public class Res{
    public static void main(String args[]){
        int arr[] = { 3,5,1,4,5,6,1,5,6};

        int key = 0;
        boolean found = false;

        for(int i = 0; i<arr.length; i++){
            if(arr[i] == key){
                System.out.println("Element found at index : - " + i);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.print("Element not found");
        }
    }
}