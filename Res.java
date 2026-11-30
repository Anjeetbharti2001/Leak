public class Res{
    public static void main(String args[]){
        int arr[] = { 4, 4, 5, 6, 1, 9, 6};

        int newarr[] = new int[arr.length + 1];

        for(int i = 0; i<arr.length; i++){
            newarr[i] = arr[i];
        }
        newarr[4] = 50;

        for(int i=0; i<arr.length; i++){
            System.out.print(newarr[i] + " ");
        }
    }
}