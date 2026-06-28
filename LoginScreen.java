import javax.swing.*;
import java.awt.*;

public class LoginScreen {
    public static void main(String[] args) {
        // Frame utama
        JFrame frame = new JFrame("Sistem Login Rahasia");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel dengan GridLayout (3 baris, 2 kolom)
        JPanel panel = new JPanel(new GridLayout(3, 2));

        // Komponen UI
        JLabel lblUser = new JLabel("Username:");
        JTextField txtUser = new JTextField();

        JLabel lblPass = new JLabel("Password:");
        JTextField txtPass = new JTextField();

        JLabel lblKosong = new JLabel(""); // Kosong untuk posisi grid
        JButton btnLogin = new JButton("Login");

        // Tambahkan ke panel
        panel.add(lblUser);
        panel.add(txtUser);
        panel.add(lblPass);
        panel.add(txtPass);
        panel.add(lblKosong);
        panel.add(btnLogin);

        // Tambahkan panel ke frame
        frame.add(panel);
        frame.setVisible(true);

        // Controller: Event Listener Lambda
        btnLogin.addActionListener(e -> {
            String username = txtUser.getText();
            String password = txtPass.getText();

            // 🔑 Logika IF-ELSE (Validasi Keamanan)
            // Jika username = admin DAN password = 12345 → Login Berhasil
            if(username.equals("admin") && password.equals("12345")) {
                JOptionPane.showMessageDialog(frame,
                    "Login Berhasil! Selamat Datang!");
            } else {
                // Jika salah → Login Gagal
                JOptionPane.showMessageDialog(frame,
                    "Login Gagal! Periksa kembali data Anda!");
            }
        });
    }
}
