
package ui;
import controller.BookController;
import controller.UserController;
import db.Helper;
import model.Book;
import model.User;

import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DashboardUI extends JFrame {
    private JPanel container;
    private JLabel lbl_welcome;
    private JButton btn_logout;
    private JTabbedPane tab_menu;
    private JPanel pnl_user;
    private JScrollPane scrl_user;
    private JTable tbl_user;
    private JPanel pnl_user_filter;
    private JTextField fld_f_user_name;
    private JComboBox<User.TYPE> cmb_f_user_type;
    private JButton btn_user_filter;
    private JButton btn_user_new;
    private JLabel lbl_f_user_name;
    private JLabel lbl_f_user_type;
    private JButton btn_user_filter_reset;
    private JPanel pnl_book;
    private JScrollPane scrl_book;
    private JTable tbl_book;
    private JPanel pnl_book_filter;
    private JTextField fld_f_book_isbn;
    private JComboBox cmb_book_stok;
    private JButton btn_book_filter;
    private JButton btn_book_filter_reset;
    private JButton btn_book_new;
    private JLabel lbl_f_book_name;
    private JTextField fld_f_book_name;
    private JTextField fld_f_book_auther;
    private JLabel lbl_f_book_author;
    private JLabel lbl_f_book_isbn;
    private JLabel lbl_f_book_stok;
    private User user;
    private  UserController userController ;
    private BookController bookController ;
    private  DefaultTableModel tmdl_user = new DefaultTableModel();
    private  DefaultTableModel tmdl_book = new DefaultTableModel();
    private  JPopupMenu popup_user =  new JPopupMenu();
    private  JPopupMenu popup_book =  new JPopupMenu();

    public DashboardUI() {
        this.user = new User();
        this.userController = new  UserController();
        this.bookController = new  BookController();

        this.add(container);
        this.setTitle("TürkTrust Kütüphanesi");
        this.setSize(1000, 500);

        int x = (Toolkit.getDefaultToolkit().getScreenSize().width - this.getSize().width) / 2;
        int y = (Toolkit.getDefaultToolkit().getScreenSize().height - this.getSize().height) / 2;
        this.setLocation(x, y);
        this.setVisible(true);

        System.out.println("Dashboard UI Created");

        this.btn_logout.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                LoginUI login = new LoginUI();
            }
        });
        //USER TAB
        loadUserPopupMenu();
        loadUserTable(null);
        loadUserButtonEvent();
        this.cmb_f_user_type.setModel(new DefaultComboBoxModel<>(User.TYPE.values()));
        this.cmb_f_user_type.setSelectedItem(null);
        btn_user_filter.addActionListener(e -> loadUserTable(null));

        //BOOK TAB
        loadBookTable(null);
        loadBookPopupMenu();
    }

    private void loadBookPopupMenu() {
        this.tbl_book.addMouseListener(new  MouseAdapter() { //sağa tıklanıldığında seçilme işlemi yapar
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = tbl_book.rowAtPoint(e.getPoint());
                if (selectedRow != -1) {
                    tbl_book.setRowSelectionInterval(selectedRow, selectedRow);
                }
            }
        });
        this.popup_book.add("Güncelle");
        this.popup_book.add("Sil");

        this.tbl_book.setComponentPopupMenu(this.popup_book); //oluşturulan popupları tabloya eşitlememiz gerekiyor



    }

    private void loadBookTable(ArrayList<Book> books) {
        Object[] columnBook = {"ID", "Kitap Adı ", "Yazar Adı","Kitap Numarası", "Kitap Numarası", "Stok",};

        if(books==null) {
            books = this.bookController.findAll();
        }
        //tablo sıfırlama
        DefaultTableModel clearModel = (DefaultTableModel)this.tbl_book.getModel();
        clearModel.setRowCount(0);

        this.tmdl_book.setColumnIdentifiers(columnBook);
        for (Book book : books) {
            Object[] rowObject ={
                    book.getId(),
                    book.getName(),
                    book.getAuthor(),
                    book.getIsbn(),
                    book.getStock(),
            };
            this.tmdl_book.addRow(rowObject);
        }
        this.tbl_book.setModel(this.tmdl_book);
        this.tbl_book.getTableHeader().setReorderingAllowed(false);
        this.tbl_book.getColumnModel().getColumn(0).setPreferredWidth(50);
        //this.tbl_book.setEnabled(false);
    }

    private void loadUserButtonEvent() {
        this.btn_user_new.addActionListener(e -> {//eklemek için tıklama fonksiyonu az yer kaplasın diye lamda yaptım
            UserUI userUI = new UserUI(new User()); //güncel bir şekide verileri tabloda göstermek için
            userUI.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    loadUserTable(null);
                }
            });

        });

        this.btn_user_filter.addActionListener(e -> {
            ArrayList<User> filteredUsers = this.userController.filter(
                    this.fld_f_user_name.getText(),
                    (User.TYPE) this.cmb_f_user_type.getSelectedItem()
            );
            loadUserTable(filteredUsers);
        });

       this.btn_user_filter_reset.addActionListener(e -> {
           loadUserTable(null);
           this.fld_f_user_name.setText(null);
           this.cmb_f_user_type.setSelectedItem(null);
        });

    }

    private void  loadUserPopupMenu(){
        this.tbl_user.addMouseListener(new  MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selectedRow = tbl_user.rowAtPoint(e.getPoint());
                if (selectedRow != -1) {
                    tbl_user.setRowSelectionInterval(selectedRow, selectedRow);
                }
            }
        });

        this.popup_user.add("Güncelle").addActionListener(e -> {
            int selectedRow = tbl_user.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Lütfen bir satır seçiniz");
                return;
            }
              int selectID = Integer.parseInt(tbl_user.getValueAt(tbl_user.getSelectedRow(), 0).toString());
              UserUI userUI = new UserUI(this.userController.getById(selectID));
              userUI.addWindowListener(new WindowAdapter() {
                  @Override
                  public void windowClosed(WindowEvent e) {
                      loadUserTable(null);
                  }
              });

        });
        this.popup_user.add("Sil").addActionListener(  e ->{
            int selectedRow = tbl_user.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Lütfen bir satır seçiniz");
                return;
            }
            int selectID = Integer.parseInt(tbl_user.getValueAt(tbl_user.getSelectedRow(), 0).toString());
            if (Helper.confirm("sure")){
                if (this.userController.delete(selectID)){
                    Helper.showMsg("done");
                    loadUserTable(null);
                }else {
                    Helper.showMsg("error");
                }
            }

        });

        this.tbl_user.setComponentPopupMenu(this.popup_user);

    }

    private void loadUserTable(ArrayList<User> users) {
        Object[] columnUser = {"ID", "Kullanıcı Adı ve Soyadı", "Tipi", "Telefon", "E-posta", "Adres"};

        if(users==null) {
            users = this.userController.findAll();
        }
        //tablo sıfırlama
        DefaultTableModel clearModel = (DefaultTableModel)this.tbl_user.getModel();
        clearModel.setRowCount(0);

        this.tmdl_user.setColumnIdentifiers(columnUser);
        for (User user : users) {
            Object[] rowObject ={
                    user.getId(),
                    user.getName(),
                    user.getType(),
                    user.getPhone(),
                    user.getMail(),
                    user.getAddress()
            };
            this.tmdl_user.addRow(rowObject);
        }
        this.tbl_user.setModel(this.tmdl_user);
        this.tbl_user.getTableHeader().setReorderingAllowed(false);
        this.tbl_user.getColumnModel().getColumn(0).setPreferredWidth(50);
        //this.tbl_user.setEnabled(false);
    }
}