package fr.lbenoit.formation.blog.post;

import java.util.List;
import java.util.Optional;

public interface PostRepository {
  PostEO save(PostEO post);

  Optional<PostEO> findById(Integer id);

  List<PostEO> findAll();

  void delete(PostEO post);
}
