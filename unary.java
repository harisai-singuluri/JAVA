public class unary {
    public static void main(String[] args){
        int a = 10;
        int b = ++a; // pre-increment operator = FIRST VALUE CHANGED THEN USE NEW  VALUE
        // value of a is incremented by 1 and then stored in b;
        // in the memory the value a = 10 is chnaged to 11
        // and then b = 11
        // The pre-increment operator increments the value of a by 1 before assigning it to b
        // So, b will be 11 and a will also be 11
        System.out.println("Value of a: " + a); // 11
        System.out.println("Value of b: " + b); // 11
        int c = 20;
        int d = c++; // post-increment operator = FIRST USE VALUE THEN CHANGE IT
        // value of c is stored in d and then c is incremented by 1
        // in the memory the value c = 20 is chnaged to 21
        // and then d = 20
        // The post-increment operator assigns the value of c to d first, and then increments c by 1
        System.out.println(c);
        System.out.println(d);
        int e = 30;
        int f = --e; // pre-decrement operator = FIRST VALUE CHANGED THEN USE NEW VALUE
        // value of e is decremented by 1 and then stored in f
        // in the memory the value e = 30 is chnaged to 29
        System.out.println(e);
        System.out.println(f);
        int g = 40;
        int h = g--; // post-decrement operator = FIRST USE VALUE THEN CHANGE IT
        // value of g is stored in h and then g is decremented by 1
        // in the memory the value g = 40 is chnaged to 39
        System.out.println(g);
        System.out.println(h);
        int t =4;
        System.out.println(t++); // 4
        System.out.println(t); // 5
        System.out.println(++t); // 6
        System.out.println(t); // 6
        System.out.println(t--); // 6
        System.out.println(t); // 5
        System.out.println(--t); // 4
        System.out.println(t); // 4
        // The unary operators ++ and -- can be used in both prefix and postfix forms
        // The prefix form increments or decrements the value before using it
        // The postfix form uses the value first and then increments or decrements it
        // The value of t is incremented or decremented accordingly
        // The output will be:
    }
}
