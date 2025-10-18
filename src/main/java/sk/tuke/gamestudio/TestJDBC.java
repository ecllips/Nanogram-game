//package sk.tuke.gamestudio;
//
//import sk.tuke.gamestudio.entity.Comment;
//import sk.tuke.gamestudio.entity.Rating;
//import sk.tuke.gamestudio.entity.Score;
//import sk.tuke.gamestudio.service.*;
//
//
//import java.util.Date;
//
//public class TestJDBC {
//    public static void main(String[] args) throws Exception {
//        ScoreService Scoreservice = new ScoreServiceJDBC();
//        Scoreservice.reset();
//        Scoreservice.addScore(new Score("alina", "Nonogram", 100, new Date()));
//
//        CommentService commentService = new CommentServiceJDBC();
//        commentService.reset();
//        commentService.addComment(new Comment("alina", "Nonogram", "this game is very good"));
//
//        RatingService ratingService = new RatingServiceJDBC();
//        ratingService.reset();
//        ratingService.addRating(new Rating("alina","Nonogram", 5));
//    }
//}
