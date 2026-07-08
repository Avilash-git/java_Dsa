import java.util.*;
public class LeftRotation{
    public static void main (String[]agrs){
        Scanner s = new Scanner(System.in);
        int size  =  s.nextInt();
        
        int[] arr =  new int[size];
        int[] arr2 =  new int[size];
        
        for (int i = 0 ; i<size ; i++){
            arr[i] = s.nextInt();
        } 
        int pos =  s.nextInt();
        for(int j = pos+1 ; j<arr.length; j++){
            arr2[j-pos-1] = arr[j]; 

        }
        for(int i = 0 ; i<=pos ; i++){
            
        }
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr2));
    }
}