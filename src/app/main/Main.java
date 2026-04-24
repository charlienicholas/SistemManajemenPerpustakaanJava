package app.main;

// @author charlie

import app.model.Buku;
import app.service.Perpustakaan;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        
        var input = new Scanner(System.in);
        var perpus = new Perpustakaan();
        boolean berjalan = true;
        
        System.out.println("Selamat Datang di Perpustakaan NichoNet");
        
        while(berjalan){
            System.out.println("\nMenu");
            System.out.println("1. Tambah Buku");;
            System.out.println("2. Lihat Semua Buku");
            System.out.println("3. Pinjam Buku");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");
            
            int pilihan = input.nextInt();
            input.nextLine();
            
            switch(pilihan){
                case 1:
                    System.out.print("Masukkan judul buku: ");
                    String judul = input.nextLine();
                    System.out.print("Masukkan ISBN: ");
                    String isbn = input.nextLine();
                    perpus.tambahBuku(new Buku(judul, isbn));
                    break;
                case 2:
                    perpus.tampilkanSemuaBuku();
                    break;
                case 3:
                    System.out.print("Judul buku: ");
                    String cari = input.nextLine();
                    perpus.pinjamBuku(cari);
                    break;
                case 4:
                    berjalan = false;
                    System.out.println("Terima kasih telah berkunjung!!!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
            }
        }
        
        input.close();
        
    }
    
}
