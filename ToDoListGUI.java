// ToDoListGUI.java
// Konsep: GUI, User Input, Perulangan, Percabangan, Array, OOP

import javax.swing.*;
import java.awt.*;

public class ToDoListGUI extends JFrame {
    // Array untuk menyimpan tugas (Java Array)
    private Task[] daftarTugas;
    private int jumlahTugas;
    
    // Komponen GUI
    private JTextField txtJudul;
    private JTextField txtDeskripsi;
    private JTextField txtDeadline;
    private JCheckBox chkPenting;
    private DefaultListModel<String> listModel;
    private JList<String> listTugas;
    
    // Konstruktor
    public ToDoListGUI() {
        daftarTugas = new Task[100];
        jumlahTugas = 0;
        
        initComponents();
        
        setTitle("Aplikasi To-Do List (Pengelolaan Tugas)");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    private void initComponents() {
        // Panel utama
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // ===== PANEL ATAS: TITLE =====
        JPanel panelTitle = new JPanel();
        panelTitle.setBackground(new Color(70, 130, 180));
        JLabel lblTitle = new JLabel("TO-DO LIST");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setForeground(Color.WHITE);
        panelTitle.add(lblTitle);
        
        // ===== PANEL INPUT =====
        JPanel panelInput = new JPanel();
        panelInput.setLayout(new GridLayout(4, 2, 10, 10));
        panelInput.setBorder(BorderFactory.createTitledBorder("Input Tugas Baru"));
        
        // Judul
        panelInput.add(new JLabel("Judul:"));
        txtJudul = new JTextField();
        panelInput.add(txtJudul);
        
        // Deskripsi
        panelInput.add(new JLabel("Deskripsi:"));
        txtDeskripsi = new JTextField();
        panelInput.add(txtDeskripsi);
        
        // Deadline
        panelInput.add(new JLabel("Deadline (DD/MM/YYYY):"));
        txtDeadline = new JTextField();
        panelInput.add(txtDeadline);
        
        // Checkbox Penting
        panelInput.add(new JLabel("Penting:"));
        chkPenting = new JCheckBox();
        panelInput.add(chkPenting);
        
        // ===== PANEL TOMBOL =====
        JPanel panelButton = new JPanel();
        panelButton.setLayout(new FlowLayout());
        
        JButton btnTambah = new JButton("TAMBAH");
        btnTambah.setBackground(new Color(60, 179, 113));
        btnTambah.setForeground(Color.WHITE);
        btnTambah.addActionListener(e -> tambahTugas());
        
        JButton btnEdit = new JButton("Edit");
        btnEdit.setBackground(new Color(255, 165, 0));
        btnEdit.setForeground(Color.WHITE);
        btnEdit.addActionListener(e -> editTugas());
        
        JButton btnHapus = new JButton("Hapus");
        btnHapus.setBackground(new Color(220, 20, 60));
        btnHapus.setForeground(Color.WHITE);
        btnHapus.addActionListener(e -> hapusTugas());
        
        JButton btnSelesai = new JButton("Selesai");
        btnSelesai.setBackground(new Color(70, 130, 180));
        btnSelesai.setForeground(Color.WHITE);
        btnSelesai.addActionListener(e -> tandaiSelesai());
        
        panelButton.add(btnTambah);
        panelButton.add(btnEdit);
        panelButton.add(btnHapus);
        panelButton.add(btnSelesai);
        
        // ===== PANEL DAFTAR TUGAS =====
        JPanel panelList = new JPanel();
        panelList.setLayout(new BorderLayout());
        panelList.setBorder(BorderFactory.createTitledBorder("DAFTAR TUGAS:"));
        
        listModel = new DefaultListModel<>();
        listTugas = new JList<>(listModel);
        listTugas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(listTugas);
        panelList.add(scrollPane, BorderLayout.CENTER);
        
        // Gabungkan semua panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(panelTitle, BorderLayout.NORTH);
        topPanel.add(panelInput, BorderLayout.CENTER);
        topPanel.add(panelButton, BorderLayout.SOUTH);
        
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(panelList, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    // Method untuk tambah tugas (Percabangan, Array, OOP)
    private void tambahTugas() {
        String judul = txtJudul.getText().trim();
        String deskripsi = txtDeskripsi.getText().trim();
        String deadline = txtDeadline.getText().trim();
        boolean penting = chkPenting.isSelected();
        
        // Percabangan untuk validasi
        if (judul.isEmpty() || deadline.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Judul dan Deadline harus diisi!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Buat objek Task baru
        Task taskBaru = new Task(judul, deskripsi, deadline, penting);
        daftarTugas[jumlahTugas] = taskBaru;
        jumlahTugas++;
        
        // Tambahkan ke list GUI
        updateListTugas();
        
        // Clear input
        txtJudul.setText("");
        txtDeskripsi.setText("");
        txtDeadline.setText("");
        chkPenting.setSelected(false);
        
        JOptionPane.showMessageDialog(this, "Tugas berhasil ditambahkan!");
    }
    
    // Method untuk update tampilan list (Perulangan)
    private void updateListTugas() {
        listModel.clear();
        
        // Perulangan untuk menampilkan semua tugas
        for (int i = 0; i < jumlahTugas; i++) {
            listModel.addElement((i + 1) + ". " + daftarTugas[i].toString());
        }
    }
    
    // Method untuk edit tugas
    private void editTugas() {
        int selectedIndex = listTugas.getSelectedIndex();
        
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, 
                "Pilih tugas yang ingin diedit!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Task task = daftarTugas[selectedIndex];
        
        // Isi form dengan data tugas yang dipilih
        txtJudul.setText(task.getJudul());
        txtDeskripsi.setText(task.getDeskripsi());
        txtDeadline.setText(task.getDeadline());
        chkPenting.setSelected(task.isPenting());
        
        // Hapus tugas lama, nanti akan diganti dengan yang baru saat klik Tambah
        hapusTugasByIndex(selectedIndex);
    }
    
    // Method untuk hapus tugas (Perulangan, Array)
    private void hapusTugas() {
        int selectedIndex = listTugas.getSelectedIndex();
        
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, 
                "Pilih tugas yang ingin dihapus!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Yakin ingin menghapus tugas ini?", 
            "Konfirmasi", 
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            hapusTugasByIndex(selectedIndex);
            JOptionPane.showMessageDialog(this, "Tugas berhasil dihapus!");
        }
    }
    
    // Helper method untuk hapus berdasarkan index
    private void hapusTugasByIndex(int index) {
        // Geser array ke kiri (Perulangan)
        for (int i = index; i < jumlahTugas - 1; i++) {
            daftarTugas[i] = daftarTugas[i + 1];
        }
        jumlahTugas--;
        updateListTugas();
    }
    
    // Method untuk tandai selesai
    private void tandaiSelesai() {
        int selectedIndex = listTugas.getSelectedIndex();
        
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this, 
                "Pilih tugas yang ingin ditandai selesai!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        daftarTugas[selectedIndex].setSelesai(true);
        updateListTugas();
        
        JOptionPane.showMessageDialog(this, "Tugas ditandai selesai!");
    }
    
    // Main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ToDoListGUI());
    }
}