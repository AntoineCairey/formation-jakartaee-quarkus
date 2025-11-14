package fr.lbenoit.formation.blog.comment;

import java.util.List;
import java.util.Optional;

public interface CommentRepository {
  CommentEO save(CommentEO comment);

  Optional<CommentEO> findById(Integer id);

  List<CommentEO> findAllByPostId(Integer postId);

  void delete(CommentEO comment);
}
