package Main;

public class Main {
    public static void main(String[] args) {
        // DatabaseManager sınıfından bir nesne oluşturuyoruz
        DatabaseManager db = new DatabaseManager();
        
        // Metodu çağırıyoruz (Örn: 1 numaralı üründen 2 tane düş)
        db.updateStockInDB(1, 2);
    }
}