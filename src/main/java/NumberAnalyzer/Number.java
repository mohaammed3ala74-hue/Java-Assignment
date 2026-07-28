package NumberAnalyzer;

public class Number {



                          //Method num 1
    // this method print number from 10 to 1 descending order
    public static void printNumbersDescending(){
        int i = 10;

        do {
            System.out.println(i);
            --i;
        }
        while (i >= 1); {
            System.out.println("finsh");
        }

//        for (int i = 1 ; i <= 10 ; i++){
//            System.out.println(i);
//        }
    }

                         //method num 2
    //this method print number from 10 to 1 and show whether each num is even or ood
    public static void printEvenOrOdd(){
//        for (int number = 10 ; number >= 1 ; --number){
//            if (number % 2 == 0)
//                System.out.println(number + "  even");
//
//        else{
//            System.out.println(number +"  ood");
//        }

        int i = 1;
        do {

            if (i % 2 == 0)
                System.out.println(i + " even");

            else {
                System.out.println(i + " ood" );
            }
            ++i;

        }while (i <= 10);{
            System.out.println("finsh");
        }
    }


                      //method num 3
    //this method check the number is positive or negative or zero
    //@param number the number to check
    //@return the type of the number (positive or negative or zero)

//    public static int checkNumberType(int number){
//        if (number == 0){
//            System.out.println(number + " number is zero");
//        } else if (number < 0) {
//            System.out.println(number + " number is negative");
//        }
//        else {
//            System.out.println(number +"  number is postive");
//        }
//        return number;
//
//    }

    public static String checkNumberType(int number){

        if (number == 0){
            System.out.println("zero");
            return "zero";
        }

        else if (number < 0) {
            System.out.println("negative");
            return "negative";
        }
        else {
            System.out.println("positive");
            return "positive";
        }
    }



                        //Method num 4
    // calculate the sum of tow number
    //@param number1 the first number
    //@param number2 the second number
    //@return the sum of tow num

    public static int calculateSum(int number1, int number2){

        int sum = number1 + number2;
        System.out.println("sum = " + sum);
        return sum;
    }









}


