    
import java.util.Scanner;

public class bansos {
    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    
    //Input Gaji
    System.out.println("Input Gaji");
    int Gaji = in.nextInt();
    //Input Jarak Rumah
    System.out.println("Input Jarak Rumah");
    int Jarak = in.nextInt();

    //Logika Bantuan Pemerintah
    if(Gaji < 2000000 && Jarak > 10) {
        System.out.println("Mendapatkan Bantuan");
    } else {
        System.out.println("Tidak Menerima Bantuan");
    }
    in.close();

    }
}
