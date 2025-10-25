
package cashierDashboard;

import config.config;


public class cashierDashboard {
    
    public void viewCustomer(){
        
        config con = new config();
        
        System.out.println("\n=======================");
        System.out.println("   VIEW CUSTOMERS ONLY ");
        System.out.println("=======================");

        
        String sql = "SELECT u_id, u_fname, u_email, u_contact, u_status FROM tbl_user WHERE u_role = 'Customer'";

        String[] headers = {"ID", "Full Name", "Email", "Contact", "Status"};
        String[] columns = {"u_id", "u_fname", "u_email", "u_contact", "u_status"};

        con.viewRecords(sql, headers, columns);
    }
}
