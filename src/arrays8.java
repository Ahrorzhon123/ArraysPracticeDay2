public class arrays8 {
    public static void main(String[] args) {
        int[] temps = {18, 20, 22, 19, 21, 24, 16};
        int sum = 0;

        for (int i = 0; i < temps.length; i++) {
            sum += temps[i];
        }

        double average = (double) sum / temps.length;

        int above = 0;
        for (int i = 0; i < temps.length; i++) {
            if (temps[i] > average) {
                above++;
            }
        }

        System.out.println("Average: " + average + "; above: " + above);
    }
}