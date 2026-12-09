public class Res{
  public static void main(String args[]){
    int arr[] = { 5,6,7,4};

    int size = 4;

    int index = 0;

    System.out.print("Before Delete:-");

    for(int i = 0; i< size; i++){
      System.out.print(arr[i] + " ");
    }

    //delete operation

    for(int i = index; i<size-1; i++){
      arr[i] = arr[i + 1];
    }

    size--;

    System.out.print("after Delete:-");
    for(int i = 0; i<size; i++){
      System.out.print(arr[i] + " ");
    }
  }
}