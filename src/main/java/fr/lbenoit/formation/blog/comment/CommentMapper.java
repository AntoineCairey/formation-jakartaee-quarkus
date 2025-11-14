package fr.lbenoit.formation.blog.comment;

public class CommentMapper {

  public static CommentDTO toDto(CommentEO eo) {
    if (eo == null)
      return null;
    CommentDTO dto = new CommentDTO();
    dto.setId(eo.getId());
    dto.setAuteur(eo.getAuteur());
    dto.setContenu(eo.getContenu());
    dto.setPostId(eo.getPost() != null ? eo.getPost().getId() : null);
    return dto;
  }

  public static CommentEO toEntity(CommentDTO dto) {
    if (dto == null)
      return null;
    CommentEO eo = new CommentEO();
    eo.setId(dto.getId());
    eo.setAuteur(dto.getAuteur());
    eo.setContenu(dto.getContenu());
    return eo;
  }
}
