package fr.lbenoit.formation.blog.post;

public class PostMapper {

  public static PostDTO toDto(PostEO eo) {
    if (eo == null)
      return null;
    PostDTO dto = new PostDTO();
    dto.setId(eo.getId());
    dto.setTitre(eo.getTitre());
    dto.setContenu(eo.getContenu());
    return dto;
  }

  public static PostEO toEntity(PostDTO dto) {
    if (dto == null)
      return null;
    PostEO eo = new PostEO();
    eo.setId(dto.getId());
    eo.setTitre(dto.getTitre());
    eo.setContenu(dto.getContenu());
    return eo;
  }

  public static void updateEntityFromDto(PostEO eo, PostDTO dto) {
    if (dto.getTitre() != null)
      eo.setTitre(dto.getTitre());
    if (dto.getContenu() != null)
      eo.setContenu(dto.getContenu());
  }
}