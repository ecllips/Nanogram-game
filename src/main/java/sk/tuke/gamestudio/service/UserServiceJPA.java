package sk.tuke.gamestudio.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import sk.tuke.gamestudio.entity.User;

@Transactional
public class UserServiceJPA implements UserService {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void registerUser(User user) throws GameStudioException {
        entityManager.persist(user);
    }

    @Override
    public boolean authenticateUser(String username, String password) throws GameStudioException {
        try {
            User user = entityManager.createNamedQuery("User.authenticateUser", User.class)
                    .setParameter("username", username)
                    .setParameter("password", password)
                    .getSingleResult();
            return user != null;
        } catch (NoResultException e) {
            return false;
        }
    }

    @Override
    public User getUser(String username) throws GameStudioException {
        try {
            return entityManager.createNamedQuery("User.getUserByUsername", User.class)
                    .setParameter("username", username)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
