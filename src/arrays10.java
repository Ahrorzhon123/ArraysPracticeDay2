public class arrays10 {
    public static void main(String[] args){
        int [] [] arr = {
                {0,5,9},
                {0,3,0},
                {5,8,0}
        };

        int zero = 0;

        System.out.println("Matrix: ");
        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr.length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < arr.length; i++){
            for (int j = 0; j < arr.length; j++){
                if (arr[i][j] == 0){
                    zero++;
                }
    }
}
        System.out.println("Zeros: " + zero);
    }
}
