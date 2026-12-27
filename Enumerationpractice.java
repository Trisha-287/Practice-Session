package practice.session;

import java.util.Enumeration;
import java.util.Scanner;
import java.util.Vector;

public class Enumerationpractice {
    public static void main(String[] args) {
        Vector<Integer> v = new Vector<>();
        v.add(1);
        v.add(2);
        v.add(3);
        Enumeration<Integer> n = v.elements();
        while (n.hasMoreElements()) {
            System.out.println(n.nextElement());
        }
    }

    public static class ArmstrongNumber {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("enter  number:");
            int n = sc.nextInt();
            int original = n;
            int sum = 0;
            while (n > 0) {
                int digit = n % 10;
                int cube = digit * digit * digit;
                sum = sum + cube;
                n = n / 10;
            }
            if (sum == original) {
                System.out.println("armstrom number");
            } else {
                System.out.println("not armstrom number");
            }
    }
}}
