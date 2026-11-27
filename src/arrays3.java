import java.util.Scanner;
public class arrays3 {
    public static void main(String[] args){
        int [] arr = new int [7];
        int count = 0;

        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < arr.length; i++){
            System.out.println("Enter the " + (i + 1) + " number: ");
            arr[i] = scanner.nextInt();

        }

        for (int i = 0; i < arr.length; i++){
            if (arr[i] >= 10 && arr[i] <= 20){
                count++;

            }
        }

        System.out.println("Numbers from 10 to 20: " + count);
    }
}
