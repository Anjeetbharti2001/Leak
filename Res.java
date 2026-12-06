public class Res{
  public static void main(String args[]){
    int arr[][] = {
      {1,3,5,6},
      {5,6,7,7},
      {4,5,6,7}

    };

    // Loop through row 
    for(int i = 0; i<arr.length; i++){
      //Loop througth columns
      for( int j = 0; j <arr[i].length; j++){
        System.out.print(arr[i][j] + " ");
      }
      System.out.println();
    }
  }
}