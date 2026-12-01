public class Res{
    public static void main(String args[]){
        int arr[] = {3,4,5,6,7,8,8};

        int newArr[] = new int[arr.length + 1];

        for(int i = 0; i<arr.length; i++){
            newArr[i] = arr[i];
        }

        newArr[7] = 9;        
        for(int i=0; i<newArr.length; i++){
            System.out.print(newArr[i] + " ");
        }
    }
}