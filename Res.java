public class Res{
    public static void main(String args[]){
        int arr[] = {4, 6,7, 6,2, 4,9};

        int newArr[] = new int[arr.length + 1];
        
        for(int i = 0; i<arr.length; i++){
            newArr[i] = arr[i];
        }

        newArr[7] = 10;
        
      

        for(int i=0; i<newArr.length; i++){
            System.out.print(newArr[i] + " ");
        }
    }
}