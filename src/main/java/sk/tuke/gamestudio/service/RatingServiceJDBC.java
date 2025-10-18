//package sk.tuke.gamestudio.service;
//
//import sk.tuke.gamestudio.entity.Rating;
//
//import java.sql.*;
//
//public class RatingServiceJDBC implements RatingService{
//    private static final String JDBC_URL = "jdbc:postgresql://localhost/gamestudio";
//    private static final String JDBC_USER = "postgres";
//    private static final String JDBC_PASSWORD = "111";
//    private static final String CREATE_STATEMENT = "CREATE TABLE rating (player VARCHAR(255) NOT NULL, game VARCHAR(255) NOT NULL, rating INTEGER NOT NULL)";
//    private static final String INSERT_STATEMENT = "INSERT INTO rating (player, game, rating) VALUES (?, ?, ?)";
//    private static final String SELECT_STATEMENT = "SELECT player, game, rating FROM comment WHERE game = ?";
//    private static final String DELETE_STATEMENT = "DELETE FROM rating";
//
//    @Override
//    public void createTable() {
//        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
//             Statement statement = connection.createStatement()) {
//            statement.executeUpdate(CREATE_STATEMENT);
//        } catch (SQLException e) {
//            throw new GameStudioException("Error creating table", e);
//        }
//    }
//
//    @Override
//    public void addRating(Rating rating) {
//        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
//             PreparedStatement statement = connection.prepareStatement(INSERT_STATEMENT);
//        ) {
//            statement.setString(1, rating.getPlayer());
//            statement.setString(2, rating.getGame());
//            statement.setInt(3, rating.getRating());
//            statement.executeUpdate();
//        } catch (SQLException e) {
//            throw new GameStudioException(e);
//        }
//    }
//
//    @Override
//    public void reset() {
//        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
//             Statement statement = connection.createStatement();
//        ) {
//            statement.executeUpdate(DELETE_STATEMENT);
//        } catch (SQLException e) {
//            throw new GameStudioException(e);
//        }
//    }
//}
