package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import db.DatabaseConnection;
import model.User;


public class UserDao {
    private  Connection connection ;
    public UserDao(){this.connection = DatabaseConnection.getInstance();}

    public ArrayList<User> findAll() {
        ArrayList<User> users = new ArrayList<>();
        try{
            ResultSet rs = this.connection.createStatement().executeQuery("SELECT * FROM users");
            while (rs.next()) {
                users.add(this.match(rs));
            }
        }catch (SQLException exception){
            exception.printStackTrace();
        }
        return users;
    }

    public boolean save(User user) {
        String query= "INSERT INTO users " +
                "(" +
                "name," +
                "type," +
                "phone," +
                "mail," +
                "address" +
                ")" +
                " VALUES (?,?,?,?,?)";
        try {
            PreparedStatement pr = this.connection.prepareStatement(query);
            pr.setString(1, user.getName());
            pr.setString(2, user.getType().toString());
            pr.setString(3, user.getPhone());
            pr.setString(4, user.getMail());
            pr.setString(5, user.getAddress());
            return pr.executeUpdate() != -1;

        } catch (SQLException e) {
           e.printStackTrace();
        }

        return true;
    }
    public User getById(int id) {
        User user = null;
        String query = "SELECT * FROM users WHERE id = ?";
        try {
            PreparedStatement pr = this.connection.prepareStatement(query);
            pr.setInt(1, id);
            ResultSet rs = pr.executeQuery();
            if (rs.next()) {
                user = this.match(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }
    public boolean update(User user) {
        String query = "UPDATE users SET " +
                "name = ? ," +
                "type = ? ," +
                "phone = ? ," +
                "mail = ? ," +
                "address = ? " +
                "WHERE id = ?";
        try {
            PreparedStatement pr = this.connection.prepareCall(query);
            pr.setString(1, user.getName());
            pr.setString(2, user.getType().toString());
            pr.setString(3, user.getPhone());
            pr.setString(4, user.getMail());
            pr.setString(5, user.getAddress());
            pr.setInt(6, user.getId());
            return pr.executeUpdate() > 0 ;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
    public boolean delete(int id) {
        String query = "DELETE FROM users WHERE id = ?";
        try {
            PreparedStatement pr = this.connection.prepareStatement(query);
            pr.setInt(1, id);
            return pr.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return true;
    }
    public ArrayList<User> query(String query) {
        ArrayList<User> users = new ArrayList<>();
        try {
           ResultSet rs = this.connection.createStatement().executeQuery(query);
            while (rs.next()){
                users.add(this.match(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return users;
    }

    public User match (ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setName(rs.getString("name"));
        user.setMail(rs.getString("mail"));
        user.setPhone(rs.getString("phone"));
        user.setAddress(rs.getString("address"));
        user.setType(User.TYPE.valueOf(rs.getString("type")));
        return user;
    }
}
