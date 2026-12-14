package Loops;

import java.util.Scanner;

public class DisplayGP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 1, r = 2;  // a = starting point ,  r = common ratio
        for(int i = 1;i<=n;i++){
            System.out.print(a+" ");
            a*=r;
        }
    }
}
