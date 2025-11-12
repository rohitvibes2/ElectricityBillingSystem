package electricity.billing.system;

import electricity.billing.system.pay_bill;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URI;

public class payment_bill extends JFrame implements ActionListener {
    JButton back;
    String meter;

    payment_bill(String meter){
        this.meter = meter;

        JButton openWeb = new JButton("Open PhonePe");
        openWeb.setBounds(100, 150, 150, 30);
        openWeb.addActionListener(e -> {
            try {
                Desktop.getDesktop().browse(new URI("https://www.phonepe.com"));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        back = new JButton("Back");
        back.setBounds(100, 200, 150, 30);
        back.addActionListener(this);

        setLayout(null);
        add(openWeb);
        add(back);

        setSize(400, 400);
        setLocation(400, 150);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new pay_bill(meter);
    }

    public static void main(String[] args) {
        new payment_bill("");
    }
}
