package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Comment;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Transactional
public class CommentServiceJPA implements CommentService{
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void addComment(Comment comment) {
        entityManager.persist(comment);
    }

    @Override
    public void reset() {
        entityManager.createNamedQuery("Comment.resetComment").executeUpdate();
    }
}
