
package game;
import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
public class ColorMemoryGame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ColorMemoryGame.class.getName());
    ArrayList<Integer> sequence = new ArrayList<>();
    Random rand = new Random();
    boolean inputEnabled = false;
    int playerIndex = 0;
    int round = 0;
    JButton[] buttons;
    public ColorMemoryGame() {
       initComponents();
        buttons = new JButton[]{btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8};
        lblStatus.setText("Nhấn Start để bắt đầu");
        //mau cho dep
        this.jtieude.setBackground(Color.lightGray);
        this.jchinh.setBackground(Color.DARK_GRAY);
        this.jbatdau.setBackground(Color.PINK);
        this.Jbxh.setBackground(Color.DARK_GRAY);
        this.jtext_bxh.setBackground(Color.GRAY);
        
        
    }
    
    private void nextRound() {
        // khi hàm nextRound được gọi  round sẽ đc ++ lên 
    round++;
    
    //hiển thị thông báo 
    lblStatus.setText("Round : " + round );
    
    //không cho người chơi nhập
    inputEnabled = false;
    
    //cài lại chuỗi cho người chơi 
    playerIndex = 0;
    
    //thêm 1 nút vào mỗi vòng chơi
    sequence.add(rand.nextInt(buttons.length));
    //button.length tổng các số nút
    //rand.nextInt(button.length) tạo ngẫu nhiên 0 -> tổng nút -1
    
    //sao khi chạy hàm xong ->chạy trong {} 
    showSequence(() -> {
        //hiển thị thông báo
        lblStatus.setText("Round : " + round + "  - Đến lượt của bạn - ");
        //cho phép người chơi nhập
        inputEnabled = true;
     });
    }

    private void showSequence(Runnable onComplete) {
        //tạo thời gian sáng đèn
        Timer timer = new Timer(500, null);
        //tạo biến đếm i
        final int[] i = {0};
        //khi time chạy ,chạy phần {}
        timer.addActionListener(e -> {
            //nếu biến đếm i lớn hơn hoặc = số lượng chuỗi sẽ đọc bên trong
        if (i[0] >= sequence.size()) {
            //dừng việc chiếu nút
            timer.stop();
            onComplete.run();
            return;
        }
        //lấy nút cần chiếu
        int idx = sequence.get(i[0]);
        //gọi hàm chớp sáng
        highlight(buttons[idx]);
        //tăng lên để round sau chiếu nút tiếp theo
        i[0]++;
        });
        //bắt đầu cho chuỗi sáng từng nút
        timer.start();
    }   
    //chớp sáng
    private void highlight(JButton btn) {
        Color old = btn.getBackground();
        btn.setBackground(Color.WHITE);
        new javax.swing.Timer(300, e -> {
        btn.setBackground(old);
        ((javax.swing.Timer)e.getSource()).stop();
        }).start();
    }

    private void checkInput(int idx) {
        if (!inputEnabled) return;
        if (idx == sequence.get(playerIndex)) {
        playerIndex++;
        if (playerIndex == sequence.size()) {
            inputEnabled = false;
            new javax.swing.Timer(800, e -> {
                ((javax.swing.Timer)e.getSource()).stop();
                nextRound();
            }).start();
        }
        } else {
        inputEnabled = false;
        JOptionPane.showMessageDialog(this, "Sai rồi! Bạn đạt round " + round);
        String playerName = JOptionPane.showInputDialog(this, "Tên của cao thủ là gì : ");
            if (playerName != null && !playerName.trim().isEmpty()) {
                saveScore(playerName, round);
            }
        lblStatus.setText("Nhấn Start để chơi lại");
            
        }
    }
    //luu
      private void saveScore(String playerName, int score) {
        try (FileWriter fw = new FileWriter("bangdiem.txt", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(playerName + "," + score);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
      
       private void loadScoreToTable() {
        DefaultTableModel model = (DefaultTableModel) jbangxh.getModel();
        model.setRowCount(0);

        try (BufferedReader br = new BufferedReader(new FileReader("bangdiem.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    model.addRow(new Object[]{parts[0], parts[1]});
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Không đọc được file điểm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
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

        jLabel1 = new javax.swing.JLabel();
        jchinh = new javax.swing.JPanel();
        btn0 = new javax.swing.JButton();
        btn1 = new javax.swing.JButton();
        btn2 = new javax.swing.JButton();
        btn3 = new javax.swing.JButton();
        btn4 = new javax.swing.JButton();
        btn5 = new javax.swing.JButton();
        btn6 = new javax.swing.JButton();
        btn7 = new javax.swing.JButton();
        btn8 = new javax.swing.JButton();
        jbatdau = new javax.swing.JPanel();
        btnStar = new javax.swing.JButton();
        lblStatus = new javax.swing.JLabel();
        btnShowScore = new javax.swing.JToggleButton();
        Jbxh = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jbangxh = new javax.swing.JTable();
        jtext_bxh = new javax.swing.JPanel();
        Ltieude2 = new java.awt.Label();
        jtieude = new javax.swing.JPanel();
        Ltieude1 = new java.awt.Label();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Color Memory Game");
        setResizable(false);

        jchinh.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jchinh.setFocusable(false);

        btn0.setBackground(new java.awt.Color(255, 51, 51));
        btn0.setForeground(new java.awt.Color(51, 51, 0));
        btn0.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn0ActionPerformed(evt);
            }
        });

        btn1.setBackground(new java.awt.Color(255, 255, 0));
        btn1.setForeground(new java.awt.Color(51, 51, 0));
        btn1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn1ActionPerformed(evt);
            }
        });

        btn2.setBackground(new java.awt.Color(0, 255, 0));
        btn2.setForeground(new java.awt.Color(51, 51, 0));
        btn2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn2ActionPerformed(evt);
            }
        });

        btn3.setBackground(new java.awt.Color(51, 51, 255));
        btn3.setForeground(new java.awt.Color(51, 51, 0));
        btn3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn3ActionPerformed(evt);
            }
        });

        btn4.setBackground(new java.awt.Color(102, 102, 102));
        btn4.setForeground(new java.awt.Color(51, 51, 0));
        btn4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn4ActionPerformed(evt);
            }
        });

        btn5.setBackground(new java.awt.Color(255, 0, 255));
        btn5.setForeground(new java.awt.Color(51, 51, 0));
        btn5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn5ActionPerformed(evt);
            }
        });

        btn6.setBackground(new java.awt.Color(0, 255, 255));
        btn6.setForeground(new java.awt.Color(51, 51, 0));
        btn6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn6ActionPerformed(evt);
            }
        });

        btn7.setBackground(new java.awt.Color(153, 0, 153));
        btn7.setForeground(new java.awt.Color(51, 51, 0));
        btn7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn7ActionPerformed(evt);
            }
        });

        btn8.setBackground(new java.awt.Color(255, 153, 51));
        btn8.setForeground(new java.awt.Color(51, 51, 0));
        btn8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn8ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jchinhLayout = new javax.swing.GroupLayout(jchinh);
        jchinh.setLayout(jchinhLayout);
        jchinhLayout.setHorizontalGroup(
            jchinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jchinhLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jchinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jchinhLayout.createSequentialGroup()
                        .addComponent(btn8, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn7, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jchinhLayout.createSequentialGroup()
                        .addComponent(btn6, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn5, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jchinhLayout.createSequentialGroup()
                        .addComponent(btn2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn0, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btn1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jchinhLayout.setVerticalGroup(
            jchinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jchinhLayout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addGroup(jchinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btn2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                    .addComponent(btn1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn0, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jchinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btn5, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn6, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jchinhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btn7, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn8, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        jbatdau.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        btnStar.setBackground(new java.awt.Color(204, 204, 204));
        btnStar.setText("Bắt Đầu ");
        btnStar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStarActionPerformed(evt);
            }
        });

        lblStatus.setText("LThongBao");
        lblStatus.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
                lblStatusAncestorMoved(evt);
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });

        btnShowScore.setBackground(new java.awt.Color(204, 204, 204));
        btnShowScore.setText("Xem Bảng Xếp Hạng");
        btnShowScore.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowScoreActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jbatdauLayout = new javax.swing.GroupLayout(jbatdau);
        jbatdau.setLayout(jbatdauLayout);
        jbatdauLayout.setHorizontalGroup(
            jbatdauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jbatdauLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jbatdauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jbatdauLayout.createSequentialGroup()
                        .addComponent(btnStar, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnShowScore, javax.swing.GroupLayout.PREFERRED_SIZE, 316, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(47, Short.MAX_VALUE))
        );
        jbatdauLayout.setVerticalGroup(
            jbatdauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jbatdauLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jbatdauLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnStar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnShowScore)
                .addContainerGap())
        );

        Jbxh.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jbangxh.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jbangxh.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Tên", "Round"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jbangxh);
        if (jbangxh.getColumnModel().getColumnCount() > 0) {
            jbangxh.getColumnModel().getColumn(0).setResizable(false);
            jbangxh.getColumnModel().getColumn(1).setResizable(false);
        }

        jtext_bxh.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        Ltieude2.setAlignment(java.awt.Label.CENTER);
        Ltieude2.setBackground(new java.awt.Color(255, 204, 255));
        Ltieude2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        Ltieude2.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        Ltieude2.setForeground(new java.awt.Color(255, 0, 0));
        Ltieude2.setText("Bảng xếp hạng");

        javax.swing.GroupLayout jtext_bxhLayout = new javax.swing.GroupLayout(jtext_bxh);
        jtext_bxh.setLayout(jtext_bxhLayout);
        jtext_bxhLayout.setHorizontalGroup(
            jtext_bxhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jtext_bxhLayout.createSequentialGroup()
                .addContainerGap(35, Short.MAX_VALUE)
                .addComponent(Ltieude2, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
        );
        jtext_bxhLayout.setVerticalGroup(
            jtext_bxhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jtext_bxhLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(Ltieude2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout JbxhLayout = new javax.swing.GroupLayout(Jbxh);
        Jbxh.setLayout(JbxhLayout);
        JbxhLayout.setHorizontalGroup(
            JbxhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JbxhLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(JbxhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jtext_bxh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        JbxhLayout.setVerticalGroup(
            JbxhLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, JbxhLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jtext_bxh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 415, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        jtieude.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        Ltieude1.setAlignment(java.awt.Label.CENTER);
        Ltieude1.setFont(new java.awt.Font("Times New Roman", 1, 36)); // NOI18N
        Ltieude1.setText("Color Memory Game");

        javax.swing.GroupLayout jtieudeLayout = new javax.swing.GroupLayout(jtieude);
        jtieude.setLayout(jtieudeLayout);
        jtieudeLayout.setHorizontalGroup(
            jtieudeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jtieudeLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Ltieude1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jtieudeLayout.setVerticalGroup(
            jtieudeLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jtieudeLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(Ltieude1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jchinh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jbatdau, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jtieude, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(54, 54, 54)
                .addComponent(Jbxh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(54, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(jtieude, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jchinh, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jbatdau, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(6, 6, 6))
                    .addComponent(Jbxh, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(12, 12, 12)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnStarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStarActionPerformed
        sequence.clear();
        round = 0;
        nextRound();
        // TODO add your handling code here:
    }//GEN-LAST:event_btnStarActionPerformed

    private void btn0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn0ActionPerformed
                checkInput(0);
        // TODO add your handling code here:
    }//GEN-LAST:event_btn0ActionPerformed

    private void btn1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn1ActionPerformed
            checkInput(1);
            // TODO add your handling code here:
    }//GEN-LAST:event_btn1ActionPerformed

    private void btn2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn2ActionPerformed
                checkInput(2);
        // TODO add your handling code here:
    }//GEN-LAST:event_btn2ActionPerformed

    private void btn3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn3ActionPerformed
                checkInput(3);
        // TODO add your handling code here:
    }//GEN-LAST:event_btn3ActionPerformed

    private void btn4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn4ActionPerformed
                checkInput(4);
        // TODO add your handling code here:
    }//GEN-LAST:event_btn4ActionPerformed

    private void btn5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn5ActionPerformed
                checkInput(5);
        // TODO add your handling code here:
    }//GEN-LAST:event_btn5ActionPerformed

    private void btn6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn6ActionPerformed
                 checkInput(6);
        // TODO add your handling code here:
    }//GEN-LAST:event_btn6ActionPerformed

    private void btn7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn7ActionPerformed
                  checkInput(7);
        // TODO add your handling code here:
    }//GEN-LAST:event_btn7ActionPerformed

    private void btn8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn8ActionPerformed
                   checkInput(8);
        // TODO add your handling code here:
    }//GEN-LAST:event_btn8ActionPerformed

    private void lblStatusAncestorMoved(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_lblStatusAncestorMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_lblStatusAncestorMoved

    private void btnShowScoreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowScoreActionPerformed
                btnShowScore.addActionListener(this::btnShowScoreActionPerformed);
                 loadScoreToTable();
    // TODO add your handling code here:
    }//GEN-LAST:event_btnShowScoreActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]){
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
        java.awt.EventQueue.invokeLater(() -> new ColorMemoryGame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Jbxh;
    private java.awt.Label Ltieude1;
    private java.awt.Label Ltieude2;
    private javax.swing.JButton btn0;
    private javax.swing.JButton btn1;
    private javax.swing.JButton btn2;
    private javax.swing.JButton btn3;
    private javax.swing.JButton btn4;
    private javax.swing.JButton btn5;
    private javax.swing.JButton btn6;
    private javax.swing.JButton btn7;
    private javax.swing.JButton btn8;
    private javax.swing.JToggleButton btnShowScore;
    private javax.swing.JButton btnStar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jbangxh;
    private javax.swing.JPanel jbatdau;
    private javax.swing.JPanel jchinh;
    private javax.swing.JPanel jtext_bxh;
    private javax.swing.JPanel jtieude;
    private javax.swing.JLabel lblStatus;
    // End of variables declaration//GEN-END:variables
}
