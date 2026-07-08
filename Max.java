import java.util.Scanner;
public class Max{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int size  =  s.nextInt();
        int[] arr =  new int[size];
        for (int i = 0 ; i<size ; i++){
            arr[i] = s.nextInt();
        } 
        int max = arr[0];
        int s_max = 0
        for(int j = 1 ; j<size ;j++){
            if(arr[j]>max){
                max = arr[j];
            }
            else if ()
        }
        System.out.println("max element is "+max);
    }
}