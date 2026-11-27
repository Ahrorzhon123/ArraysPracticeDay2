public class arrays6 {
    public static void main(String[] args){
        int [] arr = {15,  8, 20, 15, 30,  2, 17, 10};
        int count = 0;

        System.out.print("Arrays: ");
        for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        for (int i = 1; i < arr.length; i++){
            if (arr[i] > arr[0]){
                count++;
            }
        }

        System.out.println("Elements greater than " +arr[0]+ " is: " + count);
    }
}
