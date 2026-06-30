//Find Largest digit from the number//

import java.util.*;
public class Largdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 
        System.out.println("Enter a num:- ");
        int num = sc.nextInt(); // 5631
        int max = 0, rem = 0;
        while(num > 0){ // 0
            rem = num % 10; // 5
            max = max > rem ? max : rem; // 6
            num = num / 10;
        }
        System.out.println(max);
    }
}
