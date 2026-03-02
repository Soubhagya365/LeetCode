import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class RomanToInteger {
    public static int romanToInteger (String str) {
        str = str.toUpperCase();
        Map<Character,Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);

        int sum = 0;

        for(int i = 0;i<str.length();i++) {
            if(i < str.length() - 1 && map.get(str.charAt(i)) < map.get(str.charAt(i+1))) {
                sum -= map.get(str.charAt(i));
            }
            else {
                sum += map.get(str.charAt(i));
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Roman Number : ");
        String str = sc.nextLine();

        System.out.println("The Integer Number is : "+romanToInteger(str));
    }
}