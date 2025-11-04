import java.util.Scanner;

public class soalUKL3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Jumlah Siswa");
        int jumlahsiswa = input.nextInt();
        int awal = 1;
        int nilai,temp = 0;

        while(awal <= jumlahsiswa){
            System.out.println("Nilai siswa"+awal);
            nilai = input.nextInt();
            temp+=nilai;
            awal++;

        }

        double rata = temp/jumlahsiswa;
        System.out.println("Rata rata kelas jumlahnya "+jumlahsiswa+"adalah"+rata);
        input.close();
    }
}
    