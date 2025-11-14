package fr.lbenoit.formation.blog.comment;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/posts/{postId}/comments")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CommentController {

  @Inject
  CommentService commentService;

  @GET
  public List<CommentDTO> getAll(@PathParam("postId") Integer postId) {
    return commentService.listByPost(postId);
  }

  @POST
  public CommentDTO create(@PathParam("postId") Integer postId, CommentDTO dto) {
    dto.setPostId(postId);
    return commentService.create(dto);
  }

  @PUT
  @Path("/{commentId}")
  public CommentDTO update(@PathParam("commentId") Integer commentId, CommentDTO dto) {
    return commentService.update(commentId, dto);
  }

  @DELETE
  @Path("/{commentId}")
  public void delete(@PathParam("commentId") Integer commentId) {
    commentService.delete(commentId);
  }
}
