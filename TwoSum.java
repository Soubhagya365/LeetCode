import java.util.Arrays;
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class TwoSum {
    public static int[] twoSum (int arr [], int target) {
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0;i<arr.length;i++) {
            int found = target - arr[i];

            if(map.containsKey(found)) {
                return new int[] {map.get(found),i};
            }

            map.put(arr[i],i);
        }

        return new int[] {};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Length of the Array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.print("Enter Array Elements : ");
        for(int i = 0;i<arr.length;i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the Target : ");
        int target = sc.nextInt();

        System.out.println("The Two Indexes are : "+Arrays.toString(twoSum(arr, target)));
    }
}