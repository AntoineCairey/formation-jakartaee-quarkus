package fr.lbenoit.formation.blog.comment;

import fr.lbenoit.formation.blog.post.PostEO;
import fr.lbenoit.formation.blog.post.PostRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class CommentService {

  @Inject
  CommentRepository commentRepository;

  @Inject
  PostRepository postRepository;

  public List<CommentDTO> listByPost(Integer postId) {
    return commentRepository.findAllByPostId(postId)
        .stream()
        .map(CommentMapper::toDto)
        .collect(Collectors.toList());
  }

  @Transactional
  public CommentDTO create(CommentDTO dto) {
    PostEO post = postRepository.findById(dto.getPostId())
        .orElseThrow(() -> new WebApplicationException("Post not found", 404));

    CommentEO eo = CommentMapper.toEntity(dto);
    eo.setPost(post);
    CommentEO saved = commentRepository.save(eo);
    return CommentMapper.toDto(saved);
  }

  @Transactional
  public CommentDTO update(Integer id, CommentDTO dto) {
    CommentEO existing = commentRepository.findById(id)
        .orElseThrow(() -> new WebApplicationException("Comment not found", 404));
    existing.setAuteur(dto.getAuteur());
    existing.setContenu(dto.getContenu());
    CommentEO saved = commentRepository.save(existing);
    return CommentMapper.toDto(saved);
  }

  @Transactional
  public void delete(Integer id) {
    CommentEO existing = commentRepository.findById(id)
        .orElseThrow(() -> new WebApplicationException("Comment not found", 404));
    commentRepository.delete(existing);
  }
}
