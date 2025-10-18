package sk.tuke.gamestudio.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
@Entity
@NamedQuery( name = "Comment.resetComment",
        query = "DELETE FROM Comment")
@Data
@NoArgsConstructor
public class Comment implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String player;
    private String game;
    private String comment;

    public Comment(String player, String game, String comment) {
        this.player = player;
        this.game = game;
        this.comment = comment;
    }
}
