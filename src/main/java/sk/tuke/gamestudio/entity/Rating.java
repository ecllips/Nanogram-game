package sk.tuke.gamestudio.entity;

import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQuery;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@NamedQuery( name = "Rating.resetRating",
        query = "DELETE FROM Rating")
@Data
@NoArgsConstructor
public class Rating implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String player;
    private String game;
    private int rating;

    public Rating(String player, String game, int rating) {
        this.player = player;
        this.game = game;
        this.rating = rating;
    }
}
