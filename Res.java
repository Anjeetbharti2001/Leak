public class Res{
    public static void main(String args[]){
        int arr[][] = {{10,20},
                       {30,40}
                    };

        for(int i = 0; i<2; i++){
            for(int j = 0; j<2; j++){
                System.out.print(arr[0][1] + " ");
            }
            System.out.println(arr.length);
        }
    }
}