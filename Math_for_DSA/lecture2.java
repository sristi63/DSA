import java.util.*;
public class lecture2 {
    public static void main(String[] args) {
        //countDigit(23456);
        //AmstrongNum(153);
        //isPalindrome(120);
        

    }
    public static void countDigit1(int num){
        int count=0;
        while(num>0){
            num/=10;
            count++;
        }
        System.out.println(count);
    }

    public static void countDigit(int num){
        System.out.println((int)(Math.log10(num))+1);
    }

    public static void AmstrongNum(int num){
        int count=0;
        while(num>0){
            num/=10;
            count++;
        }

        int sum=0;
        while(num>0){
            sum+=Math.pow(num%10,count);
            num/=10;

        }
        if(sum==num){
            System.out.println("Amstrong Number");
        }else{
            System.out.println("Not an Amstrong Number");
        }
    }


    public static int reverseNum(int num){
        int rev=0;
        while(num>0){
            rev=rev*10 + num%10;
            num/=10;
        }
        return rev;
    }

    


    
}

