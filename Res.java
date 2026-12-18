public class Res{
    public static void main(String args[]){
        int arr[][] = {{4,5,6,7},{4,2,4,2},{3,2,4,2}};

        for(int i = 0; i<3; i++){
            for(int j = 0; j<4; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}