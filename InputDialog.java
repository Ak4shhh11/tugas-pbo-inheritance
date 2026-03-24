import java.util.Scanner;

public class InputDialog {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String nim[] = new String[4];
        String nama[] = new String[4];
        int nilai[] = new int[4];
        char grade[] = new char[4];

        int total = 0;

        for (int i = 0; i < 4; i++) {

            System.out.print("NIM : ");
            nim[i] = input.nextLine();

            System.out.print("Nama : ");
            nama[i] = input.nextLine();

            System.out.print("Nilai : ");
            nilai[i] = input.nextInt();
            input.nextLine();

            if (nilai[i] >= 80 && nilai[i] <= 100)
                grade[i] = 'A';
            else if (nilai[i] >= 70)
                grade[i] = 'B';
            else if (nilai[i] >= 60)
                grade[i] = 'C';
            else if (nilai[i] >= 50)
                grade[i] = 'D';
            else
                grade[i] = 'E';

            total += nilai[i];

            System.out.println();
        }

        int jumlahA = 0, jumlahB = 0, jumlahD = 0;
        String namaA = "", namaB = "", namaD = "";
        String lulus = "", tidakLulus = "";
        int jumlahLulus = 0, jumlahTidak = 0;

        System.out.println();

        for (int i = 0; i < 4; i++) {

            System.out.println("NIM : " + nim[i]);
            System.out.println("Nama : " + nama[i]);
            System.out.println("Nilai : " + nilai[i]);
            System.out.println("Grade : " + grade[i]);
            System.out.println("======================================");

            if (grade[i] == 'A') {
                jumlahA++;
                namaA += nama[i] + ", ";
                jumlahLulus++;
                lulus += nama[i] + ", ";
            } else if (grade[i] == 'B') {
                jumlahB++;
                namaB += nama[i] + ", ";
                jumlahLulus++;
                lulus += nama[i] + ", ";
            } else if (grade[i] == 'C') {
                jumlahLulus++;
                lulus += nama[i] + ", ";
            } else if (grade[i] == 'D') {
                jumlahD++;
                namaD += nama[i] + ", ";
                jumlahTidak++;
                tidakLulus += nama[i] + ", ";
            } else {
                jumlahTidak++;
                tidakLulus += nama[i] + ", ";
            }

        }

        double rata = (double) total / 4;

        System.out.println("Jumlah Mahasiswa : 4");
        System.out.println("Jumlah Mahasiswa yg Lulus : " + jumlahLulus + " yaitu " + lulus);
        System.out.println("Jumlah Mahasiswa yg Tidak Lulus : " + jumlahTidak + " yaitu " + tidakLulus);
        System.out.println("Jumlah Mahasiswa dengan Nilai A = " + jumlahA + " yaitu " + namaA);
        System.out.println("Jumlah Mahasiswa dengan Nilai B = " + jumlahB + " yaitu " + namaB);
        System.out.println("Jumlah Mahasiswa dengan Nilai D = " + jumlahD + " yaitu " + namaD);

        System.out.println("Rata-rata nilai mahasiswa adalah : "
                + nilai[0] + "+" + nilai[1] + "+" + nilai[2] + "+" + nilai[3]
                + " / 4 = " + rata);

    }
}