package com.residentpass.utils;

import java.security.SecureRandom;

public class RandomCodeGenerator {
    private static SecureRandom random = new SecureRandom();
    private static int length = 4;




    public static String generateCode(){
        StringBuilder code = new StringBuilder(length);
        char word;
        int randomcode=random.nextInt(3);
        for(int count = 0; count < length; count++){
            if(randomcode==0){
                word=(char)(random.nextInt(9)+ '0');
            }
            else if(randomcode==1){
                word=(char)(random.nextInt(26)+ 'A');
            }
            else{
                word=(char)(random.nextInt(26)+ 'a');
            }
            code.append(word);



        }
        return code.toString();
    }

}
