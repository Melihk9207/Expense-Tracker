package pckg;

import java.sql.*;
import java.util.ArrayList;

public class Mainframe {

	public Connection getConnected() throws SQLException {
		return DriverManager.getConnection("jdbc:mysql://localhost:3306/project_3", "root", "gta5oyun");
	}

	public ArrayList<Transaction> getTransactions() throws SQLException {
		ArrayList<Transaction> list = new ArrayList<>();
		String sql = "SELECT id, amount, type, description, category, DATE_FORMAT(tdate, '%Y-%m-%d') AS tdate FROM transactions ORDER BY tdate DESC, id DESC";

		try (Connection con = getConnected();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				list.add(new Transaction(rs.getInt("id"), rs.getDouble("amount"), rs.getString("type"),
						rs.getString("description"), rs.getString("category"), rs.getString("tdate")));
			}
		}
		return list;
	}

	public void addTransaction(Transaction t) throws SQLException {
		String sql = "INSERT INTO transactions(amount,type,description,category,tdate) VALUES (?,?,?,?,?)";

		try (Connection con = getConnected(); PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setDouble(1, t.getAmount());
			ps.setString(2, t.getType());
			ps.setString(3, t.getDescription());
			ps.setString(4, t.getCategory());
			ps.setString(5, t.getDate());
			ps.executeUpdate();
		}
	}

	public void deleteTransaction(int id) throws SQLException {
		String sql = "DELETE FROM transactions WHERE id=?";
		try (Connection con = getConnected(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ps.executeUpdate();
		}
	}

	public double getTotal(String type) throws SQLException {
		// COALESCE is for if the amount is null, means user didn't insert anything then it returns 0
		// Returns the first non-null value in a list
		String sql = "SELECT COALESCE(SUM(amount),0) FROM transactions WHERE type=?";
		try (Connection con = getConnected(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, type);
			ResultSet rs = ps.executeQuery();
			rs.next();
			return rs.getDouble(1);
		}
	}

	public double getTotalIncome() throws SQLException {
		return getTotal("Income");
	}

	public double getTotalExpense() throws SQLException {
		return getTotal("Expense");
	}

	public double getBalance() throws SQLException {
		return getTotal("Income") - getTotal("Expense");
	}
}