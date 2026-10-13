package array;

public class Array11 {
    // Q. Find minimum element in an array
    // Input - {10,324,45,90,9898};
    // Output - 10

    public static void main(String[] args) {
        int num[]= {10,324,45,90,9898};
        int minNum = num[0];
        for(int i = 0; i<num.length; i++){
            if(num[i]< minNum){
                minNum = num[i];
            }
        }
        System.out.println(minNum);
    }
}
