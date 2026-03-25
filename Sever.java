import java.sql.*;
import java.net.*;
import java.io.*;
import javax.swing.text.*;
import java.awt.*;

public class Sever extends javax.swing.JFrame {

    ServerSocket serverSocket;
    Socket socket;

    DataInputStream dis;
    DataOutputStream dos;

     public Sever() {
        initComponents();

        // UI đẹp hơn
        btnSend.setBackground(new Color(0, 132, 255));
        btnSend.setForeground(Color.WHITE);
        txtPane.setBackground(Color.WHITE);
        getContentPane().setBackground(new Color(240, 242, 245));

        txtInput.addActionListener(e -> btnSendActionPerformed(null));

    // 🔥 CHẠY SERVER TRONG THREAD
        new Thread(() -> {
            try {
                serverSocket = new ServerSocket(1234);
                appendMessage("Server đang chờ kết nối...", false);

                socket = serverSocket.accept(); // ✅ QUAN TRỌNG
                appendMessage("Client đã kết nối!", false);

                // ✅ KHỞI TẠO ĐÚNG CHỖ
                dis = new DataInputStream(socket.getInputStream());
                dos = new DataOutputStream(socket.getOutputStream());

                while (true) {
                    String type = dis.readUTF();

                    if (type.equals("FILE")) {
                        receiveFile();
                    } else {
                        String time = java.time.LocalTime.now().toString().substring(0,5);
                        appendMessage("[" + time + "] Client: " + type, false);
                        saveMessage("Client", type, time);
                    }
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    // ================= FILE =================
    private void receiveFile() {
        try {
            String fileName = dis.readUTF();
            long size = dis.readLong();

            FileOutputStream fos = new FileOutputStream("received_" + fileName);

            byte[] buffer = new byte[4096];
            int read;
            long remaining = size;

            while ((read = dis.read(buffer, 0, (int)Math.min(buffer.length, remaining))) > 0) {
                fos.write(buffer, 0, read);
                remaining -= read;
            }

            fos.close();

            appendMessage("📥 Nhận file: " + fileName, false);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= LƯU DB =================
    private void saveMessage(String sender, String msg, String time) {
        try {
            Connection conn = DBConnection.getConnection();

            if (conn == null) {
                System.out.println("Không kết nối được DB");
                return;
            }

            String sql = "INSERT INTO messages(sender, message, time) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, sender);
            ps.setString(2, msg);
            ps.setString(3, time);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ================= HIỂN THỊ =================
    private void appendMessage(String msg, boolean isMe) {
        StyledDocument doc = txtPane.getStyledDocument();
        SimpleAttributeSet style = new SimpleAttributeSet();

        if (isMe) {
            StyleConstants.setAlignment(style, StyleConstants.ALIGN_RIGHT);
            StyleConstants.setBackground(style, new Color(0, 132, 255));
            StyleConstants.setForeground(style, Color.WHITE);
        } else {
            StyleConstants.setAlignment(style, StyleConstants.ALIGN_LEFT);
            StyleConstants.setBackground(style, new Color(230, 230, 230));
            StyleConstants.setForeground(style, Color.BLACK);
        }

        StyleConstants.setFontSize(style, 14);

        try {
            doc.setParagraphAttributes(doc.getLength(), 1, style, false);
            doc.insertString(doc.getLength(), "  " + msg + "\n", style);
            txtPane.setCaretPosition(doc.getLength());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }            
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txtInput = new java.awt.TextField();
        btnSend = new java.awt.Button();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtPane = new javax.swing.JTextPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Sever");

        btnSend.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnSend.setLabel("Send");
        btnSend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSendActionPerformed(evt);
            }
        });

        jScrollPane2.setViewportView(txtPane);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 354, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtInput, javax.swing.GroupLayout.PREFERRED_SIZE, 301, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSend, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(139, 139, 139)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnSend, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE)
                    .addComponent(txtInput, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSendActionPerformed
      try {
            String msg = txtInput.getText();

            if (dos != null && !msg.isEmpty()) {
                String time = java.time.LocalTime.now().toString().substring(0,5);

                appendMessage("[" + time + "] Me: " + msg, true);
                dos.writeUTF(msg);

                saveMessage("Server", msg, time);

                txtInput.setText("");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
      
    }//GEN-LAST:event_btnSendActionPerformed
    // ================= GỬI FILE =================
    private void sendFile() {
        try {
            javax.swing.JFileChooser chooser = new javax.swing.JFileChooser();
            int result = chooser.showOpenDialog(this);

            if (result == javax.swing.JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();

                dos.writeUTF("FILE");
                dos.writeUTF(file.getName());
                dos.writeLong(file.length());

                FileInputStream fis = new FileInputStream(file);
                byte[] buffer = new byte[4096];
                int read;

                while ((read = fis.read(buffer)) > 0) {
                    dos.write(buffer, 0, read);
                }

                fis.close();

                appendMessage("📤 Đã gửi file: " + file.getName(), true);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void main(String args[]) {
              java.awt.EventQueue.invokeLater(() -> new Sever().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private java.awt.Button btnSend;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane2;
    private java.awt.TextField txtInput;
    private javax.swing.JTextPane txtPane;
    // End of variables declaration//GEN-END:variables
}
