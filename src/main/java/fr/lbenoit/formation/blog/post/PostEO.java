package fr.lbenoit.formation.blog.post;

import java.util.ArrayList;
import java.util.List;

import fr.lbenoit.formation.blog.comment.CommentEO;
import jakarta.persistence.*;

@Entity
@Table(name = "post")
public class PostEO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String titre;

    @Column(nullable = false)
    private String contenu;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getContenu() {
        return contenu;
    }

    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CommentEO> commentaires = new ArrayList<>();

    public List<CommentEO> getCommentaires() {
        return commentaires;
    }

    public void addCommentaire(CommentEO comment) {
        commentaires.add(comment);
        comment.setPost(this);
    }

    public void removeCommentaire(CommentEO comment) {
        commentaires.remove(comment);
        comment.setPost(null);
    }
}