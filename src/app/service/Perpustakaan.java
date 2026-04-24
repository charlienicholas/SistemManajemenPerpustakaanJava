package app.service;

import app.model.Buku;
import java.util.ArrayList;

public class Perpustakaan {
   
    private ArrayList<Buku> daftarBuku = new ArrayList<>();

    public void tambahBuku(Buku buku){
        daftarBuku.add(buku);
        System.out.println("Sistem: Buku '" + buku.getJudul() + "' Berhasil ditambahkan.");
    }
    
    public void tampilkanSemuaBuku(){
        int i = 1;  
        for (Buku b : daftarBuku){
            System.out.println(i + ". " + b);
            i++;
        }
    }
    
    public void pinjamBuku(String judulDicari){
        for (Buku b : daftarBuku){
            if (b.getJudul().equalsIgnoreCase(judulDicari)){
                if (!b.getStatus()){
                    b.setStatus(true);
                    System.out.println("System: Berhasil meminjam buku " + judulDicari + ".");
                } else {
                    System.out.println("System: Maaf, buku " + judulDicari + " sedang dipinjam.");
                }
                return;
            }
        }
        System.out.println("Sistem: Buku dengan judul '" + judulDicari + "' tidak ditemukan.");
    }
    
}
