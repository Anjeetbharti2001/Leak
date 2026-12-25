public class Res{
  public static void main(String args[]){
    int arr1[] = {3,5,7,8,8};
    

    // update value of element 

      //  arr1[4] = 9;

      int arr[] = new int[arr1.length + 1];

       arr1[4] = 7;

      for(int i = 0; i<arr1.length; i++){
        arr[i] = arr1[i];
      }
      //new element add
     

    for(int i = 0; i<arr.length; i++){
      System.out.print(arr[i] + " ");
    }
  }
}