    package array;

    public class Array5 {
        // Find factorial of a number using for loop

        public static void main(String[] args){
            int number = 5;
            int fact = 1;

            for(int i = 2; i<=number; i++){
                fact = fact*i;
            }
            System.out.println(fact);
        }
    }
