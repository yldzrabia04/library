package controller;

import dao.BookDao;
import model.Book;
import db.Helper;
import java.util.ArrayList;

public class BookController {
    private final BookDao bookDao =  new BookDao();

    public ArrayList<Book> findAll() {
        return this.bookDao.findAll();
    }
}
