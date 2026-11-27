public class arrays2 {
    public static void main(String[] args){
        int [] arr = {-2, -4, 5, 8, -12, 3, 4, -12, 8, 100};
        int sum = 0;

        for (int i = 0; i < arr.length; i++){
            if (arr[i] > 0){
                sum += arr[i];
            }
        }
        System.out.println("the sum of positive numbers on arrays: " + sum);
    }
}
