public class Method2 {
    static int factorial(int a){
        int fact=1;
        for(int i=1;i<=a;i++){
            fact*=i;
        }
        return fact;
    }
    static int reverse(int a){
        int rev=0;
        
        while(a>0){
            int last=a%10;
            rev=rev*10+last;
            a=a/10;
        }
        return rev;
    }
    static boolean is_Palindrome(int a){
        int rev=reverse(a);
        if(a==rev) return true;
        else return false;
    }
    static int sumNumber(int a){
        int sum=0;
        while(a>0){
            int dig=a%10;
            sum+=dig;
            a=a/10;
        }
        return sum;
    }
    static boolean isPrime(int a){
        if(a<=1) return false;
        if(a<=3) return true;
        if(a%2==0) return false;
        for(int i=3;i*i<=a;i+=2){
            if(a%i==0) return false;
        }
        return true;
    }
    static int count(int a){
        int count=0;
        while(a>0){
            a=a/10;
            count++;
        }
        return count;
    }
    static int GCD(int a,int b){
        while(b!=0){
            int temp=a%b;
            a=b;
            b=temp;
        }
        return a;
    }
    static int LCM(int a,int b){
        return (a/GCD(a,b))*b;
    }
    static int largerThree(int a,int b,int c){
        if(a>b&&a>c) return a;
        else if(b>c) return b;
        else return c;
    }
    static int sum(int a){
        return (a*(a+1))/2;

    }
    static boolean armstrong(int a){
        if(a<=0) return false;
        int sum=0,temp=a,count=count(a);
        while(a>0){
            int digit=a%10;
            int power=1;
            for(int i=1;i<=count;i++){
                power*=digit;
            }
            sum+=power;
            a=a/10;
        }
        return sum==temp;
        
    }
    static boolean perfect_Number(int a){
        if(a<=1) return false;
        int sum=1;
        for(int i=2;i<=(a/2);i++){
            if(a%i==0) sum+=i;
        }
        return a==sum;
    }
    static long power(long base, int exp) {
    long result = 1;
    for (int i = 0; i < exp; i++) {
        result *= base;
    }
    return result;
    }
    static boolean strong_Number(int a){
        if(a<=0) return false;
        int temp=a,sum=0;
        while(a>0){
            int digit=a%10;
            int fact=factorial(digit);
            sum+=fact;
            a=a/10;
        }
        return temp==sum;

    }

    
    
 public static void main(String[] args) {
        System.out.println("factorial(5)         = " + factorial(5) + " (expected: 120)");
        System.out.println("reverse(1234)        = " + reverse(1234) + " (expected: 4321)");
        System.out.println("is_Palindrome(121)   = " + is_Palindrome(121) + " (expected: true)");
        System.out.println("sumNumber(456)       = " + sumNumber(456) + " (expected: 15)");
        System.out.println("isPrime(29)          = " + isPrime(29) + " (expected: true)");
        System.out.println("count(98765)         = " + count(98765) + " (expected: 5)");
        System.out.println("GCD(48, 18)          = " + GCD(48, 18) + " (expected: 6)");
        System.out.println("LCM(12, 18)          = " + LCM(12, 18) + " (expected: 36)");
        System.out.println("largerThree(14,27,9) = " + largerThree(14, 27, 9) + " (expected: 27)");
        System.out.println("sum(10)              = " + sum(10) + " (expected: 55)");
        System.out.println("armstrong(153)       = " + armstrong(153) + " (expected: true)");
        System.out.println("perfect_Number(28)   = " + perfect_Number(28) + " (expected: true)");
        System.out.println("power(2, 10)         = " + power(2, 10) + " (expected: 1024)");
        System.out.println("strong_Number(145)   = " + strong_Number(145) + " (expected: true)");
    }
}
