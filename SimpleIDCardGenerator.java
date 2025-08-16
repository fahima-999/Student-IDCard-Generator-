
package com.mycompany.mavenproject7;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class SimpleIDCardGenerator extends JFrame {

    JTextField nameField, idField, deptField, batchField, bloodField, mobileField;
    JComboBox<String> genderBox;
    JLabel photoLabel;
    String photoPath = "";

    public SimpleIDCardGenerator() {
        setTitle("ID Card Generator");
        setSize(450, 550);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        
        JLabel title = new JLabel("Metropolitan University", SwingConstants.CENTER);
        title.setFont(new Font(" Sens serif", Font.BOLD, 18));
        title.setBounds(50, 10, 350, 25);
        add(title);

        JLabel subTitle = new JLabel("Student ID Card", SwingConstants.CENTER);
        subTitle.setFont(new Font("Serif", Font.PLAIN, 16));
        subTitle.setBounds(50, 40, 350, 25);
        add(subTitle);

        
        nameField = addField("Name:", 80);
        idField = addField("ID No:", 110);
        deptField = addField("Department:", 140);
        batchField = addField("Batch:", 170);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 200, 100, 20);
        add(genderLabel);

        genderBox = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        genderBox.setBounds(150, 200, 140, 20);
        add(genderBox);

        bloodField = addField("Blood Group:", 230);
        mobileField = addField("Mobile No:", 260);

        
        photoLabel = new JLabel();
        photoLabel.setBounds(160, 300, 120, 120);
        photoLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        add(photoLabel);

        
        JButton uploadBtn = new JButton("Upload Photo");
        uploadBtn.setBounds(150, 430, 140, 25);
        uploadBtn.addActionListener(e -> choosePhoto());
        add(uploadBtn);

        JButton generateBtn = new JButton("Generate & Save ID");
        generateBtn.setBounds(150, 460, 140, 25);
        generateBtn.addActionListener(e -> generateID());
        add(generateBtn);

        setVisible(true);
    }

    
    private JTextField addField(String label, int y) {
        JLabel l = new JLabel(label);
        l.setBounds(50, y, 100, 20);
        add(l);

        JTextField tf = new JTextField();
        tf.setBounds(150, y, 140, 20);
        add(tf);

        return tf;
    }

    
    private void choosePhoto() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                File file = chooser.getSelectedFile();
                photoPath = file.getAbsolutePath();
                Image img = ImageIO.read(file).getScaledInstance(120, 120, Image.SCALE_SMOOTH);
                photoLabel.setIcon(new ImageIcon(img));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error loading photo!");
            }
        }
    }

    
    private void generateID() {
        int w = 450, h = 200;
        BufferedImage img = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();

        
        
        
        g.setColor(new Color(220, 235, 250));
        g.fillRect(0, 0, w, h);
        g.setColor(Color.BLACK);
        g.setStroke(new BasicStroke(3));
        g.drawRect(0, 0, w - 1, h - 1);

        
        g.setFont(new Font("Serif", Font.BOLD, 18));
        g.setColor(new Color(0, 70, 140));
        g.drawString("Metropolitan University", 20, 30);

        g.setFont(new Font("Serif", Font.PLAIN, 14));
        g.drawString("Student ID Card", 20, 50);

        
        if (!photoPath.isEmpty()) {
            try {
                Image p = ImageIO.read(new File(photoPath)).getScaledInstance(100, 100, Image.SCALE_SMOOTH);
                g.drawImage(p, w - 120, 40, null);
            } catch (Exception ignored) {}
        }

        
        g.setFont(new Font("Arial", Font.PLAIN, 12));
        g.setColor(Color.BLACK);
        int y = 70;
        g.drawString("Name: " + nameField.getText(), 20, y);
        g.drawString("ID No: " + idField.getText(), 20, y + 20);
        g.drawString("Dept: " + deptField.getText(), 20, y + 40);
        g.drawString("Batch: " + batchField.getText(), 20, y + 60);
        g.drawString("Gender: " + genderBox.getSelectedItem(), 20, y + 80);
        g.drawString("Blood: " + bloodField.getText(), 20, y + 100);
        g.drawString("Mobile: " + mobileField.getText(), 20, y + 120);

        g.dispose();

        
        JFrame prev = new JFrame("Generated ID Card");
        prev.add(new JLabel(new ImageIcon(img)));
        prev.pack();
        prev.setVisible(true);

       
        try {
            String file = "Student_ID_" + idField.getText() + ".png";
            ImageIO.write(img, "png", new File(file));
            JOptionPane.showMessageDialog(this, "ID Card saved as " + file);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving ID Card!");
        }
    }

   
} 


       

