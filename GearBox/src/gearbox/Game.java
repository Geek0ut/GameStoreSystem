package gearbox;

    public class Game {
    private final int gameId;
    private final String title;
    private final String genre;
    private final String imagePath;
    private final double price;
    private final String releaseDate;
    private final int downloads;

    // Constructor matching your MySQL "games" table
    public Game(int gameId, String title, String genre, String imagePath, double price, String releaseDate, int downloads) {
        this.gameId = gameId;
        this.title = title;
        this.genre = genre;
        this.imagePath = imagePath;
        this.price = price;
        this.releaseDate = releaseDate;
        this.downloads = downloads;
    }

    // Getters
    public int getGameId() {
        return gameId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getImagePath() {
        return imagePath;
    }

    public double getPrice() {
        return price;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public int getDownloads() {
        return downloads;
    }

    // Optional: for debugging or easy printing
    @Override
    public String toString() {
        return title + " ($" + price + ")";
    }
}
