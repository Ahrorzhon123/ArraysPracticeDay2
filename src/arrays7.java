public class arrays7 {
    public static void main(String[] args) {
        int[] arr = {2, 6, 3, 9, 4, 1, 67, 45};

        System.out.print("Array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                count++;
            }
        }

        int[] evens = new int[count];
        int k = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evens[k] = arr[i];
                k++;
            }
        }

        System.out.print("Even numbers: ");
        for (int i = 0; i < evens.length; i++) {
            System.out.print(evens[i] + " ");
        }
        System.out.println();
    }
}