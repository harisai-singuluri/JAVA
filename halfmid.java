public class halfmid {
    public static void main(String[] args) {
        int n = 5; // Number of rows

        for (int line = 1; line <= n; line++) {
            for (int j = 1; j <= line; j++) {
                System.out.print(j);
            }
            System.out.println(); // Move to next line
        }
    }
}
