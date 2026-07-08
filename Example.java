import java.util.Scanner;
public class Example{
	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		int a = s.nextInt();
		int k = s.nextInt();
		byte b = (byte) a;
		boolean isSet= ((b>>(k-1)) & 1) == 1;
		if(isSet){
			System.out.println("Yes");}
		else{
			System.out.println("No");}
}
}