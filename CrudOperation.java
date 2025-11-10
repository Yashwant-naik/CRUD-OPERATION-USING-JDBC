package CreateStatement;

import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;

public class CrudOperation {
	Connection con = null;
	Statement stmt = null;
	ResultSet rs = null;
	BankAccount b=null;

	void insert(int EMP_ID, String NAME, String DEPT, double sal) {
		String qry = "insert into bankemployee values('" + EMP_ID + "','" + NAME + "','" + DEPT + "','" + sal + "')";

		try {
			stmt.execute(qry);
		} catch (SQLException e) {

			System.out.println("Exception While Inserting");
		}
		System.out.println("Data Inserted Succefully! Thank You");
	}

	void Read() throws SQLException {
		String qry = "select *from bankemployee";
		boolean val = stmt.execute(qry);
		if (val) {
			rs = stmt.getResultSet();
		}
		if (!rs.isBeforeFirst()) {
			System.out.println("No records found in the table.");
			return;
		}

		while (rs.next()) {
			int id = rs.getInt(1);
			String name = rs.getString(2);
			String dept = rs.getString(3);
			double sal = rs.getDouble(4);
//			System.out.println(id + " " + name + " " + dept + " " + sal);
			 
				 b=new BankAccount(id,name,dept,sal);
			   ArrayList rt=new ArrayList();
			    rt.add(b);
			    System.out.println(rt );
		 
		}
	}

	void updateName(int id, String name) {
		String qry = "update bankemployee set EMP_NAME='" + name + "' where EMP_ID='" + id + "'";
		try {
			stmt.execute(qry);
		} catch (SQLException e) {

			System.out.println("Exception While Updating Name");
		}
		System.out.println("Updated Successfully!");

	}

	void updateDepartment(int id, String dept) {
		String qry = "update bankemployee set DEPARTMENT='" + dept + "' where EMP_ID='" + id + "'";
		try {
			stmt.execute(qry);
		} catch (SQLException e) {

			System.out.println("Exception While Updating DepartmentName");
		}
		System.out.println("Updated Successfully!");

	}

	void updateSalary(int id, double sal) {
		String qry = "update bankemployee set SALARY='" + sal + "' where EMP_ID='" + id + "'";
		try {
			stmt.execute(qry);
		} catch (SQLException e) {

			System.out.println("Exception While Updating Salary");
		}
		System.out.println("Updated Successfully!");
	}

	void delete(int id) {
		String qry = "delete from bankemployee where EMP_ID='" + id + "'";
		try {
			stmt.execute(qry);
		} catch (SQLException e) {

			System.out.println("Exception While Deleting");
		}
		System.out.println("Deleted Succesfully!");
	}

	public static void main(String[] args) {

		CrudOperation j = new CrudOperation();
		String url = "jdbc:mysql://localhost:3306/mybank?user=root&password=161117";
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			j.con = DriverManager.getConnection(url);
			j.stmt = j.con.createStatement();
		} catch (ClassNotFoundException | SQLException e) {

			System.out.println("Exception While Connection");
		}

		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println(" ");
			System.out.println("Please Enter Your Choice");
			System.out.println("1.Insert");
			System.out.println("2.Update");
			System.out.println("3.Read");
			System.out.println("4.Delete");
			System.out.println("5.Exit");
			int choice = sc.nextInt();
			switch (choice) {
			case 1: {
				System.out.println("Enter Your Id: ");
				int id = sc.nextInt();
				System.out.println("Enter Your Name: ");
				String name = sc.next();
				System.out.println("Enter Your Department Name: ");
				String dept = sc.next();
				System.out.println("Enter Your salary: ");
				double sal = sc.nextDouble();
				j.insert(id, name, dept, sal);
				break;

			}
			case 2: {
				boolean b = true;
				while (b) {
					System.out.println(" ");
					System.out.println("Enter A Choice For What You Want To Update");
					System.out.println("1.Update Name");
					System.out.println("2.Update Department");
					System.out.println("3.Update Sallary");
					System.out.println("4. Exit");
					int choice1 = sc.nextInt();
					switch (choice1) {
					case 1: {
						System.out.println("Enter Id");
						int id = sc.nextInt();
						System.out.println("Enter a New Name To update");
						String name = sc.next();
						j.updateName(id, name);
						break;

					}
					case 2: {

						System.out.println("Enter Id");
						int id = sc.nextInt();
						System.out.println("Enter a New Department_Name To update");
						String dept = sc.next();
						j.updateDepartment(id, dept);
						break;

					}
					case 3: {

						System.out.println("Enter Id");
						int id = sc.nextInt();
						System.out.println("Enter a New Salary To update");
						double sal = sc.nextDouble();
						j.updateSalary(id, sal);
						break;

					}
					case 4: {
						b = false;
						break;
					}
					default:
						throw new IllegalArgumentException("Unexpected value: " + choice1);
					}
				}
				break;

			}
			case 3: {
				try {
					j.Read();
				} catch (SQLException e) {

					System.out.println("Exception While Reading");
				}
				break;
			}
			case 4: {
				System.out.println("Enter The Id To Delete The Record:");
				int id = sc.nextInt();
				j.delete(id);
				break;
			}
			case 5: {
				System.out.println("Successfully Exited!!");
				System.exit(0);

			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + choice);
			}
		}

	}
}
