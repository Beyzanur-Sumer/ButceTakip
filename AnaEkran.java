import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Ana pencere ve arayüz sınıfı
public class AnaEkran extends JFrame {
    private ButceYonetici yonetici;
    private JTextField txtBaslik, txtTutar;
    private JComboBox<String> cmbKategori;
    private DefaultTableModel tabloModeli;
    private JTable tablo;
    private JLabel lblToplam;

    public AnaEkran() {
        yonetici = new ButceYonetici();

        // Pencere ayarları
        setTitle("Kişisel Bütçe ve Harcama Takip");
        setSize(550, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Üst panel
        JPanel ustPanel = new JPanel(new GridLayout(2, 4, 5, 5));
        ustPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        txtBaslik = new JTextField();
        txtTutar = new JTextField();
        String[] kategoriler = {"Market", "Fatura", "Ulaşım", "Eğlence", "Diğer"};
        cmbKategori = new JComboBox<>(kategoriler);
        JButton btnEkle = new JButton("Harcama Ekle");

        ustPanel.add(new JLabel("Harcama Adı:"));
        ustPanel.add(new JLabel("Tutar (TL):"));
        ustPanel.add(new JLabel("Kategori:"));
        ustPanel.add(new JLabel(""));

        ustPanel.add(txtBaslik);
        ustPanel.add(txtTutar);
        ustPanel.add(cmbKategori);
        ustPanel.add(btnEkle);

        add(ustPanel, BorderLayout.NORTH);

        // Harcama tablosu
        String[] kolonlar = {"Harcama Adı", "Kategori", "Tutar (TL)"};
        tabloModeli = new DefaultTableModel(kolonlar, 0);
        tablo = new JTable(tabloModeli);
        add(new JScrollPane(tablo), BorderLayout.CENTER);

        // Alt panel
        JPanel altPanel = new JPanel(new BorderLayout());
        altPanel.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        JButton btnSil = new JButton("Seçili Harcamayı Sil");
        lblToplam = new JLabel("Toplam Harcama: 0.0 TL");
        lblToplam.setFont(new Font("Arial", Font.BOLD, 14));

        altPanel.add(btnSil, BorderLayout.WEST);
        altPanel.add(lblToplam, BorderLayout.EAST);
        add(altPanel, BorderLayout.SOUTH);

        // Ekleme butonu
        btnEkle.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String baslik = txtBaslik.getText().trim();
                String tutarStr = txtTutar.getText().trim();
                String kategori = (String) cmbKategori.getSelectedItem();

                if (baslik.isEmpty() || tutarStr.isEmpty()) {
                    JOptionPane.showMessageDialog(AnaEkran.this, "Lütfen tüm alanları doldurun!");
                    return;
                }

                try {
                    double tutar = Double.parseDouble(tutarStr.replace(",", "."));
                    if (tutar <= 0) {
                        JOptionPane.showMessageDialog(AnaEkran.this, "Tutar 0'dan büyük olmalıdır!");
                        return;
                    }

                    Harcama yeniHarcama = new Harcama(baslik, tutar, kategori);
                    yonetici.harcamaEkle(yeniHarcama);

                    tabloModeli.addRow(new Object[]{baslik, kategori, tutar});
                    guncelleToplam();

                    // Kutuları temizle
                    txtBaslik.setText("");
                    txtTutar.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(AnaEkran.this, "Tutar kısmına geçerli bir sayı girin!");
                }
            }
        });

        // Silme butonu
        btnSil.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int seciliSatir = tablo.getSelectedRow();
                if (seciliSatir != -1) {
                    yonetici.harcamaSil(seciliSatir);
                    tabloModeli.removeRow(seciliSatir);
                    guncelleToplam();
                } else {
                    JOptionPane.showMessageDialog(AnaEkran.this, "Lütfen tablodan silinecek bir satır seçin!");
                }
            }
        });
    }

    private void guncelleToplam() {
        lblToplam.setText("Toplam Harcama: " + yonetici.toplamHarcamaHesapla() + " TL");
    }

    public static void main(String[] args) {
        new AnaEkran().setVisible(true);
    }
}
