public class nestedloops {
    public static void main(String[] args){
        int[] arr = {2,3,4,5};
        int n = arr.length;
for (int i = 0; i < n; i++) {
    System.out.println("Start i = " + i);
    for (int j = i; j < n; j++) {
        System.out.println("   j = " + j);
    }
    System.out.println("End i = " + i);
}

    }
}
