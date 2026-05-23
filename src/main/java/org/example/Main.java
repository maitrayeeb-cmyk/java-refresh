package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner sc = new Scanner(System.in);
    static void main() {
        int choice=0;
        while(choice>=0) {
            //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
            // to see how IntelliJ IDEA suggests fixing it.
            IO.println(String.format("Hello and welcome!"));
            IO.println("Choose " +
                    "-1 to exit\n" +
                    "1 for Sum \n" +
                    " 2 for isPrime \n" +
                    "3 for sumOfDigits \n" +
                    "4 for isPalindrome\n" +
                    "5 for getFactorial\n" +
                    "6 for getTrailingZerosInFctorial\n" +
                    "7 for getHCF\n");

            choice = sc.nextInt();
            if (choice == 1) {
                int sum = computeSum();
                IO.println("Sum of the values:" + sum);
            } else if (choice == 2) {
                IO.println("Enter a number");
                int n = sc.nextInt();
                if (isPrime(n) == true) {
                    IO.println("The number is Prime");
                } else {
                    IO.println("The number is not Prime");
                }

            } else if (choice == 3) {
                IO.println("Enter a number");
                int n = sc.nextInt();
                int sum = sumOfDigits(n);
                IO.println("Sum of the digits:" + sum);
            } else if (choice == 4) {
                IO.println("Enter a number");
                int n = sc.nextInt();
                if (isPalindrome(n) == true) {
                    IO.println("The number:" + n + " is a Palindrome");
                } else {
                    IO.println("The number:" + n + " is not Palindrome");
                }
            } else if (choice == 5) {
                IO.println("Enter a number");
                int n = sc.nextInt();
                int factorial=getFactorial(n);
                IO.println("Factorial of " + n + ":" + factorial);
            }else if (choice == 6) {
                IO.println("Enter a number");
                int n = sc.nextInt();
                IO.println("The factorial of number:" + n + " has "+getTrailingZerosInFctorial(n)+" Zeros");
            }else if (choice == 7) {
                IO.println("Enter the first number");
                int m = sc.nextInt();
                IO.println("Enter the second number");
                int n = sc.nextInt();
                IO.println("HCF of m,n:"+m+", "+n+" = "+getHCF(m,n));
            }
        }

    }
    //Finding the HCF of 2 numbers
    static int getHCF(int m, int n) {
        int small=Math.min(m,n);
        int big=Math.max(m,n);
        if(m==0||n==0) {return big;}
        else {
            for (int i = small; i >= 1; i--) {
                if(small%i==0) {
                    if(big%i==0) {
                        return i;
                    }
                }
            }
        }return 0;
    }
    //Given an integer n, we have to returns count of trailing zeroes in n!
    static int getTrailingZerosInFctorial(int n) {
        if (n < 0)
            return -1;

        // Initialize result
        int count = 0;

        // Keep dividing n by powers
        // of 5 and update count
        for (int i = 5; n / i >= 1; i *= 5)
            count += n / i;

        return count;
    }
    //Get the factorial of a number
    static int getFactorial(int n) {
        int factorial=1;
        for (int i = 2; i <= n; i++) {
            factorial = factorial * i;
        }
        return factorial;
    }

    //Check if a number is Palindrome
    static boolean isPalindrome(int n){

        if(n<0){ throw new IllegalArgumentException();}
        int digit1=0,digit2=0;
        int lengthOfN=(int)Math.log10(n)+1;
        if(lengthOfN==1){ return true;}
        else{
            for (int i=lengthOfN-1,j=0;i>=lengthOfN/2;i--,j++){
                IO.println("i="+i+" j="+j);
                digit1= (int) ((n/Math.pow(10,i))%10);
                digit2=(int)(n/Math.pow(10,j))%10;
                IO.println("digit1="+digit1+" digit2="+digit2);
                if(digit1!= digit2){
                    return false;
                }
            }
            return true;
        }
    }
    static int sumOfDigits(int n){
        int sum=0;
        for (int i = n; i > 0; i/=10) {
            sum=sum+i%10;
        }
        return sum;
    }
    public static boolean isPrime(int n) {
        if ((n%2==0)||(n%3==0)) return false;
        for (int i = 5; i*i <= n; i+=6) {
            if ((n % i == 0)||(n%(i+2)==0))
                return false;
        }
         return true;
    }
    public static int computeSum() {
        IO.println("Input the value of n:");
        //Accept an input number
        int n=sc.nextInt();
        int sum=0;
        for (int i = 1; i <= n; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            sum+=i;
        }
        return sum;
    }

}
