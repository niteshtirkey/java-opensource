package array;

public class Array10 {
    // Q. Find largest element in an array
    // Input - {10,324,45,90,9898};
    // Output - 9898
    public static void main(String[] args) {
        int arr[] = {10222,324,45,90,9898};
        int largestNum = 0;
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>largestNum){
                largestNum = arr[i];
            }
        }
        System.out.println(largestNum);
    }
}
