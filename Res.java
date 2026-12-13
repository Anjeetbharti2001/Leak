public class Res {
    public static void main(String args[]){
    int arr[] = { 3, 5,6,7};


    System.out.print("Without update print arrays element :- ");
    for(int i = 0; i<arr.length; i++){
        System.out.print(arr[i] + " ");
    }
     // add new arrays element 
     int arr1[] = new int[arr.length + 1];

     arr1[4] = 8;

     for(int i = 0; i<arr.length; i++){
        arr1[i]   =  arr[i] ;
     }

     System.out.print(", updated print arrays element :-");
      for(int i = 0; i<arr1.length; i++){
        System.out.print(arr1[i] + " ");
      }
    }
}
