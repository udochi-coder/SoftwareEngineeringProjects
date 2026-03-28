public class Kata{
public static boolean isEven(int num){
if(num % 2==0){
return true;
}
else{
return false;

}
}
public static long squareOf(int num){
long square=num * num;
return square;
}


public static long subtract(int numOne , int numTwo){
int total=numOne - numTwo;
return  Math.abs(total);
}

public static long factorialOf(int num){
long result= 1;
for(int number =1 ; number <= num ; number++){

result*=number;
}
return result;
}
public static boolean isPalindrome(int num){
int digitOne= num / 10000;
int digitTwo=(num / 1000)% 10;
int digitThree=(num / 100)% 10;
int digitFour=(num / 10)% 10;
int digitFive=num % 10;
int result=0;
if(digitOne == digitFive && digitTwo == digitFour){
return true;
}
else{
return false;
}
}
public static float divide(int numOne ,int numTwo){
float division=(float)numOne / numTwo;
if(numTwo == 0)
return 0;
else
return division;

}
}


    
   
