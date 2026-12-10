public class Res{
  public static void main(String args[]){
    int arr[] = { 6,7,8,25,6,7};


    int size = 6;
    int delete = 3;

    for(int i = delete; i <size - 1; i++){
     arr[i] = arr[i + 1];
    }
    size--;

    System.out.print("Delete array element :- ");
    for(int i = 0; i<size; i++){
      System.out.print(arr[i] + " ");
    }
  }
}