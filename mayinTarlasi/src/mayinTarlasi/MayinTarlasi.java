package mayinTarlasi;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MayinTarlasi implements MouseListener {
    JFrame frame;
    JLabel infoLabel;
    Btn[][] board = new Btn[10][10];

    int totalMines = 10;
    int openedCells = 0;
    int totalFlags = 0;
    int correctFlags = 0;
    int flagRights = 15;         // Kullanıcının toplam bayrak hakkı
    int wrongFlags = 0;          // Yanlış bayrak sayısı

    public MayinTarlasi() {
        frame = new JFrame("Mayın Tarlası");
        frame.setSize(800, 850);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        infoLabel = new JLabel("Bayraklar: 0 | Doğru bayraklar: 0 | Kalan hak: 15", SwingConstants.CENTER);
        infoLabel.setFont(new Font("Arial", Font.BOLD, 18));
        frame.add(infoLabel, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(10, 10));
        frame.add(panel, BorderLayout.CENTER);

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                Btn b = new Btn(row, col);
                b.setFont(new Font("Arial", Font.BOLD, 20));
                b.addMouseListener(this);
                board[row][col] = b;
                panel.add(b);
            }
        }

        generateMine();
        calculateNumbers();
        updateInfo();
        frame.setVisible(true);
    }

    // Rasgele 10 mayın yerleştir
    public void generateMine() {
        int i = 0;
        while (i < totalMines) {
            int randRow = (int) (Math.random() * board.length);
            int randCol = (int) (Math.random() * board[0].length);

            if (!board[randRow][randCol].isMine()) {
                board[randRow][randCol].setMine(true);
                i++;
            }
        }
    }

    // Her hücrenin çevresindeki mayın sayısını hesapla
    public void calculateNumbers() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (!board[row][col].isMine()) {
                    int count = 0;
                    for (int i = -1; i <= 1; i++) {
                        for (int j = -1; j <= 1; j++) {
                            int r = row + i;
                            int c = col + j;
                            if (r >= 0 && r < board.length && c >= 0 && c < board[0].length) {
                                if (board[r][c].isMine())
                                    count++;
                            }
                        }
                    }
                    board[row][col].setCount(count);
                }
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Btn b = (Btn) e.getComponent();

        // Sol tık → hücre aç
        if (e.getButton() == MouseEvent.BUTTON1) {
            if (b.isFlag()) return;

            if (b.isMine()) {
                showMines();
                JOptionPane.showMessageDialog(frame, "💥 Patladın! Oyunu kaybettin.\nDoğru bayrak sayısı: " + correctFlags);
                resetGame();
            } else {
                openCell(b.getRow(), b.getCol());
                checkWin();
            }

        // Sağ tık → bayrak koy / kaldır
        } else if (e.getButton() == MouseEvent.BUTTON3) {
            // Eğer bayrak hakkı bitmişse
            if (!b.isFlag() && flagRights <= 0) {
                JOptionPane.showMessageDialog(frame, "❌ Bayrak hakkın kalmadı!");
                return;
            }

            if (!b.isFlag()) {
                // Bayrak koy
                b.setIcon(new ImageIcon(getClass().getResource("/mayinTarlasi/bayrak.png")));
                b.setFlag(true);
                totalFlags++;
                flagRights--; // bir hak kullanıldı

                // Doğru mu yanlış mı kontrol et
                if (b.isMine()) {
                    correctFlags++;
                } else {
                    wrongFlags++;
                    // 3 yanlış bayrakta 2 hak cezası
                    if (wrongFlags % 3 == 0) {
                        flagRights -= 2;
                        if (flagRights < 0) flagRights = 0;
                        JOptionPane.showMessageDialog(frame, "⚠️ 3 yanlış bayrak koydun! 2 bayrak hakkın gitti.");
                    }
                }

            } else {
                // Bayrak kaldır
                b.setIcon(null);
                b.setFlag(false);
                totalFlags--;

                // Doğru yerden kaldırıldıysa azalt
                if (b.isMine()) {
                    correctFlags--;
                } else {
                    wrongFlags--; // yanlış bayrak kaldırıldıysa azalt
                }
                flagRights++; // kaldırınca hak geri gelsin
            }
            updateInfo();
        }
    }

    // Hücreyi açma işlemi
    public void openCell(int row, int col) {
        Btn b = board[row][col];
        if (!b.isEnabled()) return;

        b.setEnabled(false);
        openedCells++;

        if (b.getCount() > 0) {
            b.setText(Integer.toString(b.getCount()));
        } else {
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < board.length && c >= 0 && c < board[0].length) {
                        if (!board[r][c].isMine())
                            openCell(r, c);
                    }
                }
            }
        }
    }

    // Bilgi etiketini güncelle
    public void updateInfo() {
        infoLabel.setText("Bayraklar: " + totalFlags +
                          " | Doğru bayraklar: " + correctFlags +
                          " | Kalan hak: " + flagRights);
    }

    // Mayınları göster
    public void showMines() {
        java.net.URL mineURL = getClass().getResource("/mayinTarlasi/mine.png");
        ImageIcon mineIcon = new ImageIcon(mineURL);
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col].isMine()) {
                    board[row][col].setIcon(mineIcon);
                }
            }
        }
    }

    // Kazanma kontrolü
    public void checkWin() {
        int totalSafe = (board.length * board[0].length) - totalMines;
        if (openedCells == totalSafe) {
            showMines();
            JOptionPane.showMessageDialog(frame, "🎉 Tebrikler! Tüm mayınları buldun!\nDoğru bayrak sayısı: " + correctFlags);
            resetGame();
        }
    }

    // Oyunu sıfırla
    public void resetGame() {
        frame.dispose();
        new MayinTarlasi();
    }

    // Gereksiz listener metodları
    @Override public void mousePressed(MouseEvent e) {}
    @Override public void mouseReleased(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        new MayinTarlasi();
    }
}
