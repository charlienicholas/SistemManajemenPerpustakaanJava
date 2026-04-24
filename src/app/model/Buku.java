package app.model;

public class Buku {
    
    private String judul;
    private String isbn;
    private boolean sedangDipinjam;
    
    public Buku(String judul, String isbn){
        this.judul = judul;
        this.isbn = isbn;
        sedangDipinjam = false;
    }
    
    public String getJudul() { return judul; }
    public boolean getStatus() { return sedangDipinjam; }
    
    public void setStatus(boolean status){
        this.sedangDipinjam = status;
    }
    
    public String toString(){
        String status = sedangDipinjam ? "[Dipinjam]" : "[Tersedia]";
        return String.format("%-20s | ISBN: %-10s | %s", judul, isbn, status);
    }
}
