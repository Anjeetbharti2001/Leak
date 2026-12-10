public class Res{
  public static void main(String args[]){
    int arr[] = { 5,3,6,1,3};


    int size = 5;
    int delete = 0;

    System.out.print("Before delete arrays element :-");
    for(int i = 0; i<arr.length; i++){
      System.out.print(arr[i] + " ");
    }

    // Delete operation
    for(int i = 0; i<delete; i++){
      arr[i] = arr[i + 1];
    }
    size--;

    System.out.print(", After delete total element :-");
    for(int i = 0; i<size; i++){
      System.out.print(arr[i] + " ");
    }
  }
}