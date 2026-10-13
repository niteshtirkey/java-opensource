package array;

public class Array4 {

    //  Check a year is leap year or not 
    public static void main(String[] args){
        int year = 2020;

        if((year % 4 == 0) || ((year % 4 == 0) && (year % 100!=0))){
            System.out.println("Leap yeat");
        }else{
            System.out.println("not leap year..");
        }
    }
}
