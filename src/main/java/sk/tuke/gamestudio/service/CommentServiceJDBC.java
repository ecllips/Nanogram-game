//package sk.tuke.gamestudio.service;
//
//import sk.tuke.gamestudio.entity.Comment;
//
//import java.sql.*;
//
//public class CommentServiceJDBC implements CommentService{
//    private static final String JDBC_URL = "jdbc:postgresql://localhost/gamestudio";
//    private static final String JDBC_USER = "postgres";
//    private static final String JDBC_PASSWORD = "111";
//    private static final String CREATE_STATEMENT = "CREATE TABLE comment (player VARCHAR(255) NOT NULL, game VARCHAR(255) NOT NULL, comment VARCHAR(255) NOT NULL)";
//    private static final String INSERT_STATEMENT = "INSERT INTO comment (player, game, comment) VALUES (?, ?, ?)";
//    private static final String SELECT_STATEMENT = "SELECT player, game, comment FROM comment WHERE game = ?";
//    private static final String DELETE_STATEMENT = "DELETE FROM comment";
//
//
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
//    public void addComment(Comment comment) {
//        try (Connection connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
//             PreparedStatement statement = connection.prepareStatement(INSERT_STATEMENT);
//        ) {
//            statement.setString(1, comment.getPlayer());
//            statement.setString(2, comment.getGame());
//            statement.setString(3, comment.getComment());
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
