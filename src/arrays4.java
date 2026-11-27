public class arrays4 {
    public static void main(String[] args) {
        int[] arr = {12, 3, 25, 3, 8, 40, 3};
        int min = arr[0];
        int minIndex = 0;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
                minIndex = i;
            }
        }

        System.out.println("Smallest value: " + min);
        System.out.println("Index of first occurrence: " + minIndex);
    }
}
