import java.util.Scanner;
import java.util.Arrays;

public class Cardchecker {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Hello, Enter card details to verify: ");
        long cardnumber = input.nextLong();

        long[] newconvert = converter(cardnumber);
        String Checknumbers = Checknumber(newconvert);
        String Checkstatus = Checkstatus(cardnumber);

        System.out.println("Credit Card Type = " + Checknumbers);
        System.out.println("Credit Card Number = " + cardnumber);
        System.out.println("Credit Digit Length = " + newconvert.length);
        System.out.println("Credit Card Validity Status = " + Checkstatus);
    }


    public static boolean Cardnumberlength(long[] cardnumber) {
        int length = cardnumber.length;

        return length >= 13 && length <= 16;
    }

    public static String Checknumber(long[] cardnumber) {

        if (cardnumber[0] == 4) {
            return "Visa Cards";
        } else if (cardnumber[0] == 5) {
            return "Master Card";
        } else if (cardnumber[0] == 6) {
            return "Discover Card";
        } else if (cardnumber[0] == 3 && cardnumber[1] == 7) {
            return "American Express Cards";
        } else {
            return "Invalid card";
        }
    }


    public static long[] converter(long cardnumber) {

        String cardnumbers = cardnumber + "";
        int length = cardnumbers.length();

        long[] newArray = new long[length];

        for (int count = length - 1; count >= 0; count--) {
            newArray[count] = cardnumber % 10;
            cardnumber /= 10;
        }
        return newArray;
    }


    
    public static long Doublenumber(long[]cardnumber) {
        int length = cardnumber.length;
        long sum = 0;

        for (int count = length - 2; count >= 0; count -= 2) {
            long multiplication = cardnumber[count] * 2;
            if (multiplication > 9) {
                multiplication = multiplication - 9;
            }
            sum += multiplication;
        }
        return sum;
    }


    
    public static long Oddnumber(long[]cardnumber) {

        long sum = 0;

        for (int count = cardnumber.length - 1; count >= 0; count -= 2) {
            sum += cardnumber[count];
        }
        return sum;
    }


    public static long Sum(long[] cardnumber) {
        return Doublenumber(cardnumber) + Oddnumber(cardnumber);
    }


    public static String Checkstatus(long cardnumber) {

        long[] convert = converter(cardnumber);
        long Sumtotal = Sum(convert);

        if (Sumtotal % 10 == 0) {
            return "Valid";
        } else {
            return "Invalid";
        }
    }

}

