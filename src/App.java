import entity.Customer;
import service.BillingService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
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
                    System.out.print("Enter Customer ID: ");
                    int cid = sc.nextInt();
                    System.out.print("Enter Vehicle Id: ");
                    int vid = sc.nextInt();
                    System.out.print("Enter Number of services: ");
                    List<Integer> sids = new ArrayList<>();
                    int n = sc.nextInt();
                    for(int i=0;i<n;i++){
                        System.out.print("Enter the service id: ");
                        sids.add(sc.nextInt());
                    }
                    service.createInvoice(cid,vid,sids);
                    break;
                case 3:
                    service.showAllInvoices();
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
