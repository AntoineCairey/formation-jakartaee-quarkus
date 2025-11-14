package fr.lbenoit.formation.blog.post;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class PostService {

  @Inject
  PostRepository postRepository;

  public List<PostDTO> listAll() {
    return postRepository.findAll().stream()
        .map(PostMapper::toDto)
        .collect(Collectors.toList());
  }

  public PostDTO findById(Integer id) {
    PostEO eo = postRepository.findById(id)
        .orElseThrow(() -> new WebApplicationException("Post not found", 404));
    return PostMapper.toDto(eo);
  }

  @Transactional
  public PostDTO create(PostDTO dto) {
    PostEO eo = PostMapper.toEntity(dto);
    // ensure id null for creation
    eo.setId(null);
    PostEO saved = postRepository.save(eo);
    return PostMapper.toDto(saved);
  }

  @Transactional
  public PostDTO update(Integer id, PostDTO dto) {
    PostEO existing = postRepository.findById(id)
        .orElseThrow(() -> new WebApplicationException("Post not found", 404));

    PostMapper.updateEntityFromDto(existing, dto);
    PostEO saved = postRepository.save(existing);
    return PostMapper.toDto(saved);
  }

  @Transactional
  public void delete(Integer id) {
    PostEO existing = postRepository.findById(id)
        .orElseThrow(() -> new WebApplicationException("Post not found", 404));
    postRepository.delete(existing);
  }
}
