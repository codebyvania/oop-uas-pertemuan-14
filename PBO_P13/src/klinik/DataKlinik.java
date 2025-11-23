/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package klinik;

import Transaksi.DataKlinikKecantikan;
import Transaksi.DataTreatmentEntity;
import Transaksi.DbUtils;
import Transaksi.InsertPasien;
import java.util.List;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileSystemView;
import javax.swing.table.DefaultTableModel;
import klinik.DataPasienKlinik;
import klinik.DataTreatmentKlinik;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author User
 */
public class DataKlinik extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DataKlinik.class.getName());

    Connection conn;
    Statement stmt;
    PreparedStatement pstmt = null;

    String driver = "org.postgresql.Driver";
    String koneksi = "jdbc:postgresql://localhost:5432/PBO_P4";
    String user = "postgres";
    String password = "karina";
    InputStreamReader inputStreamReader = new InputStreamReader(System.in);
    BufferedReader input = new BufferedReader(inputStreamReader);

    public DataKlinik() {
        initComponents();
        showTable();
        showTableTreatment();
    }

    public void tampilkanData() {
        try {
            Class.forName(driver);
            conn = DriverManager.getConnection(koneksi, user, password);
            stmt = conn.createStatement();

            String sql = "SELECT * FROM data_pasien_klinik ORDER BY id_pasien";
            ResultSet rs = stmt.executeQuery(sql);

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID Pasien");
            model.addColumn("Nama");
            model.addColumn("Alamat");
            model.addColumn("Nomor Hp");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("id"),
                    rs.getString("nama"),
                    rs.getString("alamat"),
                    rs.getString("no_hp"),});
            }

            this.jTable1.setModel(model);

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage());
            e.printStackTrace();
        }

        showTable();

    }

    public void tampilkanDataTreatment() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Treatment");
        model.addColumn("Nama Pasien");
        model.addColumn("Treatment");
        model.addColumn("Harga");
        model.addColumn("Tanggal");

        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory("PBO_P13PU");
            em = emf.createEntityManager();

            java.util.List<DataTreatmentKlinik> list = em.createQuery(
                    "SELECT d FROM DataTreatmentKlinik d", DataTreatmentKlinik.class)
                    .getResultList();

            for (DataTreatmentKlinik d : list) {
                model.addRow(new Object[]{
                    d.getIdTreatment(),
                    d.getIdPasien() != null ? d.getIdPasien().getNamaPasien() : "-",
                    d.getNamaTreatment(),
                    d.getHargaTreatment(),
                    d.getTanggalTreatment()
                });
            }

            jTable2.setModel(model);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data treatment: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (em != null) {
                em.close();
            }
            if (emf != null) {
                emf.close();
            }

            showTableTreatment();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        CetakPasienbt = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnDownload = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        DeleteTreatmentbt = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        btnDownloadT = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(245, 240, 230));

        jLabel1.setBackground(new java.awt.Color(181, 111, 122));
        jLabel1.setFont(new java.awt.Font("Century Gothic", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(181, 111, 122));
        jLabel1.setText("data pasien");

        jTable1.setBackground(new java.awt.Color(181, 111, 122));
        jTable1.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jButton1.setBackground(new java.awt.Color(206, 150, 147));
        jButton1.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jButton1.setText("Insert");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(206, 150, 147));
        jButton2.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(206, 150, 147));
        jButton3.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jButton3.setText("Delete");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(206, 150, 147));
        jButton4.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jButton4.setText("Upload");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        CetakPasienbt.setBackground(new java.awt.Color(242, 238, 231));
        CetakPasienbt.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        CetakPasienbt.setText("Cetak");
        CetakPasienbt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CetakPasienbtActionPerformed(evt);
            }
        });

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Transaksi/1.png"))); // NOI18N

        jLabel5.setBackground(new java.awt.Color(181, 111, 122));
        jLabel5.setFont(new java.awt.Font("Gabriola", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(181, 111, 122));
        jLabel5.setText("V`beaute");

        btnDownload.setBackground(new java.awt.Color(206, 150, 147));
        btnDownload.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        btnDownload.setText("Download");
        btnDownload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDownloadActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(120, 120, 120)
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel5)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 581, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnDownload, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(0, 4, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(CetakPasienbt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel5))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 247, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton4)
                    .addComponent(jButton3)
                    .addComponent(btnDownload))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(CetakPasienbt)
                .addGap(30, 30, 30))
        );

        jTabbedPane1.addTab("Data Pasien", jPanel1);

        jPanel3.setBackground(new java.awt.Color(181, 111, 122));

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Century Gothic", 1, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("data treatment");

        jTable2.setBackground(new java.awt.Color(242, 238, 231));
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        jButton7.setBackground(new java.awt.Color(206, 150, 147));
        jButton7.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jButton7.setText("Insert");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(206, 150, 147));
        jButton8.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jButton8.setText("Update");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jButton9.setBackground(new java.awt.Color(242, 238, 231));
        jButton9.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jButton9.setText("Cetak");
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });

        DeleteTreatmentbt.setBackground(new java.awt.Color(206, 150, 147));
        DeleteTreatmentbt.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        DeleteTreatmentbt.setText("Delete");
        DeleteTreatmentbt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteTreatmentbtActionPerformed(evt);
            }
        });

        jButton11.setBackground(new java.awt.Color(206, 150, 147));
        jButton11.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jButton11.setText("Upload");
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Gabriola", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("V`beaute");

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Transaksi/2.png"))); // NOI18N

        btnDownloadT.setBackground(new java.awt.Color(206, 150, 147));
        btnDownloadT.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        btnDownloadT.setText("Download");
        btnDownloadT.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDownloadTActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(110, 110, 110)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton8, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(DeleteTreatmentbt, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton11, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnDownloadT, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 577, Short.MAX_VALUE)
                            .addComponent(jButton9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton7)
                    .addComponent(jButton8)
                    .addComponent(DeleteTreatmentbt)
                    .addComponent(jButton11)
                    .addComponent(btnDownloadT))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jButton9)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 607, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 445, Short.MAX_VALUE)
            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel2Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        jTabbedPane1.addTab("Data Treatment", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        InserPasien dialog = new InserPasien(this, true, this);
        dialog.setVisible(true);

    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        int baris = jTable1.getSelectedRow();
        if (baris >= 0) {
            String id = jTable1.getValueAt(baris, 0).toString();
            String nama = jTable1.getValueAt(baris, 1).toString();
            String alamat = jTable1.getValueAt(baris, 2).toString();
            String NoHp = jTable1.getValueAt(baris, 3).toString();

            UpdatePasien dialog = new UpdatePasien(this, true, this, id, nama, alamat, NoHp);
            dialog.setVisible(true);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed

        int baris = jTable1.getSelectedRow();
        if (baris >= 0) {
            // ambil ID Nasabah dari kolom pertama tabel
            String id = jTable1.getValueAt(baris, 0).toString();

            // panggil JDialog, kirim ID Nasabah
            DeletePasien dialog = new DeletePasien(this, true, id);
            dialog.setParentFrame(this); // kirim referensi parent
            dialog.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Pilih data Pasien dulu!");
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed

        JFileChooser jfc = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());
        int returnValue = jfc.showOpenDialog(null);

        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File filePilihan = jfc.getSelectedFile();
            System.out.println("yang dipilih : " + filePilihan.getAbsolutePath());

            EntityManagerFactory emf = Persistence.createEntityManagerFactory("PBO_P13PU");
            EntityManager em = emf.createEntityManager();

            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(new FileInputStream(filePilihan), "UTF-8"))) {

                String baris;
                em.getTransaction().begin();

                while ((baris = br.readLine()) != null) {

                    // Hilangkan BOM jika ada
                    if (baris.startsWith("\uFEFF")) {
                        baris = baris.substring(1);
                    }

                    String[] data = baris.split(",");

                    // Pastikan minimal ada 4 kolom
                    if (data.length < 4) {
                        continue;
                    }

                    // TRIM semua karakter tersembunyi
                    String id = clean(data[0]);
                    String nama = clean(data[1]);
                    String alamat = clean(data[2]);
                    String noHp = clean(data[3]);

                    // Validasi
                    if (id.isEmpty() || nama.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Data tidak lengkap: " + baris);
                        continue;
                    }

                    DataPasienKlinik p = new DataPasienKlinik();
                    p.setIdPasien(id);
                    p.setNamaPasien(nama);
                    p.setAlamat(alamat);
                    p.setNomorHp(noHp);

                    em.persist(p);
                }

                em.getTransaction().commit();
                JOptionPane.showMessageDialog(null, "Sukses diinput");
                showTable();

            } catch (Exception ex) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                Logger.getLogger(DataKlinikKecantikan.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat upload");
            } finally {
                em.close();
                emf.close();
            }
        }
    }

// Fungsi helper untuk membersihkan karakter aneh
    private String clean(String str) {
        if (str == null) {
            return "";
        }
        return str
                .replace("\uFEFF", "") // hapus BOM
                .replace("\u00A0", "") // hapus NBSP
                .replaceAll("\\s+", " ") // ganti banyak spasi jadi 1 spasi
                .trim();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void CetakPasienbtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CetakPasienbtActionPerformed
        JasperReport reports;

        String path = ".\\\\src\\\\klinik\\\\ReportPasienKlinik.jasper";
        try {
            try {
                Class.forName(driver);
                conn = DriverManager.getConnection(koneksi, user, password);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(DataKlinikKecantikan.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                Logger.getLogger(DataKlinikKecantikan.class.getName()).log(Level.SEVERE, null, ex);
            }

            reports = (JasperReport) JRLoader.loadObjectFromFile(path);
            JasperPrint jprint = JasperFillManager.fillReport(reports, null, conn);
            JasperViewer jviewer = new JasperViewer(jprint, false);
            jviewer.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            jviewer.setVisible(true);
        } catch (JRException ex) {
            Logger.getLogger(DataKlinikKecantikan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_CetakPasienbtActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        InsertTreatment insertDialog = new InsertTreatment(this, true);
        insertDialog.setParentFrame(this); // 👉 kirim referensi ke parent frame
        insertDialog.setVisible(true);
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        int selectedRow = jTable2.getSelectedRow();

        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Silakan pilih row yang ingin diupdate!");
            return;
        }

        try {
            // ================================
            // 1. Ambil data dari JTable (URUTAN BENAR)
            // ================================
            String idTreatment = String.valueOf(jTable2.getValueAt(selectedRow, 0));
            String namaTreatment = String.valueOf(jTable2.getValueAt(selectedRow, 1));

            // Harga
            Object hargaObj = jTable2.getValueAt(selectedRow, 2);
            BigInteger hargaTreatment = BigInteger.ZERO;

            if (hargaObj == null) {
                JOptionPane.showMessageDialog(this, "Harga tidak boleh kosong!");
                return;
            }

            if (hargaObj instanceof BigInteger) {
                hargaTreatment = (BigInteger) hargaObj;
            } else {
                String cleanHarga = hargaObj.toString().replaceAll("[^0-9]", "");
                if (cleanHarga.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Format harga tidak valid!");
                    return;
                }
                hargaTreatment = new BigInteger(cleanHarga);
            }

            // Tanggal
            Object tglObj = jTable2.getValueAt(selectedRow, 3);
            Date tanggalTreatment;

            try {
                tanggalTreatment = new SimpleDateFormat("yyyy-MM-dd")
                        .parse(tglObj.toString().trim());
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Format tanggal tidak valid! Gunakan yyyy-MM-dd");
                return;
            }

            // ID Pasien
            String idPasien = String.valueOf(jTable2.getValueAt(selectedRow, 4));

            // ================================
            // 4. Buka JDialog Update Treatment
            // ================================
            UpdateTreatment updateDialog = new UpdateTreatment(this, true);

            updateDialog.setDataTreatment(
                    idTreatment,
                    idPasien,
                    namaTreatment,
                    hargaTreatment,
                    tanggalTreatment
            );

            updateDialog.setLocationRelativeTo(this);
            updateDialog.setVisible(true);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat mengambil data tabel.");
        }

// Refresh tabel setelah update
        showTableTreatment();

    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        JasperReport reports;

        String path = ".\\\\src\\\\klinik\\\\TreatmentReport.jasper";
        try {
            try {
                Class.forName(driver);
                conn = DriverManager.getConnection(koneksi, user, password);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(DataKlinikKecantikan.class.getName()).log(Level.SEVERE, null, ex);
            } catch (SQLException ex) {
                Logger.getLogger(DataKlinikKecantikan.class.getName()).log(Level.SEVERE, null, ex);
            }

            reports = (JasperReport) JRLoader.loadObjectFromFile(path);
            JasperPrint jprint = JasperFillManager.fillReport(reports, null, conn);
            JasperViewer jviewer = new JasperViewer(jprint, false);
            jviewer.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
            jviewer.setVisible(true);
        } catch (JRException ex) {
            Logger.getLogger(DataKlinikKecantikan.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton9ActionPerformed

    private void DeleteTreatmentbtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteTreatmentbtActionPerformed
        int row = jTable2.getSelectedRow();
        if (row >= 0) {
            String idTreatment = jTable2.getValueAt(row, 0).toString();

            DeleteTreatment dialog = new DeleteTreatment(this, true, idTreatment);
            dialog.setParentFrame(this); // 👉 wajib, biar bisa refresh tabel
            dialog.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Pilih data yang ingin dihapus!");
        }
    }//GEN-LAST:event_DeleteTreatmentbtActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
                                         
    JFileChooser jfc = new JFileChooser(FileSystemView.getFileSystemView().getHomeDirectory());
    int returnValue = jfc.showOpenDialog(null);

    if (returnValue == JFileChooser.APPROVE_OPTION) {
        File filePilihan = jfc.getSelectedFile();
        System.out.println("Yang dipilih : " + filePilihan.getAbsolutePath());

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PBO_P13PU");
        EntityManager em = emf.createEntityManager();

        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();

        try (BufferedReader br = new BufferedReader(new FileReader(filePilihan))) {
            String baris;
            String pemisah = ",";

            em.getTransaction().begin();

            while ((baris = br.readLine()) != null) {
                if (baris.trim().isEmpty()) continue;

                String[] data = baris.split(pemisah, -1);

                if (data.length < 4) {
                    System.err.println("❌ Data tidak lengkap: " + baris);
                    continue;
                }

                String idPasien = data[0].replace("\uFEFF", "").trim();
                String idTreatment = data[1].trim();
                String namaTreatment = data[2].trim();
                String hargaTreatmentStr = data[3].trim();
                String tanggalStr = data.length > 4 ? data[4].trim() : "";

                if (idTreatment.isEmpty() || idPasien.isEmpty()) {
                    System.err.println("❌ ID Pasien atau ID Treatment kosong, dilewati: " + baris);
                    continue;
                }

                DataPasienKlinik pasien = em.find(DataPasienKlinik.class, idPasien);
                if (pasien == null) {
                    System.err.println("⚠️ Pasien dengan ID " + idPasien + " tidak ditemukan, dilewati.");
                    continue;
                }

                DataTreatmentKlinik t = new DataTreatmentKlinik();
                t.setIdTreatment(idTreatment);
                t.setNamaTreatment(namaTreatment.isEmpty() ? "-" : namaTreatment);
                t.setIdPasien(pasien);

                // Konversi harga
                try {
                    String cleanHarga = hargaTreatmentStr.replaceAll("[^\\d.]", "");
                    t.setHargaTreatment(!cleanHarga.isEmpty() ? new BigDecimal(cleanHarga) : BigDecimal.ZERO);
                } catch (NumberFormatException e) {
                    System.err.println("Format harga tidak valid: " + hargaTreatmentStr);
                    t.setHargaTreatment(BigDecimal.ZERO);
                }

                // Konversi tanggal (dari dd/MM/yyyy ke yyyy-MM-dd)
                String tanggalDisplay = "-";
                if (!tanggalStr.isEmpty() && !tanggalStr.equals("-")) {
                    try {
                        java.util.Date date = new java.text.SimpleDateFormat("dd/MM/yyyy").parse(tanggalStr);
                        t.setTanggalTreatment(date);
                        // Format untuk display JTable: yyyy-MM-dd
                        tanggalDisplay = new java.text.SimpleDateFormat("yyyy-MM-dd").format(date);
                    } catch (java.text.ParseException e) {
                        System.err.println("Format tanggal tidak valid: " + tanggalStr);
                        t.setTanggalTreatment(null);
                    }
                } else {
                    t.setTanggalTreatment(null);
                }

                // Simpan ke database
                em.persist(t);

                // Tambahkan row ke JTable
                model.addRow(new Object[]{
                    t.getIdTreatment(),
                    t.getIdPasien().getIdPasien(),
                    t.getNamaTreatment(),
                    t.getHargaTreatment(),
                    tanggalDisplay
                });
            }

            em.getTransaction().commit();
            JOptionPane.showMessageDialog(null, "✅ Sukses diinput");

        } catch (FileNotFoundException ex) {
            Logger.getLogger(DataKlinikKecantikan.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "File tidak ditemukan");
        } catch (IOException ex) {
            Logger.getLogger(DataKlinikKecantikan.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Gagal membaca file");
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            Logger.getLogger(DataKlinikKecantikan.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat upload");
        } finally {
            em.close();
            emf.close();
        }
    }
    }//GEN-LAST:event_jButton11ActionPerformed

    private void btnDownloadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDownloadActionPerformed

        JFileChooser jfc = new JFileChooser();
        jfc.setCurrentDirectory(new File(System.getProperty("user.home"))); 
        jfc.setDialogTitle("Simpan CSV");
        jfc.setFileSelectionMode(JFileChooser.FILES_ONLY); 

        int userSelection = jfc.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = jfc.getSelectedFile();

            
            if (!fileToSave.getAbsolutePath().toLowerCase().endsWith(".csv")) {
                fileToSave = new File(fileToSave.getAbsolutePath() + ".csv");
            }

            
            if (fileToSave.getParentFile() == null || !fileToSave.getParentFile().exists()) {
                JOptionPane.showMessageDialog(null, "Folder tidak valid. Pilih folder lain.");
                return;
            }

            EntityManagerFactory emf = Persistence.createEntityManagerFactory("PBO_P13PU");
            EntityManager em = emf.createEntityManager();

            try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                    new FileOutputStream(fileToSave), "UTF-8"))) {

                List<DataPasienKlinik> listPasien = em.createQuery(
                        "SELECT p FROM DataPasienKlinik p", DataPasienKlinik.class)
                        .getResultList();

                for (DataPasienKlinik p : listPasien) {
                   
                    String line = String.format("%s,%s,%s,%s",
                            p.getIdPasien(),
                            p.getNamaPasien(),
                            p.getAlamat(),
                            p.getNomorHp());
                    bw.write(line);
                    bw.newLine();
                }

                bw.flush();
                JOptionPane.showMessageDialog(null, "CSV berhasil disimpan: " + fileToSave.getAbsolutePath());

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat download CSV");
            } finally {
                em.close();
                emf.close();
            }
        }

    }//GEN-LAST:event_btnDownloadActionPerformed

    private void btnDownloadTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDownloadTActionPerformed

        JFileChooser jfc = new JFileChooser();
        jfc.setCurrentDirectory(new File(System.getProperty("user.home"))); // default folder: user home
        jfc.setDialogTitle("Simpan CSV");
        jfc.setFileSelectionMode(JFileChooser.FILES_ONLY); // hanya file

        int userSelection = jfc.showSaveDialog(null);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = jfc.getSelectedFile();

            // Tambahkan .csv jika belum ada
            if (!fileToSave.getAbsolutePath().toLowerCase().endsWith(".csv")) {
                fileToSave = new File(fileToSave.getAbsolutePath() + ".csv");
            }

            // Cek folder valid
            if (fileToSave.getParentFile() == null || !fileToSave.getParentFile().exists()) {
                JOptionPane.showMessageDialog(null, "Folder tidak valid. Pilih folder lain.");
                return;
            }

            EntityManagerFactory emf = Persistence.createEntityManagerFactory("PBO_P13PU");
            EntityManager em = emf.createEntityManager();

            try (BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(
                    new FileOutputStream(fileToSave), "UTF-8"))) {

                // Ambil semua treatment
                List<DataTreatmentKlinik> listTreatment = em.createQuery(
                        "SELECT t FROM DataTreatmentKlinik t", DataTreatmentKlinik.class)
                        .getResultList();

                for (DataTreatmentKlinik t : listTreatment) {
                    // CSV tanpa header dan tanpa tanda kutip
                    String line = String.format("%s,%s,%s,%s,%s",
                            t.getIdPasien().getIdPasien(),
                            t.getIdTreatment(),
                            t.getNamaTreatment(),
                            t.getHargaTreatment(),
                            t.getTanggalTreatment() != null
                            ? new java.text.SimpleDateFormat("dd/MM/yyyy").format(t.getTanggalTreatment())
                            : "");
                    bw.write(line);
                    bw.newLine();
                }

                bw.flush();
                JOptionPane.showMessageDialog(null, "CSV berhasil disimpan: " + fileToSave.getAbsolutePath());

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat download CSV");
            } finally {
                em.close();
                emf.close();
            }
        }
    }//GEN-LAST:event_btnDownloadTActionPerformed

    public void showTable() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PBO_P13PU");
        EntityManager em = emf.createEntityManager();

        try {
            // Query semua pasien
            List<DataPasienKlinik> list = em.createQuery(
                    "SELECT p FROM DataPasienKlinik p ORDER BY p.idPasien"
                    + "",
                    DataPasienKlinik.class
            ).getResultList();

            // Model tabel manual
            DefaultTableModel model = new DefaultTableModel(
                    new Object[]{"ID", "Nama", "Alamat", "No HP"}, 0
            );

            for (DataPasienKlinik p : list) {
                model.addRow(new Object[]{
                    p.getIdPasien(),
                    p.getNamaPasien(),
                    p.getAlamat(),
                    p.getNomorHp()
                });
            }

            jTable1.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Gagal load tabel: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
        }
    }

    public void showTableTreatment() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PBO_P13PU");
        EntityManager em = emf.createEntityManager();

        try {
            List<DataTreatmentKlinik> list = em.createQuery(
                    "SELECT t FROM DataTreatmentKlinik t ORDER BY t.idTreatment",
                    DataTreatmentKlinik.class
            ).getResultList();

            DefaultTableModel model = new DefaultTableModel(
                    new Object[]{"ID Treatment", "Nama Pasien", "Nama Treatment", "Harga", "Tanggal"}, 0
            );

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            for (DataTreatmentKlinik t : list) {

                // Format tanggal biar gak ada jam
                String tanggal = "";
                if (t.getTanggalTreatment() != null) {
                    tanggal = sdf.format(t.getTanggalTreatment());
                }

                String namaPasien = t.getIdPasien() != null ? t.getIdPasien().getNamaPasien() : "-";
                String idPasien = t.getIdPasien() != null ? t.getIdPasien().getIdPasien() : "";

                model.addRow(new Object[]{
                    t.getIdTreatment(),
                    t.getIdPasien().getNamaPasien(),
                    t.getNamaTreatment(),
                    t.getHargaTreatment(),
                    tanggal, // sudah bersih
                    idPasien
                });
            }

            jTable2.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Gagal load tabel treatment: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
        }
    }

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
        java.awt.EventQueue.invokeLater(() -> new DataKlinik().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton CetakPasienbt;
    private javax.swing.JButton DeleteTreatmentbt;
    private javax.swing.JButton btnDownload;
    private javax.swing.JButton btnDownloadT;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    // End of variables declaration//GEN-END:variables
}
