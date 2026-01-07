package dao;

import db.DBConnection;
import model.Transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TransactionDAO {

    // 1️⃣ Insert a new transaction (Credit / Debit)
    public void addTransaction(Transaction txn) {

        String sql = "INSERT INTO transactions (account_id, type, amount) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, txn.getAccountId());
            ps.setString(2, txn.getType());
            ps.setDouble(3, txn.getAmount());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 2️⃣ Get all transactions for an account
    public List<Transaction> getTransactionsByAccount(int accountId) {

        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE account_id = ? ORDER BY date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Transaction txn = new Transaction();
                txn.setTransactionId(rs.getInt("transaction_id"));
                txn.setAccountId(rs.getInt("account_id"));
                txn.setType(rs.getString("type"));
                txn.setAmount(rs.getDouble("amount"));
                txn.setDate(rs.getTimestamp("date"));

                transactions.add(txn);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return transactions;
    }
}
