import java.util.Scanner;

public class JumlahDeretBilangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nilai Awal");
        int awal = input.nextInt();
        System.out.println("Masukkan Nilai AKhir");
        int akhir = input.nextInt();
        int temp=0;
        for (int i = awal; i <= akhir; i+=2) {
            System.out.println(i +", ");
            temp +=i;
      }
      System.out.println();
      System.out.println("Total Deret Tersebut "+temp);
    }
}