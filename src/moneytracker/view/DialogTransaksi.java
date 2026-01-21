
package moneytracker.view;

import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;
import moneytracker.config.Koneksi;
import java.text.NumberFormat;
import java.util.Locale;


public class DialogTransaksi extends javax.swing.JDialog {

    
    public DialogTransaksi(java.awt.Frame parent, boolean modal) {
        super(parent, "Tambah Transaksi", true);
        initComponents();
        
        loadComboAkun();
        loadComboKategori(); 
    }

    private void loadComboAkun() {
        try {
            String sql = "SELECT id_akun, nama_akun FROM akun";
            Connection c = Koneksi.getConnection();
            Statement s = c.createStatement();
            ResultSet r = s.executeQuery(sql);

            cmbAkun.removeAllItems();

            while (r.next()) {
                cmbAkun.addItem(
                    r.getInt("id_akun") + " - " + r.getString("nama_akun")
                );
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    
    private void loadComboKategori() {
        try {
            String jenis = cmbJenisTransaksi.getSelectedItem().toString();

            String sql = """
                SELECT id_kategori, nama_kategori
                FROM kategori
                WHERE tipe=? AND status='AKTIF'
            """;

            Connection c = Koneksi.getConnection();
            PreparedStatement p = c.prepareStatement(sql);
            p.setString(1, jenis);

            ResultSet r = p.executeQuery();

            cmbKategori.removeAllItems();

            while (r.next()) {
                cmbKategori.addItem(
                    r.getInt("id_kategori") + " - " + r.getString("nama_kategori")
                );
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        cmbJenisTransaksi = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        cmbAkun = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cmbKategori = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtNominal = new javax.swing.JTextField();
        btnProses = new javax.swing.JButton();
        txtTanggal = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        cmbJenisTransaksi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pemasukan", "Pengeluaran" }));
        cmbJenisTransaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbJenisTransaksiActionPerformed(evt);
            }
        });

        jLabel1.setText("Jenis Transaksi");

        jLabel2.setText("Pilih Akun");

        cmbAkun.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel3.setText("Pilih Kategori");

        cmbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel4.setText("Tanggal");

        jLabel5.setText("Nominal");

        txtNominal.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtNominalFocusLost(evt);
            }
        });
        txtNominal.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNominalKeyTyped(evt);
            }
        });

        btnProses.setText("Proses");
        btnProses.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProsesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(cmbKategori, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtNominal, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbJenisTransaksi, 0, 127, Short.MAX_VALUE)
                            .addComponent(cmbAkun, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtTanggal, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(btnProses)))
                .addGap(50, 50, 50))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(txtTanggal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cmbJenisTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbAkun, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtNominal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addComponent(btnProses)
                .addContainerGap(74, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cmbJenisTransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbJenisTransaksiActionPerformed
        loadComboKategori();
    }//GEN-LAST:event_cmbJenisTransaksiActionPerformed

    private void btnProsesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProsesActionPerformed
        if (txtNominal.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nominal tidak boleh kosong");
            return;
        }

        try {
            Connection c = Koneksi.getConnection();
            c.setAutoCommit(false);

            // Ambil ID Akun
            String akunItem = cmbAkun.getSelectedItem().toString();
            int idAkun = Integer.parseInt(akunItem.split(" - ")[0]);

            // Ambil ID Kategori
            String kategoriItem = cmbKategori.getSelectedItem().toString();
            int idKategori = Integer.parseInt(kategoriItem.split(" - ")[0]);

            String jenis = cmbJenisTransaksi.getSelectedItem().toString();
            double nominal = Double.parseDouble(txtNominal.getText());
            
            // Ambil saldo akun
            double saldoAkun = 0;

            String sqlSaldo = "SELECT saldo FROM akun WHERE id_akun=?";
            PreparedStatement psSaldo = c.prepareStatement(sqlSaldo);
            psSaldo.setInt(1, idAkun);
            ResultSet rsSaldo = psSaldo.executeQuery();

            if (rsSaldo.next()) {
                saldoAkun = rsSaldo.getDouble("saldo");
            }

            // Validasi saldo untuk pengeluaran
            if (jenis.equals("Pengeluaran") && nominal > saldoAkun) {
                JOptionPane.showMessageDialog(
                    this,
                    "Saldo tidak mencukupi!\nSaldo saat ini: " + saldoAkun,
                    "Transaksi Gagal",
                    JOptionPane.WARNING_MESSAGE
                );
                c.rollback();
                return;
            }

            // INSERT TRANSAKSI
            String sqlTransaksi = """
                INSERT INTO transaksi
                (id_akun, id_kategori, tanggal, jenis, jumlah)
                VALUES (?, ?, ?, ?, ?)
            """;

            PreparedStatement p1 = c.prepareStatement(sqlTransaksi);
            p1.setInt(1, idAkun);
            p1.setInt(2, idKategori);
            p1.setDate(3, new java.sql.Date(txtTanggal.getDate().getTime()));
            p1.setString(4, jenis);
            p1.setDouble(5, nominal);
            p1.executeUpdate();

            // UPDATE SALDO
//            String sqlSaldo;
            if (jenis.equals("Pemasukan")) {
                sqlSaldo = "UPDATE akun SET saldo = saldo + ? WHERE id_akun=?";
            } else {
                sqlSaldo = "UPDATE akun SET saldo = saldo - ? WHERE id_akun=?";
            }

            PreparedStatement p2 = c.prepareStatement(sqlSaldo);
            p2.setDouble(1, nominal);
            p2.setInt(2, idAkun);
            p2.executeUpdate();

            c.commit();

            JOptionPane.showMessageDialog(this, "Transaksi berhasil disimpan");
            dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }//GEN-LAST:event_btnProsesActionPerformed

    private void txtNominalKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNominalKeyTyped
        char c = evt.getKeyChar();

        if (!Character.isDigit(c) && c != '.' && c != KeyEvent.VK_BACK_SPACE) {
            evt.consume();
        }
    }//GEN-LAST:event_txtNominalKeyTyped

    private void txtNominalFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNominalFocusLost
        

    }//GEN-LAST:event_txtNominalFocusLost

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DialogTransaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DialogTransaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DialogTransaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DialogTransaksi.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                DialogTransaksi dialog = new DialogTransaksi(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnProses;
    private javax.swing.JComboBox<String> cmbAkun;
    private javax.swing.JComboBox<String> cmbJenisTransaksi;
    private javax.swing.JComboBox<String> cmbKategori;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtNominal;
    private com.toedter.calendar.JDateChooser txtTanggal;
    // End of variables declaration//GEN-END:variables
}
