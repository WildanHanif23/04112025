import java.util.Scanner;

public class soalUKL2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Masukkan Bilangan Faktorial");
        int faktorial = sc.nextInt();
        int hasil= 1;

        for (int z = 1; z<= faktorial; z++) {
            hasil = hasil * z;
        }

        System.out.println("Hasilnya Adalah"+" "+hasil);
    }
}
