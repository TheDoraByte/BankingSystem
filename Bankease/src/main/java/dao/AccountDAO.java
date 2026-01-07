package dao;

import db.DBConnection;
import model.Account;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AccountDAO {

    public void createAccount(Account account) {
        long accountNo = System.currentTimeMillis();
        String sql = "INSERT INTO accounts(account_no,name,email,pin,balance) VALUES (?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, accountNo);
            ps.setString(2, account.getName());
            ps.setString(3, account.getEmail());
            ps.setDouble(4, account.getPin());
            ps.setDouble(5, account.getBalance());

            ps.executeUpdate();
            System.out.println("Account created successfully");
            System.out.println("Your Account Number is: " + accountNo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Account login(long accountNo, int pin) {

        String sql = "SELECT * FROM accounts WHERE account_no = ? AND pin = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setLong(1, accountNo);
            ps.setInt(2, pin);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Account acc = new Account();
                acc.setAccountId(rs.getInt("account_id")); // internal
                acc.setAccountNo(rs.getLong("account_no"));
                acc.setName(rs.getString("name"));
                acc.setEmail(rs.getString("email"));
                acc.setBalance(rs.getDouble("balance"));
                acc.setPin(rs.getInt("pin"));
                return acc;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void updateBalance(int accountId, double newBalance) {

        String sql = "UPDATE accounts SET balance = ? WHERE account_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, newBalance);
            ps.setInt(2, accountId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
