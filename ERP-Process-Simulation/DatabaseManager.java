package Main;

import java.sql.*; 

public class DatabaseManager {
        String url = "jdbc:mysql://localhost:3306/erp_system"; 
    String user = "root";
    String pass = "1FurkaN256N."; 
    public void updateStockInDB(int productId, int quantity) {
        try {
            Connection conn = DriverManager.getConnection(url, user, pass);
            
            String query = "UPDATE products SET stock = stock - ? WHERE id = ?";
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, quantity);
            pstmt.setInt(2, productId);
            
            pstmt.executeUpdate();
            System.out.println("SQL: Veritabanı başarıyla güncellendi!");
            
            conn.close();
        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
    }
}