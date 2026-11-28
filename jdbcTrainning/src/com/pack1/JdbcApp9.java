package com.pack1;

import java.sql.*;

import java.util.Scanner;

public class JdbcApp9 {
    String driver = "oracle.jdbc.OracleDriver";
    String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
    String DBuname = "scott";
    String DBpwd = "tiger";

    Scanner sc = new Scanner(System.in);

    public Connection connect() {
        try {
            Class.forName(driver);
            return DriverManager.getConnection(DBurl, DBuname, DBpwd);
        } catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    void insertEmployeeData() {
    		Connection con = connect();
        try {
        		
            PreparedStatement pstmt = con.prepareStatement(
                "INSERT INTO EmployeeRegistration (ename, pword, fname, lname, addr, mid, phn) VALUES (?, ?, ?, ?, ?, ?, ?)"
            );

            System.out.print("Enter employee Name : ");
            String ename = sc.nextLine();
            System.out.print("Enter employee Password : ");
            String epassword = sc.nextLine();
            System.out.print("Enter employee First Name : ");
            String efname = sc.nextLine();
            System.out.print("Enter employee Last Name : ");
            String elname = sc.nextLine();
            System.out.print("Enter employee Address : ");
            String eaddr = sc.nextLine();
            System.out.print("Enter employee Mail ID : ");
            String emid = sc.nextLine();
            System.out.print("Enter employee Contact : ");
            String ephone = sc.nextLine();

            pstmt.setString(1, ename);
            pstmt.setString(2, epassword);
            pstmt.setString(3, efname);
            pstmt.setString(4, elname);
            pstmt.setString(5, eaddr);
            pstmt.setString(6, emid);
            pstmt.setString(7, ephone);

            pstmt.executeUpdate();
            System.out.println("Employee data inserted successfully");
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    void loginUser() {
        try (Connection con = connect()) {
            PreparedStatement pstmt1 = con.prepareStatement(
                "SELECT * FROM EmployeeRegistration WHERE ename=? AND pword=?"
            );

            IO.println("***** Login Here *****");
            System.out.print("Enter employee Name: ");
            String eName = sc.nextLine();
            System.out.print("Enter password: ");
            String pass = sc.nextLine();

            pstmt1.setString(1, eName);
            pstmt1.setString(2, pass);

            ResultSet rst = pstmt1.executeQuery();

            if(rst.next()) {
                System.out.println("\nLogin successful!");
                System.out.println("Welcome " + rst.getString("fname") + " " + rst.getString("lname"));

                boolean exit = false;
                while(!exit) {
                    System.out.println("\n1. View Profile");
                    System.out.println("2. Update Profile");
                    System.out.println("3. Exit");
                    System.out.print("Choose option: ");
                    int choice = sc.nextInt();
                    sc.nextLine(); // consume newline

                    switch(choice) {
                        case 1:
                            System.out.println("Address : " + rst.getString("addr"));
                            System.out.println("Mail ID : " + rst.getString("mid"));
                            System.out.println("Phone   : " + rst.getString("phn"));
                            break;
                        case 2:
                            System.out.print("Enter new Address: ");
                            String newAddr = sc.nextLine();
                            System.out.print("Enter new Mail ID: ");
                            String newMid = sc.nextLine();
                            System.out.print("Enter new Phone: ");
                            String newPhN = sc.nextLine();

                            PreparedStatement updateStmt = con.prepareStatement(
                                "UPDATE EmployeeRegistration SET addr=?, mid=?, phn=? WHERE ename=?"
                            );
                            updateStmt.setString(1, newAddr);
                            updateStmt.setString(2, newMid);
                            updateStmt.setString(3, newPhN);
                            updateStmt.setString(4, eName);
                            updateStmt.executeUpdate();
                            System.out.println("Profile updated successfully!");
                            break;
                        case 3:
                            exit = true;
                            break;
                        default:
                            System.out.println("Invalid choice!");
                    }
                }
            } else {
                System.out.println("Invalid username or password. Try again.");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        JdbcApp9 obj = new JdbcApp9();
        // obj.insertEmployeeData(); // run once for registration
        obj.loginUser();             // run for login + profile options
    }
}
