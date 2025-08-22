package ui;

import db.Helper;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginUI extends JFrame {
    private JPanel container;
    private JPanel pnl_top;
    private JLabel lbl_title;
    private JPanel pnl_bottom;
    private JTextField fld_mail;
    private JButton btn_login;
    private JLabel lbl_mail;
    private JLabel lbl_password;
    private JPasswordField fld_password;

    public LoginUI() {
        this.add(container);
        this.setTitle("Türktrust Library");
        this.setSize(500,400);

        int x = (Toolkit.getDefaultToolkit().getScreenSize().width-this.getSize().width)/2;
        int y = (Toolkit.getDefaultToolkit().getScreenSize().height-this.getSize().height)/2;
        this.setLocation(x,y);

         this.setVisible(true);
        this.btn_login.addActionListener(new ActionListener() {
            @Override //içeride interface içerisindeki bir metodu yazmakla yükümlü olduğu için overide etti
            public void actionPerformed(ActionEvent e) {
                //System.out.println("butona tıklandı");

                //Helper.showMsg("done");
                dispose();
                DashboardUI  dashboardUI = new DashboardUI();


              /*
               JTextField[] checkList = {fld_password, fld_mail};

                if (!Helper.isEmailValid(fld_mail.getText())){
                    Helper.showMsg("geçerli bir email giriniz!");
                }

               if (Helper.isFieldListEmpty(checkList)) {

                   Helper.showMsg("fill");
                } else {
                   Helper.showMsg("done");
                }*/
            }
        });

    }

}
