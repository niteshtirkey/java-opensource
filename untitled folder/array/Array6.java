package array;
public class Array6 {

//     Q. Fibonacci Series
// 0, 1, 1, 2, 3, 5, 8, 13, 21, 34
    public static void main(String[] args){
        int n1 = 0;
        int n2 = 1;
        int count = 10;

        System.out.println(n1+" "+n2);
        for(int i=2; i< count; i++){
            int n3 = n1+n2;
            System.out.println(" "+n3);
            n1 = n2;
            n2 = n3;
        }
    }
}
