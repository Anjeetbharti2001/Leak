public class Res{
  public static void main(String args[]){
    int arr[] = {4,5,6};

    int arr1[] = new int[arr.length + 1];

    for(int i = 0; i<arr.length; i++){
      arr1[i] = arr[i];
    }

    arr1[3] = 7;

    for(int i= 0; i<arr1.length; i++){
      System.out.print(arr1[i] + " ");
    }
    System.out.println();
  }
}