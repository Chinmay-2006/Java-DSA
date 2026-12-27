import java.util.*;
public class ADD2Array {
    public static ArrayList<Integer> add2arr(int[] a1, int[] a2){
        int i = a1.length - 1;
        int j = a2.length - 1;
        ArrayList<Integer> res = new ArrayList<>();
        int carry = 0;
        while(i >= 0 || j >= 0){
            int sum = carry;
            if(i >= 0){
                sum += a1[i];
                i--;
            }
            if(j >= 0){
                sum += a2[j];
                j--;
            }
            res.add(sum % 10);
            carry = sum / 10;
        }
        if(carry > 0){
            res.add(carry);
        }
        Collections.reverse(res);
        return res;

    }
    public static void main(String args[]){
        int[] arr1 = {3, 5, 7};
        int[] arr2 = {1, 8, 4, 9};
        System.out.println(add2arr(arr1, arr2));
    }
}
