    /*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
     */
    package form;
    import koneksi.Koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;
import java.util.HashMap;
import java.io.InputStream;

    /**
     *
     * @author FEBRIANO RAHO
     */
    public class FormTiket extends javax.swing.JFrame {

        private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormTiket.class.getName());

        /**
         * Creates new form FormTiket
         */
        public FormTiket() {
    initComponents();
    tampilData();
} 
        private void tampilData() {
    DefaultTableModel model = new DefaultTableModel();

    model.addColumn("ID");
    model.addColumn("Kode Tiket");
    model.addColumn("Nama Event");
    model.addColumn("Jenis Event");
    model.addColumn("Kategori Tiket");
    model.addColumn("Tanggal Event");
    model.addColumn("Harga");
    model.addColumn("Stok");
    model.addColumn("Lokasi");
    model.addColumn("Status");
    model.addColumn("Deskripsi");

    try {
        Connection conn = Koneksi.getKoneksi();
        String sql = "SELECT * FROM tb_tiket";
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("id_tiket"),
                rs.getString("kode_tiket"),
                rs.getString("nama_event"),
                rs.getString("jenis_event"),
                rs.getString("kategori_tiket"),
                rs.getDate("tanggal_event"),
                rs.getBigDecimal("harga"),
                rs.getInt("stok"),
                rs.getString("lokasi"),
                rs.getString("status_event"),
                rs.getString("deskripsi")
            });
        }

        tblTiket.setModel(model);

        rs.close();
        ps.close();
        conn.close();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
            "Gagal menampilkan data: " + e.getMessage());
    }
}        
       
private void simpanData() {
    String sql = "INSERT INTO tb_tiket "
            + "(kode_tiket, nama_event, kategori_tiket, jenis_event, "
            + "tanggal_event, harga, stok, lokasi, status_event, deskripsi) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try {
        if (txtKodeTiket.getText().trim().isEmpty()
                || txtNamaEvent.getText().trim().isEmpty()
                || txtLokasi.getText().trim().isEmpty()
                || txtHarga.getText().trim().isEmpty()
                || txtStok.getText().trim().isEmpty()
                || dcTanggalEvent.getDate() == null) {

            JOptionPane.showMessageDialog(this,
                    "Lengkapi data wajib terlebih dahulu!");
            return;
        }

        if (!rbEvent.isSelected() && !rbWahana.isSelected()) {
            JOptionPane.showMessageDialog(this,
                    "Pilih Kategori Tiket terlebih dahulu!");
            return;
        }

        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, txtKodeTiket.getText().trim());
        ps.setString(2, txtNamaEvent.getText().trim());

        String kategoriTiket = rbEvent.isSelected()
                ? "Event" : "Wahana";
        ps.setString(3, kategoriTiket);

        ps.setString(4, cbKategori.getSelectedItem().toString());

        java.util.Date tanggal = dcTanggalEvent.getDate();
        ps.setDate(5, new java.sql.Date(tanggal.getTime()));

        ps.setBigDecimal(6,
                new BigDecimal(txtHarga.getText().trim()));
        ps.setInt(7, Integer.parseInt(txtStok.getText().trim()));
        ps.setString(8, txtLokasi.getText().trim());
        ps.setString(9, cbStatus.getSelectedItem().toString());
        ps.setString(10, txtDeskripsi.getText().trim());

        ps.executeUpdate();

        JOptionPane.showMessageDialog(this,
                "Data tiket berhasil disimpan!");

        ps.close();
        conn.close();

        tampilData();

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "Harga dan stok harus berupa angka!");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Gagal menyimpan data: " + e.getMessage());
    }
}
 
  
private void ubahData() {
    int baris = tblTiket.getSelectedRow();

    if (baris == -1) {
        JOptionPane.showMessageDialog(this,
                "Pilih data yang ingin diubah dari tabel!");
        return;
    }

    String sql = "UPDATE tb_tiket SET "
            + "kode_tiket=?, nama_event=?, kategori_tiket=?, "
            + "jenis_event=?, tanggal_event=?, harga=?, stok=?, "
            + "lokasi=?, status_event=?, deskripsi=? "
            + "WHERE id_tiket=?";

    try {
        if (txtKodeTiket.getText().trim().isEmpty()
                || txtNamaEvent.getText().trim().isEmpty()
                || txtLokasi.getText().trim().isEmpty()
                || txtHarga.getText().trim().isEmpty()
                || txtStok.getText().trim().isEmpty()
                || dcTanggalEvent.getDate() == null) {
            JOptionPane.showMessageDialog(this,
                    "Lengkapi data wajib terlebih dahulu!");
            return;
        }

        if (!rbEvent.isSelected() && !rbWahana.isSelected()) {
            JOptionPane.showMessageDialog(this,
                    "Pilih Kategori Tiket terlebih dahulu!");
            return;
        }

        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, txtKodeTiket.getText().trim());
        ps.setString(2, txtNamaEvent.getText().trim());
        ps.setString(3, rbEvent.isSelected() ? "Event" : "Wahana");
        ps.setString(4, cbKategori.getSelectedItem().toString());

        java.util.Date tanggal = dcTanggalEvent.getDate();
        ps.setDate(5, new java.sql.Date(tanggal.getTime()));

        ps.setBigDecimal(6, new BigDecimal(txtHarga.getText().trim()));
        ps.setInt(7, Integer.parseInt(txtStok.getText().trim()));
        ps.setString(8, txtLokasi.getText().trim());
        ps.setString(9, cbStatus.getSelectedItem().toString());
        ps.setString(10, txtDeskripsi.getText().trim());
        ps.setInt(11, Integer.parseInt(
                tblTiket.getValueAt(baris, 0).toString()));

        ps.executeUpdate();

        JOptionPane.showMessageDialog(this,
                "Data tiket berhasil diubah!");

        ps.close();
        conn.close();
        tampilData();

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this,
                "Harga dan stok harus berupa angka!");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Gagal mengubah data: " + e.getMessage());
    }
}
     
      
private void pilihData() {
    int baris = tblTiket.getSelectedRow();

    if (baris != -1) {
        txtKodeTiket.setText(tblTiket.getValueAt(baris, 1).toString());
        txtNamaEvent.setText(tblTiket.getValueAt(baris, 2).toString());

        String kategori = tblTiket.getValueAt(baris, 3).toString();

        if (kategori.equals("Event")) {
            rbEvent.setSelected(true);
        } else {
            rbWahana.setSelected(true);
        }

        cbKategori.setSelectedItem(
                tblTiket.getValueAt(baris, 4).toString());

        try {
            java.util.Date tanggal = new java.text.SimpleDateFormat("yyyy-MM-dd")
                    .parse(tblTiket.getValueAt(baris, 5).toString());
            dcTanggalEvent.setDate(tanggal);
        } catch (java.text.ParseException e) {
            JOptionPane.showMessageDialog(this,
                    "Format tanggal tidak valid!");
        }

        txtHarga.setText(tblTiket.getValueAt(baris, 6).toString());
        txtStok.setText(tblTiket.getValueAt(baris, 7).toString());
        txtLokasi.setText(tblTiket.getValueAt(baris, 8).toString());
        cbStatus.setSelectedItem(tblTiket.getValueAt(baris, 9).toString());
        txtDeskripsi.setText(tblTiket.getValueAt(baris, 10).toString());
    }
}

     
private void hapusData() {
    int baris = tblTiket.getSelectedRow();

    if (baris == -1) {
        JOptionPane.showMessageDialog(this,
                "Pilih data yang ingin dihapus dari tabel!");
        return;
    }

    int konfirmasi = JOptionPane.showConfirmDialog(this,
            "Yakin ingin menghapus data tiket ini?",
            "Konfirmasi Hapus",
            JOptionPane.YES_NO_OPTION);

    if (konfirmasi == JOptionPane.YES_OPTION) {
        String sql = "DELETE FROM tb_tiket WHERE id_tiket=?";

        try {
            Connection conn = Koneksi.getKoneksi();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, Integer.parseInt(
                    tblTiket.getValueAt(baris, 0).toString()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Data tiket berhasil dihapus!");

            ps.close();
            conn.close();
            tampilData();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menghapus data: " + e.getMessage());
        }
    }
}

    
private void resetForm() {
    txtKodeTiket.setText("");
    txtNamaEvent.setText("");
    bgJenisEvent.clearSelection();
    cbKategori.setSelectedIndex(0);
    dcTanggalEvent.setDate(null);
    txtHarga.setText("");
    txtStok.setText("");
    txtLokasi.setText("");
    cbStatus.setSelectedIndex(0);
    txtDeskripsi.setText("");
    txtCari.setText("");
    tblTiket.clearSelection();
}
 

private void cariData() {
    DefaultTableModel model = new DefaultTableModel();

    model.addColumn("ID");
    model.addColumn("Kode Tiket");
    model.addColumn("Nama Event");
    model.addColumn("Jenis Event");
    model.addColumn("Kategori Tiket");
    model.addColumn("Tanggal Event");
    model.addColumn("Harga");
    model.addColumn("Stok");
    model.addColumn("Lokasi");
    model.addColumn("Status");
    model.addColumn("Deskripsi");

    String keyword = txtCari.getText().trim();

    String sql = "SELECT * FROM tb_tiket "
            + "WHERE kode_tiket LIKE ? OR nama_event LIKE ?";

    try {
        Connection conn = Koneksi.getKoneksi();
        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, "%" + keyword + "%");
        ps.setString(2, "%" + keyword + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("id_tiket"),
                rs.getString("kode_tiket"),
                rs.getString("nama_event"),
                rs.getString("jenis_event"),
                rs.getString("kategori_tiket"),
                rs.getDate("tanggal_event"),
                rs.getBigDecimal("harga"),
                rs.getInt("stok"),
                rs.getString("lokasi"),
                rs.getString("status_event"),
                rs.getString("deskripsi")
            });
        }

        tblTiket.setModel(model);

        rs.close();
        ps.close();
        conn.close();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this,
                "Gagal mencari data: " + e.getMessage());
    }
}


        
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bgJenisEvent = new javax.swing.ButtonGroup();
        lblJudul = new javax.swing.JLabel();
        lblKodeTiket = new javax.swing.JLabel();
        lblNamaEvent = new javax.swing.JLabel();
        txtKodeTiket = new javax.swing.JTextField();
        txtNamaEvent = new javax.swing.JTextField();
        lblJenisEvent = new javax.swing.JLabel();
        lblLokasi = new javax.swing.JLabel();
        txtLokasi = new javax.swing.JTextField();
        rbEvent = new javax.swing.JRadioButton();
        rbWahana = new javax.swing.JRadioButton();
        dcTanggalEvent = new com.toedter.calendar.JDateChooser();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cbKategori = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        txtHarga = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtStok = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        cbStatus = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDeskripsi = new javax.swing.JTextArea();
        btnSimpan = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblTiket = new javax.swing.JTable();
        btnCetak = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblJudul.setText("FORM DATA TIKET EVENT & WAHANA WISATA");

        lblKodeTiket.setText("Kode Tiket");

        lblNamaEvent.setText("Nama Event");

        lblJenisEvent.setText("Kategori Tiket");

        lblLokasi.setText("Lokasi");

        txtLokasi.addActionListener(this::txtLokasiActionPerformed);

        bgJenisEvent.add(rbEvent);
        rbEvent.setText("Event");

        bgJenisEvent.add(rbWahana);
        rbWahana.setText("Wahana");

        jLabel1.setText("Tanggal Event");

        jLabel2.setText("Jenis Event");

        cbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Reguler", "VIP", "VVIP", " " }));

        jLabel3.setText("Harga Tiket");

        jLabel4.setText("Stok Tiket");

        jLabel5.setText("Status Event");

        cbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Akan Datang", "Berlangsung", "Selesai", " " }));

        jLabel6.setText("Deskripsi Event");

        txtDeskripsi.setColumns(20);
        txtDeskripsi.setRows(5);
        jScrollPane1.setViewportView(txtDeskripsi);

        btnSimpan.setText("SIMPAN ");
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        btnUbah.setText("UBAH");
        btnUbah.addActionListener(this::btnUbahActionPerformed);

        btnHapus.setText("HAPUS");
        btnHapus.addActionListener(this::btnHapusActionPerformed);

        btnReset.setText("RESET");
        btnReset.addActionListener(this::btnResetActionPerformed);

        jLabel7.setText("Cari Data");

        txtCari.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCariKeyReleased(evt);
            }
        });

        btnCari.setText("CARI");
        btnCari.addActionListener(this::btnCariActionPerformed);

        tblTiket.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Kode Tiket", "Nama Event", "Jenis Event ", "Lokasi", "Tanggal Event", "Kategori", "Harga", "Stok", "Status", "Deskripsi "
            }
        ));
        tblTiket.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTiketMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblTiket);

        btnCetak.setText("CETAK LAPORAN");
        btnCetak.addActionListener(this::btnCetakActionPerformed);

        btnLogout.setText("LOGOUT");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(57, 57, 57)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblJenisEvent)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(rbEvent)
                                        .addGap(18, 18, 18)
                                        .addComponent(rbWahana))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(lblKodeTiket, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(27, 27, 27))
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(lblNamaEvent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addGap(25, 25, 25)))
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(txtKodeTiket, javax.swing.GroupLayout.DEFAULT_SIZE, 175, Short.MAX_VALUE)
                                            .addComponent(txtNamaEvent)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(lblLokasi, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(36, 36, 36)
                                        .addComponent(txtLokasi, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(dcTanggalEvent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                                .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 74, Short.MAX_VALUE))
                                            .addComponent(jLabel5))
                                        .addGap(28, 28, 28)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addGroup(layout.createSequentialGroup()
                                                .addGap(6, 6, 6)
                                                .addComponent(cbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(txtStok, javax.swing.GroupLayout.DEFAULT_SIZE, 176, Short.MAX_VALUE)
                                            .addComponent(txtHarga)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel6)
                                        .addGap(18, 18, 18)
                                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(54, 54, 54)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnSimpan)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnUbah)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnHapus)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnReset)
                                        .addGap(6, 6, 6))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(32, 32, 32)
                                        .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnCari)))
                                .addGap(28, 28, 28)
                                .addComponent(btnCetak)
                                .addGap(18, 18, 18)
                                .addComponent(btnLogout)))
                        .addGap(0, 16, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblJudul, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblKodeTiket)
                    .addComponent(txtKodeTiket, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNamaEvent)
                    .addComponent(txtNamaEvent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblJenisEvent)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbEvent)
                    .addComponent(rbWahana))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblLokasi, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtLokasi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(dcTanggalEvent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(txtStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(cbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(58, 58, 58)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnSimpan)
                            .addComponent(btnUbah)
                            .addComponent(btnHapus)
                            .addComponent(btnReset))
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnCari)
                            .addComponent(btnCetak)
                            .addComponent(btnLogout)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(329, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtLokasiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtLokasiActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtLokasiActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
                                                 
    int pilihan = JOptionPane.showConfirmDialog(
        this,
        "Yakin ingin menyimpan data tiket?",
        "Konfirmasi Simpan",
        JOptionPane.YES_NO_OPTION
    );

    if (pilihan == JOptionPane.YES_OPTION) {
        simpanData();
    
}

    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUbahActionPerformed
                                                                               
    int pilihan = JOptionPane.showConfirmDialog(
        this,
        "Yakin ingin mengubah data tiket?",
        "Konfirmasi Ubah",
        JOptionPane.YES_NO_OPTION
    );

    if (pilihan == JOptionPane.YES_OPTION) {
        ubahData();
    }

    }//GEN-LAST:event_btnUbahActionPerformed

    private void tblTiketMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTiketMouseClicked
        pilihData();
    }//GEN-LAST:event_tblTiketMouseClicked

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        hapusData();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        resetForm();
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        cariData();
    }//GEN-LAST:event_btnCariActionPerformed

    private void txtCariKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCariKeyReleased
        cariData();
    }//GEN-LAST:event_txtCariKeyReleased

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
         try {
           InputStream reportStream = getClass().getResourceAsStream("/report/LaporanTiket.jrxml");

        if (reportStream == null) {
            JOptionPane.showMessageDialog(this, "File laporan tidak ditemukan!");
            return;
        }

        net.sf.jasperreports.engine.JasperReport report =
                JasperCompileManager.compileReport(reportStream);
        java.io.File fileJasper = new java.io.File(
    "src/report/LaporanTiket.jasper"
);
        net.sf.jasperreports.engine.util.JRSaver.saveObject(
    report,
    fileJasper.getAbsolutePath()
);
        Connection conn = Koneksi.getKoneksi();

        JasperPrint print = JasperFillManager.fillReport(
                report, new HashMap<>(), conn
        );

        JasperViewer.viewReport(print, false);

        reportStream.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal mencetak laporan: " + e.getMessage());
    }
    }//GEN-LAST:event_btnCetakActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        int pilihan = JOptionPane.showConfirmDialog(
    this,
    "Yakin ingin logout?",
    "Konfirmasi Logout",
    JOptionPane.YES_NO_OPTION
);

if (pilihan == JOptionPane.YES_OPTION) {
    new FormLogin().setVisible(true);
    this.dispose();
}
    }//GEN-LAST:event_btnLogoutActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FormTiket().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup bgJenisEvent;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cbKategori;
    private javax.swing.JComboBox<String> cbStatus;
    private com.toedter.calendar.JDateChooser dcTanggalEvent;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblJenisEvent;
    private javax.swing.JLabel lblJudul;
    private javax.swing.JLabel lblKodeTiket;
    private javax.swing.JLabel lblLokasi;
    private javax.swing.JLabel lblNamaEvent;
    private javax.swing.JRadioButton rbEvent;
    private javax.swing.JRadioButton rbWahana;
    private javax.swing.JTable tblTiket;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextArea txtDeskripsi;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtKodeTiket;
    private javax.swing.JTextField txtLokasi;
    private javax.swing.JTextField txtNamaEvent;
    private javax.swing.JTextField txtStok;
    // End of variables declaration//GEN-END:variables
}
