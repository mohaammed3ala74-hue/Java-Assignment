package NumberAnalyzer;

import java.util.Scanner;

public class numberAnalyzer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(" =========================\n" +
                "Number Analyzer Menu\n" +
                "=========================\n" +
                "1 - Print Numbers 10 to 1\n" +
                "2 - Print Even/Odd Report\n" +
                "3 - Check Number Type\n" +
                "4 - Calculate Sum Between Two Numbers\n" +
                "5 - Exit\n" +
                "========================= ");

        System.out.println("please enter your choice");
        int choice = sc.nextInt();

        switch (choice){
            case 1:
                Number.printNumbersDescending();
                break;

            case 2:
                Number.printEvenOrOdd();
                break;

            case 3:
                System.out.println("Enter number");
                int number = sc.nextInt();
                Number.checkNumberType(number);

                break;

            case 4:
                System.out.println("Enter tow number");
                int number1 = sc.nextInt();
                int number2 = sc.nextInt();

                Number.calculateSum(number1,number2);
                break;

            case 5:
                System.out.println("thank you for using Number Analyzer");
                break;

            default:
                System.out.println("Enter number from 1 to 5");

        }



}
}
