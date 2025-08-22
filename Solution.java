import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in))
        {

        String A = sc.next();
        String B = sc.next();

        //memnmbahkan jumlah kata string A dan B
        System.out.println(A.length() + B.length());

        //menentukan string mana yg lebih duluan
        if (A.compareTo(B) > 0) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        //membuat awal string jadi kapital
        String capA = A.substring(0, 1).toUpperCase() + A.substring(1);
        String capB = B.substring(0, 1).toUpperCase() + B.substring(1);
        System.out.println(capA + " " + capB);

        }
    }
}