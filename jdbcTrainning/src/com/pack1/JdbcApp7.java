package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class JdbcApp7 {

    private String driver = "oracle.jdbc.OracleDriver";
    private String DBurl = "jdbc:oracle:thin:@localhost:1521:free";
    private String DBuname = "scott";
    private String DBpwd = "tiger";

    private String query = "SELECT * FROM employee";
    private String q2 = "SELECT eid, efname, esal FROM employee";

    Scanner sc = new Scanner(System.in);

    Connection connect() {

        Connection con = null;

        try {
            Class.forName(driver);

            con = DriverManager.getConnection(
                    DBurl,
                    DBuname,
                    DBpwd
            );

            System.out.println("Connected to DataBase");
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }


    void meth3() {

        System.out.println("Implementing Scrollable ResultSet === print\n");

        try {

            Connection con = connect();

            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);

            ResultSet rs = stmt.executeQuery(query);

            // Move cursor after the last row
            rs.afterLast();

            System.out.println("---------- After Last ---------------");

            // Print records in reverse order
            while (rs.previous()) {
            		System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
            }


            System.out.println("---------- Previous ---------------");

            // Cursor is currently before first row
            // Move forward and print records
            while (rs.next()) {
                System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
            }


            System.out.println("---------- Next ---------------");

            // Move directly to last row
            if (rs.last()) {
            		System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
            }


            System.out.println("---------- Last ---------------");


            // Move 6th row from the end
            if (rs.absolute(-6)) {
            		System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));          
            }


            System.out.println("---------- Absolute ---------------");


            // Move 2 rows backward
            if (rs.relative(-2)) {
            		System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getInt(4)+" "+rs.getString(5));
            }


            System.out.println("---------- Relative ---------------");
        }
        catch (Exception e) {
            e.printStackTrace();
        } 
    }


    void meth4() {

        System.out.println("Entered");

        try {

            Connection con = connect();

            Statement stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);

            ResultSet rs = stmt.executeQuery(q2);

            System.out.println("Enter the eid:");

            // eid is String
            String value = sc.nextLine();


            boolean found = false;


            while (rs.next()) {

                // eid is String
                String empid = rs.getString(1);


                if (value.equals(empid)) {

                    found = true;

                    System.out.println(
                            "Enter salary to update in Database:"
                    );

                    int updateSal = sc.nextInt();


                    System.out.println(
                            "Update the Salary for employee: "
                            + rs.getString(2)
                    );


                    // Column 3 = salary
                    rs.updateInt(3, updateSal);

                    // Save changes
                    rs.updateRow();


                    System.out.println(
                            "Salary Updated Successfully."
                    );

                    break;
                }
            }


            if (!found) {

                System.out.println("Employee not found.");

                rs.close();
                stmt.close();
                con.close();

                return;
            }


            System.out.println(
                    "Data Updated. Do you want to view the data (Y/N):"
            );


            // Consume leftover Enter
            sc.nextLine();

            char ch = sc.nextLine().charAt(0);


            switch (ch) {

                case 'Y', 'y' -> {

                    System.out.println(
                            "Enter the row number to view:"
                    );

                    int row = sc.nextInt();


                    if (rs.absolute(row)) {

                        System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getInt(3));
                    }
                    else {

                        System.out.println(
                                "Invalid row number."
                        );
                    }
                }


                case 'N', 'n' -> {

                    System.out.println("Thanks!!");
                }


                default -> {

                    System.out.println(
                            "Invalid input"
                    );
                }
            }


            rs.close();
            stmt.close();
            con.close();

        }
        catch (Exception e) {

            e.printStackTrace();
        }
    }


    public static void main(String[] args) {

        JdbcApp7 obj = new JdbcApp7();

        	obj.meth3();

        obj.meth4();
    }
}