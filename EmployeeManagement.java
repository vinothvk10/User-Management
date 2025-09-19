package com.jdbcIntro;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class EmployeeManagement {
	public static void main(String[] args) throws SQLException {
		Employee e = new Employee();
	Scanner sc = new Scanner(System.in) ;	
			while(true) {
				System.out.println();
				System.out.println("///Employee Management////");
				System.out.println("1.get Employee Details ");
				System.out.println("2.Add Employee Details  ");
				System.out.println("3.Update Employee Details ");
				System.out.println("4.Delete Employee Details  ");
				System.out.println("5.Exit");
				int input = sc.nextInt();
				switch(input) {
				case 1:{
					e.getEmployee();
					break;
				}
				case 2:{
					e.insertEmp();
					break;
				}
				case 3:{
					e.updateEmp();
					break;
				}
				case 4:{
					e.deleteEmp();
					break;
				}
				case 5:{
					System.out.println("ThankYou!!..");
					break;
				}
				default:{
					System.out.println("Invalid input");
				}
				}
			}
		}
	}


class Employee extends EmployeeManagement{
	String url="jdbc:mysql://localhost:3306/jdbc";
	String user="root";
	String pwd="root";
	
	Scanner sc = new Scanner(System.in);
	public void getEmployee() throws SQLException {
		try(
			Connection con = DriverManager.getConnection(url, user, pwd);
			Statement st = con.createStatement();
			){
			String Query="select * from employee";
			ResultSet rs = st.executeQuery(Query);
			
			while(rs.next()) {
				System.out.println("Employee Eid"+" :"+rs.getInt("eid"));
				System.out.println("Employee Name"+" :"+rs.getString("name"));
				System.out.println("Employee Salary"+": "+rs.getInt("salary"));
				System.out.println("-------------------------------");
			}
		}
	}
	public void insertEmp() throws SQLException {
		System.out.println("Enter Employee Eid:");
		int eid=sc.nextInt();
		System.out.println("Enter Employee Name:");
		String ename=sc.next();
		System.out.println("Enter Employee Salary:");
		int salary = sc.nextInt();
		String Query="insert into employee values(?,?,?)";
		try(
			Connection con = DriverManager.getConnection(url,user,pwd);
			PreparedStatement pst =con.prepareStatement(Query)
			){
			pst.setInt(1,eid);
			pst.setString(2,ename);
			pst.setInt(3, salary);
			int rows = pst.executeUpdate();
			System.out.println();
			System.out.println("No.of.rows.Affected:" + ""+rows);
			System.out.println("Employee Details Added Successfully");
			System.out.println("------------------------");
			System.out.println();
		}
	}
	public void updateEmp() throws SQLException{
		
		System.out.println("Enter Update Name :");
		String ename=sc.next();
		System.out.println("Enter Update Salary:");
		int salary=sc.nextInt();
		System.out.println("Enter Eid To Update:");
		int eid=sc.nextInt();
		String Query="update employee set name=? ,salary=? where eid=?";
		try(
			Connection con = DriverManager.getConnection(url,user,pwd);
			PreparedStatement pst = con.prepareStatement(Query)){
			pst.setString(1, ename);
			pst.setInt(2,salary);
			pst.setInt(3, eid);
			int rows =pst.executeUpdate();
			System.out.println();
			System.out.println("No.of.Rows Affected"+":"+rows);
			System.out.println("Employee Details Updated");
			System.out.println("------------------------");
			System.out.println();
		}
	}
	public void deleteEmp() throws SQLException {
		System.out.println("Enter Eid To Delete:");
		int eid=sc.nextInt();
		String Query ="delete from employee where eid=?";
		try(
			Connection con = DriverManager.getConnection(url, user, pwd);
			PreparedStatement pst =con.prepareStatement(Query);
			){
			pst.setInt(1,eid);
			int rows = pst.executeUpdate();
			System.out.println();
			System.out.println("No.of.Rows Affected"+":"+rows);
			System.out.println("Employee Details Deleted");
			System.out.println("------------------------");
			System.out.println();
		}
	}
}
