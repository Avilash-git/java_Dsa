public class Example2 {

    public static void main(String[] args) {
        int n = 5;                  
	int prefix = 5;     
        for (int i = 0; i <= prefix; i++) {
	    for (int j = 0; j < prefix - i; j++) {
                System.out.print(" ");
            }
	    for (int k = 1; k <= n; k++) {
                System.out.print("*");
                if (k < n) {
                    System.out.print("  ");
                }
            }

            System.out.println();
        }
    }
}
