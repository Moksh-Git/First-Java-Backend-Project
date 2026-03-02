package service;

import entity.Invoice;

import java.sql.SQLException;
import java.util.List;

public class BillingService {
    public CustomerService customerService = new CustomerService();
    public InvoiceService invoiceService = new InvoiceService();

    public void createInvoice(int customerId, int vehicleId, List<Integer> serviceIds) throws SQLException{
        for(int serviceId: serviceIds){
            invoiceService.addInvoice(new Invoice(0,customerId,vehicleId,serviceId));
        }
        System.out.println("Invoice Generated Successfully");
    }

    public void showAllInvoices(int id) throws SQLException{
        List<Invoice> invoices = invoiceService.getAllInvoices(id);
        for(Invoice invoice:invoices){
            System.out.println(invoice);
        }
    }
}
