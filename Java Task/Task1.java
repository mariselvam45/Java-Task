import java.util.Scanner;
public class Task{
    public static void main(String[] aargs){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        System.out.println("Original number: " + n);
        int sum = 0;
        int temp = n;
        int reverse = 0;
        int count = 0;
        int armstrong = 0;
        int original = n;
    
     while(n>0){
        int digit = n%10;
        sum+=digit;
        n=n/10;
        reverse = reverse*10+digit;
        temp/=10;
        count++; 
        temp/=10; 

    }
    temp = n;
    while(temp>0){
        int digit = temp%10;
        armstrong+=(int) Math.pow(digit,count);
        temp/=10;
    }
    if(n==0){
        count=1;
        armstrong=0;
    }
    boolean isPrime = true;
    if (n <= 1) {
            isPrime = false;
        }
     else {
            for (int i = 2;i <= n/i;i++) {
                if (n%i == 0) {
                    isPrime =false;
                    break;
                }
            }
        }

    if(n==armstrong){
        System.out.println("The number is an Armstrong number.");
    }
    else{
        System.out.println(temp+"The number is not an Armstrong number.");
    }
    if(original==reverse){
        System.out.println(original+"The number is a palindrome.");
    }
    else{
        System.out.println(original+"The number is not a palindrome.");
    }
    if (isPrime) {
            System.out.println("The number is a prime number.");
        } else if (n <= 1) {
            System.out.println("The number is neither prime nor composite.");
        } else {
            System.out.println("The number is not a prime number.");
        }

    System.out.println("Sum of digits: " + sum);
    System.out.println("Reverse of the number: " + reverse);
    System.out.println("Number of digits: " + count);
    
}
}
