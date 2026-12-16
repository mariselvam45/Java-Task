import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a[]=new int[5];
        System.out.println("Enter 5 units:");
        for(int i=0; i<5;i++) {
            a[i]=sc.nextInt();
        }
        System.out.println("Display units 200 or above 200:");
        for(int i=0;i<5;i++) {
            if (a[i]>=200) {
                System.out.print(a[i]+" ");
            }
        }
    }
}