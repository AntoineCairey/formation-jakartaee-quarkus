package fr.lbenoit.formation.blog.post;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class PostRepositoryImpl implements PostRepository {

  @Inject
  EntityManager em;

  @Override
  public PostEO save(PostEO post) {
    if (post.getId() == null) {
      em.persist(post);
      return post;
    } else {
      return em.merge(post);
    }
  }

  @Override
  public Optional<PostEO> findById(Integer id) {
    return Optional.ofNullable(em.find(PostEO.class, id));
  }

  @Override
  public List<PostEO> findAll() {
    TypedQuery<PostEO> q = em.createQuery("SELECT p FROM PostEO p", PostEO.class);
    return q.getResultList();
  }

  @Override
  public void delete(PostEO post) {
    if (!em.contains(post)) {
      post = em.merge(post);
    }
    em.remove(post);
  }
}