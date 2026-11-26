import java.util.Scanner;

class Algo11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long x = sc.nextLong();

        int[] number = new int[n];
        for (int i = 0; i < n; i++) {
            number[i] = sc.nextInt();
        }

        int count = 0;
        for (int i = 0; i < n; i++) {
            if(x == number[i]) {
                count++;
            }
        }
    
    System.out.println(count);
    }
}