import java.util.Scanner;

class GFG {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int temp = 0;
        // code here
        temp = a;
        a = b;
        b = temp;
        

        System.out.println(a + " " + b);
    }
}
