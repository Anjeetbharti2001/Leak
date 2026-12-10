public class Res{
  public static void main(String args[]){
    int arr[] = {5,6,7,8};

    int size = 4;
    int index = 3;

    System.out.print("Before delete:-");

    for(int i = 0; i<size; i++){
      System.out.println(arr[i] + " ");
    }

    //delete operation
    for(int i=index; i< size -1; i++){
      arr[i] = arr[i + 1];
    }
    size--;

    System.out.println("After Delete:- ");
    for(int i = 0; i< size; i++){
      System.out.println(arr[i] + " ");
    }
  }
}