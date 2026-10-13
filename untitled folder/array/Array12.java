package array;

public class Array12 {
    // Q. Merge two Arrays
    // input - int a[] = {30,25,40};
    // int b[] = {45,50,55,60,65};
    // Output - 30 25 40 45 50 55 60 65
    public static void main(String[] args) {
        int a[] = { 30, 25, 40 };
        int b[] = { 45, 50, 55, 60, 65 };

        int length = a.length + b.length;

        int c[] = new int[length];

        for (int i = 0; i < a.length; i++) {
            c[i] = a[i];
        }

        for (int i = 0; i < b.length; i++) {
            c[a.length+i] = b[i];
        }
        for (int i = 0; i < c.length; i++) {
            System.out.println(c[i] + " ");
        }
    }
}
