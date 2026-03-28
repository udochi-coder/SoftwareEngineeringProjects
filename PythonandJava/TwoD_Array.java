public class TwoD_Array {
    public static void main(String[] args) {
        char [][] array = {
            {'X', 'O', 'X'},
            {'O', 'X', 'O'},
            {'X', 'O', 'X'}
        };

        
        for (int count = 0; count < array.length; count++) {
            for (int counter = 0; counter < array[count].length; counter++) {
                System.out.print(array[count][counter] + " ");
            }
        System.out.println( );
                
        }

        System.out.println("");
        for (int count = 0; count < array.length; count++) {
            for (int counter = 0; counter < array[count].length; counter++) {
                if (array[count][counter] == 'X') {
                    array[count][counter] = '1';
                } else {
                    array[count][counter] = '0';
                }
                System.out.print(array[count][counter] + " ");
            }
        System.out.println( );
                
        }
    
    }
}

