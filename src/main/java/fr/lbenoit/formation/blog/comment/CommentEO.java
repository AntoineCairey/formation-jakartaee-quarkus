package fr.lbenoit.formation.blog.comment;

import fr.lbenoit.formation.blog.post.PostEO;
import jakarta.persistence.*;

@Entity
@Table(name = "commentaire")
public class CommentEO {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Column(nullable = false)
  private String auteur;

  @Column(nullable = false)
  private String contenu;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "post_id", nullable = false)
  private PostEO post;

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getAuteur() {
    return auteur;
  }

  public void setAuteur(String auteur) {
    this.auteur = auteur;
  }

  public String getContenu() {
    return contenu;
  }

  public void setContenu(String contenu) {
    this.contenu = contenu;
  }

  public PostEO getPost() {
    return post;
  }

  public void setPost(PostEO post) {
    this.post = post;
  }
}