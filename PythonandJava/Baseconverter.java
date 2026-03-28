public class Baseconverter {

    public static String convertBase(int number, int fromBase, int toBase) {
        if (fromBase < 2 || fromBase > 36) {
            return "fromBase must be 2-36";
        }
        if (toBase < 2 || toBase > 36) {
            return "toBase must be 2-36";
        }
        if (number < 0) {
            return "number cannot be negative";
        }

        int base10 = toBase10(number, fromBase);
        String answer = fromBase10(base10, toBase);

        return answer;
    }

    public static int toBase10(int number, int fromBase) {
        int answer = 0;
        int position = 0;

        while (number > 0) {
            int lastDigit = number % 10;

            
            int positionValue = 1;  
            for (int count = 0; count < position; count ++) {
                positionValue = positionValue * fromBase;
            }

            int value = lastDigit * positionValue;
            answer = answer + value;
            number = number / 10;
            position = position + 1;
        }

        return answer;
    }

    
