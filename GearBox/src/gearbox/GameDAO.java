package gearbox;
import java.sql.*;
import java.util.*;

public class GameDAO {
    public static List<Game> getAllGames() {
        List<Game> games = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, name, price, image_path FROM games")) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("name");
                double price = rs.getDouble("price");
                String imagePath = rs.getString("image_path");

                games.add(new Game(id, title, "Genre", "Platform", price, "Description", 10));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return games;
    }
}
