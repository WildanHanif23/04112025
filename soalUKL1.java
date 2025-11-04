import java.util.Scanner;

public class soalUKL1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double berat,jarak,panjang,lebar,tinggi,volume,biaya,TotalBiaya;

        System.out.println("Tolong masukkan berat paket(KG) ");
        berat = input.nextDouble();

        System.out.println("Tolong masukkan tinggi paket(CM) ");
        tinggi = input.nextDouble();

        System.out.println("Tolong masukkan panjang paket(CM) ");
        panjang = input.nextDouble();

        System.out.println("Tolong masukkan lebar paket(CM) ");
        lebar = input.nextDouble();

        System.out.println("Tolong masukkan jarak paket(KM) ");
        jarak = input.nextDouble();

        volume = panjang*lebar*tinggi;

        if(jarak <= 10){
            biaya = 4250;
        }else{
            biaya = 6000;
        }

        TotalBiaya = biaya*berat;

        if(volume < 100){
            biaya = 50000;
        }

        System.out.println("Rincian Biaya");
        System.out.println("Volume : "+ volume +"CM3");
        System.out.println("Berat"+berat +"KG");
        System.out.println("Jarak"+jarak+"KM");
        System.out.println("TotalBiaya"+TotalBiaya+"RP");

    } 
}