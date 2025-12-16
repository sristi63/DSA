import java.util.*;
public class Conversions{
    public static void main(String[] args){
        // decToBin(266);
        // dectoAnybase(5);
        binToDec(101);
        
        
}

public static void decToBin(int num){
    int finalnum=0;
    int pow=0;
    while(num>0){
        int rem=num%2;
        num/=2;
        finalnum+=rem*Math.pow(10,pow);
        pow++;
    }
    System.out.println("Binary num:"+finalnum);
}


public static void dectoAnybase(int num){
    Scanner sc=new Scanner(System.in);
    System.out.println("enter base:");
    int base=sc.nextInt();
    int finalnum=0;
    int power=0;
    while(num>0){
        int rem=num%base;
        num/=base;
        finalnum+=rem*Math.pow(10,power);
        power++;
    }
    System.out.println("Number in base "+base+" is:"+finalnum);

}

public static void binToDec(int num)
{
    int finalnum=0;
    int power=0;
    while(num>0){
        int  unitdigit=num%10;
        num/=10;
        finalnum+=unitdigit*Math.pow(2,power);
        power++;

    }
    System.out.println("Decimal num:"+finalnum);
}




}