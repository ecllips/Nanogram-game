package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.User;

public interface UserService {
    void registerUser(User user) throws GameStudioException;
    boolean authenticateUser(String username, String password) throws GameStudioException;
    User getUser(String username) throws GameStudioException;
}
