package MyBank;

import java.time.LocalDateTime;

public class CrudEncapsulated {
	private String username;
	private long phonenumber;
	private String password;
	private int balance;

	private int withdraw;
	private int deposite;
	private LocalDateTime timestamp;

	public String toString() {
		return "Username: " + username + ", Phone: " + phonenumber;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public void setPhonenumber(long phonenumber) {
		this.phonenumber = phonenumber;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public long getPhonenumber() {
		return phonenumber;
	}

	public String getPassword() {
		return password;
	}

	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	public int getWithdraw() {
		return withdraw;
	}

	public void setWithdraw(int withdraw) {
		this.withdraw = withdraw;
	}

	public int getDeposite() {
		return deposite;
	}

	public void setDeposite(int deposite) {
		this.deposite = deposite;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
}
