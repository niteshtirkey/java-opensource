package array;
public class Array8 {

//     Q. Search an element in an array
// Input - int[] arr = {1,2,3,6,8,9,5,0};
// Output - Element is present at index 3
    public static void main(String[] args){
        int arr[] = {1,2,4,5,6,76,5};
        int element = 5;

        for(int i = 0; i<arr.length;i++){
            if(arr[i]==element){
                System.out.println("Element is present in index "+ i);
                break;
            }
        }
    }
}
