package tn.fsb.dao;

import tn.fsb.PasswordManager;
import tn.fsb.model.Account;
import tn.fsb.model.User;
import tn.fsb.utils.AccountDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class accountdbDAO {
    private static Connection connTo_accountdb = AccountDB.getInstance();

    public static boolean emailExistence(String email) {
        Statement stmt;
        ResultSet rs;

        try{
            stmt = connTo_accountdb.createStatement();
            rs = stmt.executeQuery("SELECT * FROM accounts");
            while (rs.next()) {
                if (rs.getString("email").equals(email)) {
                    return true;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }
    public static boolean passwordChecker(String email,String password) {
        Statement stmt;
        ResultSet rs;

        try{
            stmt = connTo_accountdb.createStatement();
            rs = stmt.executeQuery("SELECT * FROM accounts");
            while (rs.next()) {
                if (rs.getString("email").equals(email)) {
                    if  (PasswordManager.checkPassword(password, rs.getString("password"))) {
                        return true;
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public static boolean usernameChecker(String username){
        Statement stmt;
        ResultSet rs;

        try{
            stmt = connTo_accountdb.createStatement();
            rs = stmt.executeQuery("SELECT * FROM accounts");
            while (rs.next()) {
                if (rs.getString("username").equals(username)) {
                        return true;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public static int userId() throws SQLException {
        Statement stmt;
        ResultSet rs;

        List<Integer>  listUserID = new ArrayList<>();
        try{
            stmt = connTo_accountdb.createStatement();
            rs = stmt.executeQuery("SELECT * FROM users");

            while (rs.next()) {
                listUserID.add(rs.getInt("id"));
            }

            listUserID.sort(Comparator.naturalOrder());

            return (listUserID.isEmpty()) ? 1 : listUserID.get(listUserID.size()-1) + 1;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void addToDb(Object obj) {
        String accQuery = "INSERT INTO accounts (email, password, has_active_subscription, username, user_id) VALUES (?, ?, ?, ?, ?)";
        String userQuery = "INSERT INTO users (id,nom,prenom,age,nationality,date_de_naissance)VALUES (?, ?, ?, ?, ?, ?)";

        try{
            PreparedStatement addacc = connTo_accountdb.prepareStatement(accQuery);
            PreparedStatement adduser = connTo_accountdb.prepareStatement(userQuery);

            if (obj instanceof Account) {
                addacc.setString(1, ((Account) obj).getEmail());
                addacc.setString(2, ((Account) obj).getPassword());
                addacc.setBoolean(3, false);
                addacc.setString(4, ((Account) obj).getUsername());
                addacc.setInt(5, ((Account) obj).getUser_id());

                addacc.executeUpdate();

            }

            else if (obj instanceof User) {
                adduser.setInt(1, ((User) obj).getId());
                adduser.setString(2, ((User) obj).getNom());
                adduser.setString(3, ((User) obj).getPrenom());
                adduser.setInt(4, ((User) obj).getAge());
                adduser.setString(5, ((User) obj).getNationality());
                adduser.setObject(6, ((User) obj).getDate_de_naissance());

                adduser.executeUpdate();
            }




        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static void changePassword(String email, String newPassword) {

        try {
            String sql = "UPDATE accounts SET password = ? WHERE email = ?";
            PreparedStatement preparedStatement = connTo_accountdb.prepareStatement(sql);
            preparedStatement.setString(1, newPassword);
            preparedStatement.setString(2, email);
            preparedStatement.executeUpdate();

        }catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
