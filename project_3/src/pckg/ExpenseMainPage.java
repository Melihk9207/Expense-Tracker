package pckg;

import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;

public class ExpenseMainPage extends JFrame {

	private JTextField txtAmount;
	private JTextField txtDescription;
	private JDateChooser dateChooser;
	private JComboBox<String> cbType;
	private JComboBox<String> cbCategory;

	private DefaultListModel<Transaction> model;
	private JList<Transaction> list;

	private JLabel lblIncome;
	private JLabel lblExpense;
	private JLabel lblBalance;

	private Mainframe mf = new Mainframe();
	private final SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			try {
				ExpenseMainPage frame = new ExpenseMainPage();
				frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public ExpenseMainPage() {
		setTitle("Simple Expense Tracker");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 760, 460);

		JPanel contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(12, 12, 12, 12));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblAmount = new JLabel("Amount");
		lblAmount.setBounds(12, 12, 80, 20);
		contentPane.add(lblAmount);

		txtAmount = new JTextField();
		txtAmount.setBounds(100, 12, 220, 24);
		contentPane.add(txtAmount);

		JLabel lblType = new JLabel("Type");
		lblType.setBounds(12, 46, 80, 20);
		contentPane.add(lblType);

		cbType = new JComboBox<>(new String[] { "Income", "Expense" });
		cbType.setBounds(100, 46, 220, 24);
		contentPane.add(cbType);

		JLabel lblDesc = new JLabel("Description");
		lblDesc.setBounds(12, 80, 80, 20);
		contentPane.add(lblDesc);

		txtDescription = new JTextField();
		txtDescription.setBounds(100, 80, 220, 24);
		contentPane.add(txtDescription);

		JLabel lblDate = new JLabel("Date");
		lblDate.setBounds(12, 114, 160, 20);
		contentPane.add(lblDate);

		dateChooser = new JDateChooser();
		dateChooser.setBounds(100, 114, 220, 24);
		dateChooser.setDateFormatString("yyyy-MM-dd");
		dateChooser.setDate(new java.util.Date());
		contentPane.add(dateChooser);

		JLabel lblCategory = new JLabel("Category");
		lblCategory.setBounds(12, 148, 80, 20);
		contentPane.add(lblCategory);

		cbCategory = new JComboBox<>(new String[] { "Food", "Transport", "Fun", "Bills", "Health", "Other" });
		cbCategory.setEditable(true);
		cbCategory.setBounds(100, 148, 220, 24);
		contentPane.add(cbCategory);

		JButton btnAdd = new JButton("Add");
		btnAdd.setBounds(68, 180, 105, 28);
		btnAdd.addActionListener(this::onAdd);
		contentPane.add(btnAdd);

		JButton btnDelete = new JButton("Delete Selected");
		btnDelete.setBounds(176, 180, 155, 28);
		btnDelete.addActionListener(this::onDelete);
		contentPane.add(btnDelete);

		model = new DefaultListModel<>();
		list = new JList<>(model);
		JScrollPane sp = new JScrollPane(list);
		sp.setBounds(360, 12, 375, 300);
		contentPane.add(sp);

		lblIncome = new JLabel("Total Income: 0.00");
		lblIncome.setBounds(12, 260, 300, 20);
		contentPane.add(lblIncome);

		lblExpense = new JLabel("Total Expense: 0.00");
		lblExpense.setBounds(12, 290, 300, 20);
		contentPane.add(lblExpense);

		lblBalance = new JLabel("Balance: 0.00");
		lblBalance.setBounds(12, 320, 300, 20);
		contentPane.add(lblBalance);

		try {
			refreshListAndTotals();
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, e.getMessage());
		}
	}

	private void onAdd(ActionEvent e) {
		try {
			double amount = Double.parseDouble(txtAmount.getText().trim().replace(",", "."));
			String type = cbType.getSelectedItem().toString();
			String description = txtDescription.getText().trim();
			String category = cbCategory.getSelectedItem().toString().trim();

			if (dateChooser.getDate() == null) {
				JOptionPane.showMessageDialog(this, "Please select a date.");
				return;
			}

			String dateStr = df.format(dateChooser.getDate());

			if (amount < 0)
				amount = -amount;

			mf.addTransaction(new Transaction(amount, type, description, category, dateStr));

			txtAmount.setText(" ");
			txtDescription.setText(" ");
			dateChooser.setDate(new java.util.Date());

			refreshListAndTotals();
			JOptionPane.showMessageDialog(this, "Transaction added.");
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}

	private void onDelete(ActionEvent e) {
		try {
			Transaction selected = list.getSelectedValue();
			if (selected == null) {
				JOptionPane.showMessageDialog(this, "Select an item first.");
				return;
			}

			mf.deleteTransaction(selected.getId());
			refreshListAndTotals();
			JOptionPane.showMessageDialog(this, "Deleted.");
		} catch (Exception ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
		}
	}

	private void refreshListAndTotals() throws Exception {
		model.removeAllElements();

		for (Transaction t : mf.getTransactions()) {
			model.addElement(t);
		}

		lblIncome.setText("Total Income: " + mf.getTotalIncome());
		lblExpense.setText("Total Expense: " + mf.getTotalExpense());
		lblBalance.setText("Balance: " + mf.getBalance());
	}
}