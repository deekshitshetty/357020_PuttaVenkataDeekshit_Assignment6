package org.example;
import java.sql.*;

public class AccountDAO {

    // Create Account
    public void createAccount(account account) {

        String sql =
                "INSERT INTO accounts(account_holder,balance) VALUES(?,?)";

        try (Connection con = databaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            //ps.setString(1, account.getAccountHolder());
            ps.setDouble(2, account.getBalance());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account Created Successfully");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Read Account
    public void getAccount(int id) {

        String sql =
                "SELECT * FROM accounts WHERE account_id=?";

        try (Connection con = databaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("ID : "
                        + rs.getInt("account_id"));
                System.out.println("Holder : "
                        + rs.getString("account_holder"));
                System.out.println("Balance : "
                        + rs.getDouble("balance"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View All Accounts
    public void getAllAccounts() {

        String sql = "SELECT * FROM accounts";

        try (Connection con = databaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("account_id")
                                + " | "
                                + rs.getString("account_holder")
                                + " | "
                                + rs.getDouble("balance")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update Account
    public void updateAccount(int id,
                              String holder,
                              double balance) {

        String sql =
                "UPDATE accounts SET account_holder=?, balance=? WHERE account_id=?";

        try (Connection con = databaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, holder);
            ps.setDouble(2, balance);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account Updated Successfully");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete Account
    public void deleteAccount(int id) {

        String sql =
                "DELETE FROM accounts WHERE account_id=?";

        try (Connection con = databaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Account Deleted Successfully");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Fund Transfer using Transaction
    public void transferFunds(
            int senderId,
            int receiverId,
            double amount) {

        Connection con = null;

        try {

            con = databaseConnection.getConnection();

            con.setAutoCommit(false);

            double senderBalance = 0;

            String checkBalance =
                    "SELECT balance FROM accounts WHERE account_id=?";

            PreparedStatement ps1 =
                    con.prepareStatement(checkBalance);

            ps1.setInt(1, senderId);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                senderBalance = rs.getDouble("balance");
            }

            if (senderBalance < amount) {
                throw new SQLException(
                        "Insufficient Balance");
            }

            String debit =
                    "UPDATE accounts SET balance=balance-? WHERE account_id=?";

            PreparedStatement debitPs =
                    con.prepareStatement(debit);

            debitPs.setDouble(1, amount);
            debitPs.setInt(2, senderId);

            debitPs.executeUpdate();

            String credit =
                    "UPDATE accounts SET balance=balance+? WHERE account_id=?";

            PreparedStatement creditPs =
                    con.prepareStatement(credit);

            creditPs.setDouble(1, amount);
            creditPs.setInt(2, receiverId);

            creditPs.executeUpdate();

            con.commit();

            System.out.println(
                    "Transaction Successful. Amount "
                            + amount
                            + " transferred.");

        } catch (Exception e) {

            try {

                if (con != null) {
                    con.rollback();
                    System.out.println(
                            "Transaction Failed. Rollback executed.");
                }

            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            System.out.println(e.getMessage());

        } finally {

            try {

                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}