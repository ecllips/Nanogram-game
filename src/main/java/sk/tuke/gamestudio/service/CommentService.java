package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Comment;

public interface CommentService {
    void addComment(Comment comment);
    void reset();
}
