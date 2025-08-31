public class iseven {
    public static boolean isEven(int a) {
        return a % 2 == 0;
    }

    public static void main(String[] args) {
        int x = 24;
        System.out.println("Is " + x + " even? " + isEven(x));
        System.out.println("Original x = " + x); // Still 24, no change
    }
}
