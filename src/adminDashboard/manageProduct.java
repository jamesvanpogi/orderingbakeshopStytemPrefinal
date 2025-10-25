
package adminDashboard;

import Main.Main;
import config.config;

public class manageProduct {
    
    public void addProduct(){
        
        System.out.println("\n===============");
        System.out.println("ADD PRODUCT");
        System.out.println("================");
        
        System.out.print("Enter Product Name: ");
        String pname = Main.inp.nextLine();
        
        System.out.print("Enter Product Description: ");
        String desc = Main.inp.nextLine();
        
        System.out.print("Enter Product Price: ");
        float price = Main.inp.nextFloat();
        
        System.out.print("Enter Product Stock: ");
        int stock = Main.inp.nextInt();
        
        System.out.print("Enter Product Category: ");
        String cate = Main.inp.nextLine();
        Main.inp.nextLine();
        
        config con = new config();
        String sql = "INSERT INTO tbl_product (p_name, p_desc, p_price, p_stock, p_category) VALUES (?, ?, ?, ?, ?)";
        con.addRecord(sql, pname, desc, price, stock, cate);
        
    }
    
    public void editProduct(){
        
        config con = new config();
        
        System.out.println("\n===============");
        System.out.println("EDIT PRODUCT");
        System.out.println("================");
        
        System.out.print("Enter Product ID to Edit: ");
        int pid = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String checkQry = "SELECT * FROM tbl_user WHERE u_id = ?";
        java.util.List<java.util.Map<String, Object>> checkResult = con.fetchRecords(checkQry, pid);

        if (checkResult.isEmpty()) {
            System.out.println("Invalid ID. User not found.");
            return;
        }
        
        System.out.print("Enter new Product Name: ");
        String pname = Main.inp.nextLine();
        
        System.out.print("Enter new Product Description: ");
        String desc = Main.inp.nextLine();
        
        System.out.print("Enter new Product Price: ");
        float price = Main.inp.nextFloat();
        
        System.out.print("Enter new Product Stock: ");
        int stock = Main.inp.nextInt();
        
        System.out.print("Enter new Product Category: ");
        String cate = Main.inp.nextLine();
        Main.inp.nextLine();
        
        String sqlUpdate = "UPDATE tbl_product SET p_name = ?, p_desc = ?, p_price = ?, p_stock = ?, p_category = ? WHERE p_id = ?";
        con.updateRecord(sqlUpdate, pname, desc, price, stock, cate, pid);
    }
    
    public void deleteProduct(){
        
        config con = new config();
        
        System.out.println("\n===============");
        System.out.println("DELETE PRODUCT");
        System.out.println("================");
        
        System.out.print("Enter Product ID to Edit: ");
        int pid = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String checkQry = "SELECT * FROM tbl_user WHERE u_id = ?";
        java.util.List<java.util.Map<String, Object>> checkResult = con.fetchRecords(checkQry, pid);

        if (checkResult.isEmpty()) {
            System.out.println("Invalid ID. User not found.");
            return;
        }
        
        String sqlDelete = "DELETE FROM tbl_product WHERE p_id = ?";
        con.deleteRecord(sqlDelete, pid);
        
    }
    
    public void viewProduct(){
        
        config con = new config();
        
        String bakeQuery = "SELECT * FROM tbl_product";
        String[] bakeHeaders = {"PID", "Name", "Description", "Price", "Stock", "Category"};
        String[] bakecolumns = {"p_id", "p_name", "p_desc", "p_price", "p_stock", "p_category"};
        con.viewRecords(bakeQuery, bakeHeaders, bakecolumns);
    }
    
    public void manageProduct(){
        
        String res;
        do{
            System.out.println("\n===============");
            System.out.println("MANAGE PRODUCT");
            System.out.println("================");

            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. View Products");
            System.out.println("5. Back");

            System.out.print("\nChoose an option: ");
            String option = Main.inp.nextLine();

            switch(option){

                case "1":
                    addProduct();
                    break;

                case "2":
                    viewProduct();
                    editProduct();
                    break;

                case "3":
                    viewProduct();
                    deleteProduct();
                    break;

                case "4":
                    viewProduct();
                    break;

                case "5":
                    Main.adminDashboard();return;
            }
            System.out.print("\nDo you want to continue? (yes/no): ");
            res = Main.inp.nextLine();
        }while(res.equals("yes") || res.equals("1"));
        Main.adminDashboard();
    }
}
