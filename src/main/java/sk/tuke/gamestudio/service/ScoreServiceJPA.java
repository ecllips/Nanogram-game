package sk.tuke.gamestudio.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import sk.tuke.gamestudio.entity.Score;

import java.util.List;


@Transactional
public class ScoreServiceJPA implements ScoreService {

    @PersistenceContext
    private EntityManager entityManager;


    @Override
    public void addScore(Score score) throws GameStudioException {
        // Поиск игрока с таким именем
        Score existingScore = entityManager.createQuery("SELECT s FROM Score s WHERE s.player = :player AND s.game = :game", Score.class)
                .setParameter("player", score.getPlayer())
                .setParameter("game", score.getGame())
                .setMaxResults(1)
                .getResultList()
                .stream()
                .findFirst()
                .orElse(null);

        if (existingScore != null) {
            // Обновление очков, если игрок найден
            existingScore.setPoints(score.getPoints());
            entityManager.merge(existingScore);
        } else {
            // Добавление новой записи, если игрок не найден
            entityManager.persist(score);
        }
    }


    @Override
    public List<Score> getTopScores(String game) throws GameStudioException {
        return entityManager.createNamedQuery("Score.getTopScores", Score.class)
                .setParameter("game", game).setMaxResults(10).getResultList();
    }

    @Override
    public void reset() {
        entityManager.createNamedQuery("Score.resetScores").executeUpdate();
    }
}
