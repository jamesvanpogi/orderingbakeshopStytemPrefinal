
package mainDashboard;

import config.config;
import Main.Main;

public class mainDashboard {
    
    public void register(){
        
        config con = new config();
        
        System.out.println("\n===========");
        System.out.println("-REGISTER-");
        System.out.println("==========");
        
        System.out.print("Enter Fullname: ");
        String fname = Main.inp.nextLine();
        
        System.out.print("Enter Email: ");
        String email = Main.inp.nextLine();
        
        while(true){
            String qry = "SELECT * FROM tbl_user WHERE u_email = ?";
            java.util.List<java.util.Map<String, Object>> result = con.fetchRecords(qry, email);

            if (result.isEmpty()) {
                break;
            } else {
                System.out.print("Email already exists, Enter other Email: ");
                email = Main.inp.nextLine();
            }
        }
        
        System.out.print("Enter Contact Number: ");
        String contact = Main.inp.nextLine();
        
        System.out.print("Create Password: ");
        String pass = Main.inp.nextLine();
        
        System.out.print("Choose role (1. Admin, 2. Cashier, 3. Customer): ");
        int crole = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String role = "";
        if(crole == 1){
            role = "Admin";
        }else if(crole == 2){
            role = "Cashier";
        }else{
            role = "Customer";
        }
        
        String hash = con.hashPassword(pass);
        
        String sql = "INSERT INTO tbl_user (u_fname, u_email, u_contact, u_password, u_role, u_status) VALUES (?, ?, ?, ?, ?, ?)";
        con.addRecord(sql, fname, email, contact, hash, role, "Pending");
    }
    
    public void login(){
       
       config con = new config();
       
        System.out.println("\n===============");
        System.out.println("-LOGIN-");
        System.out.println("==============");
        
        System.out.print("Enter Email: ");
        String email = Main.inp.nextLine();
        
        System.out.print("Enter Password: ");
        String pass = Main.inp.nextLine();
        
        String role = con.login(email, pass);
        
        if(role != null){
            if(role.equalsIgnoreCase("Admin")){
                Main.adminDashboard();
            }else if(role.equalsIgnoreCase("Cashier")){
                Main.cashierDashboard();
            }else{
                System.out.println("costumer");
            }
        }
        
   }
}
