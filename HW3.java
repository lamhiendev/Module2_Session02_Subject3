import java.util.Scanner;

public class HW3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao so nguyen N");
        int N = sc.nextInt();
        int temp,sum=0;
        if(N < 0){
            temp = Math.abs(N);
        }else temp = N;
        while (temp > 0){
            sum += temp % 10;
            temp = temp / 10;
        }
        System.out.println("Tong cac chu so la: " + sum);
    }
}
