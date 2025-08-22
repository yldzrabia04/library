package dao;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import db.DatabaseConnection;
import model.Book;
import model.User;

public class BookDao {
    private  Connection connection ;
    public BookDao(){
        this.connection = DatabaseConnection.getInstance();
    }

    public ArrayList<Book> findAll() {
        ArrayList<Book> books = new ArrayList<>();
        try{
            ResultSet rs = this.connection.createStatement().executeQuery("SELECT * FROM book");
            while (rs.next()) {
                books.add(this.match(rs));
            }
        }catch (SQLException exception){
            exception.printStackTrace();
        }
        return books;
    }

    public Book match (ResultSet rs) throws SQLException {
        Book book = new Book();
        book.setId(rs.getInt("id"));
        book.setName(rs.getString("name"));
        book.setAuthor(rs.getString("author"));
        book.setIsbn(rs.getLong("ısbn"));
       book.setStock(rs.getInt("stock"));
        return book;
    }

}
