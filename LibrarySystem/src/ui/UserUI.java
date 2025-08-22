package ui;
import controller.UserController;
import db.Helper;
import model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UserUI extends JFrame {

    public static Object add;
    public static Object addWindowListener;
    private JPanel container;
    private JLabel lbl_title;
    private JLabel lbl_name;
    private JTextField fld_user_name;
    private JLabel lbl_type;
    private JComboBox<User.TYPE> cmb_user_type;
    private JLabel lbl_user_phone;
    private JTextField fld_user_phone;
    private JLabel lbl_user_maill;
    private JTextField fld_user_mail;
    private JLabel lbl_user_address;
    private JTextArea tarea_user_address;
    private JButton btn_user_save;
    private User user;
    private UserController userController;

    public UserUI(User user) {
        this.user = user;
        this.userController = new UserController();

        this.add(container);
        this.setTitle("Kullanıcı Ekle/Düzenle");
        this.setSize(300, 500);

        int x = (Toolkit.getDefaultToolkit().getScreenSize().width - this.getSize().width) / 2;
        int y = (Toolkit.getDefaultToolkit().getScreenSize().height - this.getSize().height) / 2;
        this.setLocation(x, y);
        this.setVisible(true);

        this.cmb_user_type.setModel(new DefaultComboBoxModel<>(User.TYPE.values()));

        if (this.user.getId() == 0) {
            this.lbl_title.setText("Kullanıcı Ekle");
        }else {
            this.lbl_title.setText("Kullanıcı Düzenle");
            this.fld_user_name.setText(this.user.getName());
            this.fld_user_mail.setText(this.user.getMail());
            this.fld_user_phone.setText(this.user.getPhone());
            this.tarea_user_address.setText(this.user.getAddress());
            this.cmb_user_type.getModel().setSelectedItem(this.user.getType());
        }
        btn_user_save.addActionListener(e -> {
            JTextField[] checkList ={this.fld_user_name,this.fld_user_phone};
            if(Helper.isFieldListEmpty(checkList)){
                Helper.showMsg("fill");
            }else if (!Helper.isFieldEmpty(this.fld_user_mail) && !Helper.isEmailValid(this.fld_user_mail.getText())){
                Helper.showMsg("Lütfen geçerli bir e-posa giriniz ! ");
            }else {
                boolean result = false;
                this.user.setName(this.fld_user_name.getText());
                this.user.setPhone(this.fld_user_phone.getText());
                this.user.setMail(this.fld_user_mail.getText());
                this.user.setAddress(this.tarea_user_address.getText());
                this.user.setType((User.TYPE.valueOf(this.cmb_user_type.getSelectedItem().toString())));

                if(this.user.getId() == 0){
                    result = this.userController.save(this.user);
                }else {
                    result = this.userController.update(this.user);
                }
                if (result){
                    Helper.showMsg("done");
                    dispose();
                }else  {
                    Helper.showMsg("error");
                }
            }
        });
    }
}
