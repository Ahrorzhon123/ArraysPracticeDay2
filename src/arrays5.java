public class arrays5 {
    public static void main(String[] args){
        int [] arr = {3, 5, 6, 7, 3, 7, 2, 6};
        System.out.print("Original: ");
        for (int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.print("Added 5: ");
        for (int i = 0; i < arr.length; i++){
            arr[i] += 5;
            System.out.print(arr[i] + " ");
        }
    }
}
