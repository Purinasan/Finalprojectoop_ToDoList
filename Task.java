// Task.java
// Konsep: OOP, Konstruktor, Tipe Data dan Variabel

public class Task {
    // Variabel instance (Tipe Data dan Variabel)
    private String judul;
    private String deskripsi;
    private String deadline;
    private boolean isPenting;
    private boolean isSelesai;
    
    // Konstruktor (Konstruktor dan Inheritence)
    public Task(String judul, String deskripsi, String deadline, boolean isPenting) {
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.deadline = deadline;
        this.isPenting = isPenting;
        this.isSelesai = false;
    }
    
    // Getter methods
    public String getJudul() {
        return judul;
    }
    
    public String getDeskripsi() {
        return deskripsi;
    }
    
    public String getDeadline() {
        return deadline;
    }
    
    public boolean isPenting() {
        return isPenting;
    }
    
    public boolean isSelesai() {
        return isSelesai;
    }
    
    // Setter methods
    public void setSelesai(boolean selesai) {
        this.isSelesai = selesai;
    }
    
    // Method untuk format tampilan di list
    @Override
    public String toString() {
        String status = isSelesai ? "(selesai)" : (isPenting ? "(Penting!)" : "");
        return judul + " - " + deadline + " " + status;
    }
}