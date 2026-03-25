import java.io.*;
import java.net.*;
import javax.swing.text.*;
import java.awt.*;
import javax.swing.JFileChooser;

public class Client extends javax.swing.JFrame {

    Socket socket;
    DataInputStream dis;
    DataOutputStream dos;

    public Client() {
        initComponents();

        // UI đẹp
        btnSend.setBackground(new Color(0, 132, 255));
        btnSend.setForeground(Color.WHITE);
        txtPane.setBackground(Color.WHITE);
        getContentPane().setBackground(new Color(240, 242, 245));

        txtInput.addActionListener(e -> btnSendActionPerformed(null));

         // 🔥 KẾT NỐI SERVER
        try {
            socket = new Socket("localhost", 1234); // ✅ PHẢI CÓ TRƯỚC

            dis = new DataInputStream(socket.getInputStream()); // ✅
            dos = new DataOutputStream(socket.getOutputStream()); // ✅

            new Thread(() -> {
                try {
                    while (true) {
                        String type = dis.readUTF();

                        if (type.equals("FILE")) {
                            receiveFile();
                        } else {
                            String time = java.time.LocalTime.now().toString().substring(0,5);
                            appendMessage("[" + time + "] Server: " + type, false);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();

         } catch (Exception e) {
            e.printStackTrace();
        }
    }
        // ================= NHẬN FILE =================
    private void receiveFile() {
        try {
            String fileName = dis.readUTF();
            long size = dis.readLong();

            FileOutputStream fos = new FileOutputStream("client_" + fileName);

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

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        txtInput = new java.awt.TextField();
        btnSend = new java.awt.Button();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtPane = new javax.swing.JTextPane();
        btnFile = new java.awt.Button();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(153, 204, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Client");

        btnSend.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnSend.setLabel("Send");
        btnSend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSendActionPerformed(evt);
            }
        });

        jScrollPane3.setViewportView(txtPane);

        btnFile.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnFile.setLabel("Send File");
        btnFile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFileActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(txtInput, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSend, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 17, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(153, 153, 153))
            .addGroup(layout.createSequentialGroup()
                .addGap(148, 148, 148)
                .addComponent(btnFile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnSend, javax.swing.GroupLayout.DEFAULT_SIZE, 33, Short.MAX_VALUE)
                    .addComponent(txtInput, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnFile, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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

                txtInput.setText("");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnSendActionPerformed

    private void btnFileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFileActionPerformed
try {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {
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

                appendMessage("📎 Đã gửi file: " + file.getName(), true);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }    
    }//GEN-LAST:event_btnFileActionPerformed
        public static void main(String args[]) {
         java.awt.EventQueue.invokeLater(() -> new Client().setVisible(true));
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private java.awt.Button btnFile;
    private java.awt.Button btnSend;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTextArea jTextArea1;
    private java.awt.TextField txtInput;
    private javax.swing.JTextPane txtPane;
    // End of variables declaration//GEN-END:variables
}
