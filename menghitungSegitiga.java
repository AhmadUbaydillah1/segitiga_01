import java.util.Scanner;

public class menghitungSegitiga {
    public static void main(String[] args) {
        
        float nAlas, nTinggi, nLuas, nKeliling;
        String nama_user;

        Scanner nTriangle = new Scanner(System.in);

        System.out.println("masukan nama user =");
        nama_user = nTriangle .nextLine();

        System.out.println("masukkan alas =");
        nAlas = nTriangle .nextFloat();

        System.out.println("masukkan tinggi =");
        nTinggi = nTriangle .nextFloat();

        nLuas = 0.5 * nAlas * nTinggi;
        nKeliling = nKeliling + nKeliling + nKeliling;

        System.out.println("tampilkan luas Segitiga =" +nLuas);
        System.out.println("tampilkan keliling Segitiga =" +nKeliling);

    }
}
