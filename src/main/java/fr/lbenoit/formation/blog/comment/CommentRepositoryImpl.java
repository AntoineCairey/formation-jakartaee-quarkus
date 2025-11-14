package fr.lbenoit.formation.blog.comment;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class CommentRepositoryImpl implements CommentRepository {

  @Inject
  EntityManager em;

  @Override
  public CommentEO save(CommentEO comment) {
    if (comment.getId() == null) {
      em.persist(comment);
      return comment;
    } else {
      return em.merge(comment);
    }
  }

  @Override
  public Optional<CommentEO> findById(Integer id) {
    return Optional.ofNullable(em.find(CommentEO.class, id));
  }

  @Override
  public List<CommentEO> findAllByPostId(Integer postId) {
    TypedQuery<CommentEO> q = em.createQuery(
        "SELECT c FROM CommentEO c WHERE c.post.id = :postId", CommentEO.class);
    q.setParameter("postId", postId);
    return q.getResultList();
  }

  @Override
  public void delete(CommentEO comment) {
    if (!em.contains(comment))
      comment = em.merge(comment);
    em.remove(comment);
  }
}
