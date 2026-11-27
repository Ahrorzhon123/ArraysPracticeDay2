public class arrays9 {
    public static void main(String[] args){
        int [] [] arr = {
                {1,2,3},
                {4,5,6}
        };
        System.out.println("2x3 Matrix: ");
        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
