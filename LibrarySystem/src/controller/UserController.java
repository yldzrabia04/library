package controller;

import dao.UserDao;
import db.Helper;
import model.User;

import java.util.ArrayList;


public class UserController {
    private final UserDao userDao = new UserDao();

    public ArrayList<User> findAll() {

        return this.userDao.findAll();
    }
    public boolean save(User user) {
        return this.userDao.save(user);
    }
    public User getById(int id) {
        return this.userDao.getById(id);
    }
    public boolean update(User user) {
        if (this.getById(user.getId()) == null){
            Helper.showMsg(user.getId()+"ID kayıtlı müşteri bulunamadı");
            return false;
        }
        return this.userDao.update(user);
    }
    public boolean delete(int id) {
        if (this.getById(id) == null) {
            Helper.showMsg(id + "ID kayıtlı müşteri bulunamadı");
            return false;
        }
        return this.userDao.delete(id);
    }
    public ArrayList<User> filter(String name, User.TYPE type){
        String query = "SELECT * FROM users ";

        ArrayList<String> whereList = new ArrayList<>();

        if (name.length() > 0){
            whereList.add("name LIKE '%" + name + "%'");
        }
        if (type != null){
            whereList.add("type = '" + type + "'");
        }
        if (whereList.size() > 0){
            String whereQuery = String.join(" AND " , whereList);
            query += " WHERE " + whereQuery;
        }
        return this.userDao.query(query);
    }
}
