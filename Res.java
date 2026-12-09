public class Res{
  public static void main(String args[]){
    int arr[] = { 5,6,7,4};

    // Add New Element of arrays
    int arr1[] = new int[arr.length+ 1];

    for(int i = 0; i<arr.length; i++){
      arr1[i] = arr[i];
    }

    arr1[4] = 5;

    for(int i = 0; i<arr1.length; i++){
      System.out.print(arr1[i] + " ");
    }
    System.out.println();
  }
}