import java.util.Scanner;

public class SuratDemo01 {
  public static void main(String[] args) {
    StackSurat01 stackSurat = new StackSurat01(10);
    Scanner scan = new Scanner(System.in);
    int pilih;

    do {
      System.out.println("\nMenu:");
      System.out.println("1. Terima Surat Izin");
      System.out.println("2. Proses Surat Izin");
      System.out.println("3. Lihat Surat Izin Terakhir");
      System.out.println("4. Cari Surat");
      System.out.println("5. Keluar");
      System.out.print("Pilih: ");
      pilih = scan.nextInt();
      scan.nextLine();

      switch (pilih) {
        case 1:
          System.out.print("ID Surat: ");
          String id = scan.nextLine();
          System.out.print("Nama Mahasiswa: ");
          String nama = scan.nextLine();
          System.out.print("Kelas: ");
          String kelas = scan.nextLine();
          System.out.print("Jenis Izin (S=Sakit / I=Izin): ");
          char jenis = scan.nextLine().charAt(0);
          System.out.print("Durasi (hari): ");
          int durasi = scan.nextInt();
          scan.nextLine();
          Surat01 surat = new Surat01(id, nama, kelas, jenis, durasi);
          stackSurat.push(surat);
          System.out.printf("Surat dari %s berhasil diterima.\n", nama);
          break;

        case 2:
          Surat01 diproses = stackSurat.pop();
          if (diproses != null) {
            String jenisStr = (diproses.jenisIzin == 'S' || diproses.jenisIzin == 's') ? "Sakit" : "Izin";
            System.out.println("Memproses surat dari : " + diproses.namaMahasiswa);
            System.out.println("ID Surat   : " + diproses.idSurat);
            System.out.println("Kelas      : " + diproses.kelas);
            System.out.println("Jenis Izin : " + jenisStr);
            System.out.println("Durasi     : " + diproses.durasi + " hari");
            System.out.println("Surat berhasil diverifikasi.");
          }
          break;

        case 3:
          Surat01 terakhir = stackSurat.peek();
          if (terakhir != null) {
            String jenisStr = (terakhir.jenisIzin == 'S' || terakhir.jenisIzin == 's') ? "Sakit" : "Izin";
            System.out.println("Surat terakhir dari  : " + terakhir.namaMahasiswa);
            System.out.println("ID Surat   : " + terakhir.idSurat);
            System.out.println("Kelas      : " + terakhir.kelas);
            System.out.println("Jenis Izin : " + jenisStr);
            System.out.println("Durasi     : " + terakhir.durasi + " hari");
          }
          break;

        case 4:
          System.out.print("Masukkan nama mahasiswa yang dicari: ");
          String cari = scan.nextLine();
          boolean ditemukan = stackSurat.cariSurat(cari);
          if (ditemukan) {
            System.out.println("Surat izin atas nama \"" + cari + "\" DITEMUKAN.");
          } else {
            System.out.println("Surat izin atas nama \"" + cari + "\" TIDAK DITEMUKAN.");
          }
          break;

        case 5:
          System.out.println("Keluar dari program.");
          break;

        default:
          System.out.println("Pilihan tidak valid.");
      }
    } while (pilih != 5);

    scan.close();
  }
}