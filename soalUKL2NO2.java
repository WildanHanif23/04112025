import java.util.Scanner;

public class soalUKL2NO2 {
    public static void main(String[] args) {
        int phi = 22/7;

        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Rusuk");
        int rusuk = input.nextInt();
        double r = (rusuk*rusuk);
        System.out.println();
        System.out.println("Masukkan Tinggi");
        int tinggi= input.nextInt();


        double Volume = phi *r*tinggi;
        double Keliling = 2*phi*r;

        System.out.println();
        System.out.println("Hasil Dari Volume Tabung Adalah"+" "+Volume);
        System.out.println("Hasil Dari Keliling Tabung Adalah"+" "+Keliling);

    }
}