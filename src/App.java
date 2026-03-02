import config.DbConfig;
import entity.Customer;
import service.BillingService;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    private static void showAllCustomers() throws SQLException{
        Connection conn = DbConfig.getConnection();
        Statement statement = conn.createStatement();
        ResultSet rs = statement.executeQuery("select * from customers");
        System.out.println("id| name  | phone ");
        while(rs.next()){
            System.out.println(rs.getInt("id")+" |"+rs.getString("name")+"|"+rs.getString("phone"));
        }
    }

    private static void showAllVehicles() throws SQLException{
        Connection conn = DbConfig.getConnection();
        Statement statement = conn.createStatement();
        ResultSet rs = statement.executeQuery("select * from vehicles");
        System.out.println("id| Customer_id  | Number_plate | model ");
        while(rs.next()){
            System.out.println(rs.getInt("id")+" |"+rs.getInt("customer_id")+"|"+rs.getString("number_plate")+"|"+rs.getString("model"));
        }
    }

    private static void showAllServices() throws SQLException{
        Connection conn = DbConfig.getConnection();
        Statement statement = conn.createStatement();
        ResultSet rs = statement.executeQuery("select * from services");
        System.out.println("id| Description | Cost");
        while(rs.next()){
            System.out.println(rs.getInt("id")+" |"+rs.getString("description")+"|"+rs.getDouble("Cost"));
        }
    }
    public static void main(String[] args) throws SQLException {
        Scanner sc = new Scanner(System.in);
        BillingService service = new BillingService();
        System.out.println("Select any one");



        while(true){
            System.out.println("1. Add Customer with vehicle\n2. Generate Invoice\n3. Show Invoice\n4. Exit");
            int ch = sc.nextInt();
            switch (ch){
                case 1:
                    System.out.print("Customer NAme: ");;
                    String name = sc.next();
                    System.out.print("Phone: ");
                    String phone = sc.next();
                    service.customerService.addCustomer(new Customer(0,name,phone));
                    break;
                case 2:
                    System.out.println("<-Select The Customer id->");
                    showAllCustomers();
                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt();
                    System.out.println("<-Select The Vehicle id->");
                    showAllVehicles();

                    System.out.print("Enter Vehicle Id: ");
                    int vid = sc.nextInt();
                    System.out.println("<-Select The Services id->");
                    showAllServices();
                    System.out.println("Enter Number of services from following services");
                    List<Integer> sids = new ArrayList<>();
                    int n = sc.nextInt();
                    for(int i=0;i<n;i++){
                        System.out.print("Enter the service id: ");
                        sids.add(sc.nextInt());
                    }
                    service.createInvoice(cid,vid,sids);
                    break;
                case 3:
                    System.out.println("Select Customer ID from following to Generate Invoice");
                    showAllCustomers();
                    int custID = sc.nextInt();
                    service.showAllInvoices(custID);
                    break;
                case 4:
                    System.exit(0);
                    break;
                default:
                    System.out.print("Not a Valid choice");
                    break;
            }
        }
    }
}
