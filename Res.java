public class Res{
  public static void main(String args[]){
    int arr[] = {5,6,2,6};

      int size= 4;

    int deleteIndex = 0;


    System.out.println("Before Delete:- ");

  
    for(int i = 0; i<size; i++){
      System.out.println(arr[i] + " ");
    }
    //Delete operation 
    for(int i = deleteIndex; i< size-1; i++){
      arr[i] = arr[i + 1];
    }
    size--;
    System.out.println("After Delete: " );

    for(int i = 0; i < size; i++){
      System.out.println(arr[i]);
    }
  }
}