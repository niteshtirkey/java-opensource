package string;

import java.util.Scanner;

class String1{
public static void main(String[] args){
    // Q. How to take an input String

    System.out.println("Enter a String: ");

    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();

    System.out.println(str);
}
}