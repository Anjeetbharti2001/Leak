public class Res{
    public static void main(String args[]){
        int arr[] = { 5, 8, 10, 20};

        int newArr[] = new int[arr.length + 1];

        for(int i = 0; i<arr.length; i++){
            newArr[i] = arr[i];
        }

         newArr[4] = 25;

        for(int i = 0; i<newArr.length; i++){
            System.out.print(newArr[i] + " ");
        }
    }
}