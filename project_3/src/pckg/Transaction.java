package pckg;

public class Transaction {

	private int id;
	private double amount;
	private String type;
	private String description;
	private String category;
	private String date;

	public Transaction(int id, double amount, String type, String description, String category, String date) {
		this.id = id;
		this.amount = amount;
		this.type = type;
		this.description = description;
		this.category = category;
		this.date = date;
	}

	public Transaction(double amount, String type, String description, String category, String date) {
		this(0, amount, type, description, category, date);
	}

	public int getId() {
		return id;
	}

	public double getAmount() {
		return amount;
	}

	public String getType() {
		return type;
	}

	public String getDescription() {
		return description;
	}

	public String getCategory() {
		return category;
	}

	public String getDate() {
		return date;
	}

	@Override
	public String toString() {
		String d = description == null ? "" : description;
		String c = category == null ? "" : category;
		return date + " | " + type + " | " + amount + " | " + c + " | " + d;
	}
}