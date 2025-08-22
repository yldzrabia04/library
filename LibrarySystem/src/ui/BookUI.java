package ui;
import controller.BookController;
import model.Book;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BookUI extends JFrame {
    private JPanel container;
    private JLabel lbl_title;
    private JLabel lbl_book_name;
    private JTextField fld_book_name;
    private JTextField fld_book_author;
    private JTextField fld_book_ısbn;
    private JTextField fld_book_stock;
    private JButton btn_book;
    private JLabel lbl_book_author;
    private JLabel lbl_book_ısbn;
    private JLabel lbl_book_stock;
    private Book book ;
    private BookController bookController;

    public BookUI(Book book) {
        this.book = book;
        this.bookController = new BookController();

        this.add(container);
        this.setTitle("Kitap Ekle/Düzenle");
        this.setSize(300, 500);

        int x = (Toolkit.getDefaultToolkit().getScreenSize().width - this.getSize().width) / 2;
        int y = (Toolkit.getDefaultToolkit().getScreenSize().height - this.getSize().height) / 2;
        this.setLocation(x, y);
        this.setVisible(true);


        if (this.book.getId() == 0) {
            this.lbl_title.setText("Kitap Ekle");
        }else {
            this.lbl_title.setText("Kitap Düzenle");
            this.fld_book_name.setText(this.book.getName());
            this.fld_book_author.setText(this.book.getAuthor());
            this.fld_book_ısbn.setText(String.valueOf(book.getIsbn())); //long bir değer olduğu için stringe çevriliyor
            this.fld_book_stock.setText(String.valueOf(book.getStock())); //int bir değer olduğu için stringe çevriliyor


        }
       /* btn_book.addActionListener(e -> {
            JTextField checkList = {
                    this.fld_book_name,
                    this.fld_book_author,
                    this
            }


        });*/
    }
}
