package org.example;
import java.util.Scanner;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;
// the classes that inherit from this class can be suited for creation of specific tables
// without the need of user input
public class TableCreator {

    private static String user = "root";
    private static String pass = "SiSo451s923/!1232£4$";
    private static String url = "jdbc:mysql://localhost:3306/tablecreator_project";

    private static void createTableInDatabase(Connection conn, String tableDefinition, String tableName) throws SQLException {

        try (Statement stmt = conn.createStatement()){
            stmt.executeUpdate(tableDefinition);
            System.out.println("Table " + tableName + " created successfully.");

        } catch (SQLException e) {
            System.err.println("Error creating table: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args){
        try (Connection conn = connectToDatabase()){
            List<Object> res = getTableDefinitionFromUser();
            String tableDefinition = res.get(0).toString();
            String tableName = res.get(1).toString();
            createTableInDatabase(conn, tableDefinition, tableName);


        }
        catch (SQLException e){
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }

    }

    private static Connection connectToDatabase() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }

    private static List<Object> getTableDefinitionFromUser(){
        List<Object> result = new ArrayList<>();


        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the table name: ");

        String tableName = scanner.nextLine();

        System.out.println("Enter how many columns the table has:");

        int numOfColumns = scanner.nextInt();
        String[] columnNames = new String[numOfColumns];
        String[] columnTypes = new String[numOfColumns];
        StringBuilder finalCommandString = new StringBuilder();

        scanner.nextLine();
        finalCommandString.append("CREATE TABLE ").append(tableName).append(" ( \n");

        for (int i = 0; i < numOfColumns; i++){
            System.out.println("Enter column " + (i + 1) + " Name:");
            String columnName = scanner.nextLine();
            columnNames[i] = columnName;

            System.out.println("Enter column " + (i + 1) + " Type:");
            String columnType = scanner.nextLine();
            columnTypes[i] = columnType;

            if (i == numOfColumns - 1){
                finalCommandString.append(columnName).append(" ").append(columnType).append("\n);");
            }
            else {
                finalCommandString.append(columnName).append(" ").append(columnType).append(",\n");
            }

        }


        System.out.println(finalCommandString);
        result.add(finalCommandString);
        result.add(tableName);
        return result;


    }



}
