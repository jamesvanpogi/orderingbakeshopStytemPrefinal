
package adminDashboard;

import Main.Main;
import config.config;

public class manageUser {
    
    public void approveUser(){
        
        config con = new config();
        
        System.out.println("\n===============");
        System.out.println("APPROVE USER");
        System.out.println("================");
        
        System.out.print("Enter Id to Approve: ");
        int uid = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String checkQry = "SELECT * FROM tbl_user WHERE u_id = ?";
        java.util.List<java.util.Map<String, Object>> checkResult = con.fetchRecords(checkQry, uid);

        if (checkResult.isEmpty()) {
            System.out.println("Invalid ID. User not found.");
            return;
        }
        
        String sqlUpdate = "UPDATE tbl_user SET u_status = ? WHERE u_id = ?";
        con.updateRecord(sqlUpdate, "Approve", "uid");
        
    }
    
    public void addUser(){
        
        config con = new config();
        
        System.out.println("\n===============");
        System.out.println("ADD USER");
        System.out.println("================");
        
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
    
    public void editUser(){
        
        config con = new config();
        
        System.out.println("\n===============");
        System.out.println("EDIT USER");
        System.out.println("================");
        
        System.out.print("Enter Id to edit User: ");
        int uid = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String checkQry = "SELECT * FROM tbl_user WHERE u_id = ?";
        java.util.List<java.util.Map<String, Object>> checkResult = con.fetchRecords(checkQry, uid);

        if (checkResult.isEmpty()) {
            System.out.println("Invalid ID. User not found.");
            return;
        }
        
        System.out.print("Enter new Fullname: ");
        String fname = Main.inp.nextLine();
        
        System.out.print("Enter new Email: ");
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
        
        System.out.print("Enter new Contact Number: ");
        String contact = Main.inp.nextLine();
        
        String sqlUpdate = "UPDATE tbl_user SET u_fname = ?, u_email = ?, u_contact = ? WHERE u_id = ?";
        con.updateRecord(sqlUpdate, fname, email, contact, uid);
        
    }
    
    public void deleteUser(){
        
        config con = new config();
        
        System.out.println("\n===============");
        System.out.println("DELETE USER");
        System.out.println("================");
        
        System.out.print("Enter Id to Delete User: ");
        int uid = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String checkQry = "SELECT * FROM tbl_user WHERE u_id = ?";
        java.util.List<java.util.Map<String, Object>> checkResult = con.fetchRecords(checkQry, uid);

        if (checkResult.isEmpty()) {
            System.out.println("Invalid ID. User not found.");
            return;
        }
        
        String sqlDelete = "DELETE FROM tbl_user WHERE u_id = ?";
        con.deleteRecord(sqlDelete, uid);
        
    }
    
    public void viewUser(){
        
        config con = new config();
        
        String bakeQuery = "SELECT * FROM tbl_user";
        String[] bakeHeaders = {"ID", "Name", "Email", "Contact", "Role", "Status"};
        String[] bakeColumns = {"u_id", "u_fname", "u_email", "u_contact", "u_role", "u_status"};
        
        con.viewRecords(bakeQuery, bakeHeaders, bakeColumns);
    }
    
    public void manageUser(){
        
        String res;
        do{
            System.out.println("\n===============");
            System.out.println("MANAGE USER");
            System.out.println("================");


            System.out.println("1. Approve user");
            System.out.println("2. Add User");
            System.out.println("3. Edit User");
            System.out.println("4. Delete User");
            System.out.println("5. View User");
            System.out.println("6. Back");

            System.out.print("\nChoose an option: ");
            String option = Main.inp.nextLine();

            switch(option){

                case "1":
                     viewUser();
                    approveUser();
                    break;

                case "2":
                    addUser();
                    break;

                case "3":
                     viewUser();
                    editUser();
                    break;

                case "4":
                     viewUser();
                    deleteUser();
                    break;

                case "5":
                    viewUser();
                    break;

                case "6":
                    Main.adminDashboard();return;

            }
            System.out.print("\nDo you want to continue? (yes/no): ");
            res = Main.inp.nextLine();
        }while(res.equals("yes") || res.equals("1"));
        Main.adminDashboard();
    }
    
}
