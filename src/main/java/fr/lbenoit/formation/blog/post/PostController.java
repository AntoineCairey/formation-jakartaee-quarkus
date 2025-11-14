package fr.lbenoit.formation.blog.post;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/posts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PostController {

    @Inject
    PostService postService;

    @GET
    public List<PostDTO> getAll() {
        return postService.listAll();
    }

    @GET
    @Path("/{id}")
    public PostDTO getOne(@PathParam("id") Integer id) {
        return postService.findById(id);
    }

    @POST
    public PostDTO create(PostDTO dto) {
        return postService.create(dto);
    }

    @PUT
    @Path("/{id}")
    public PostDTO update(@PathParam("id") Integer id, PostDTO dto) {
        return postService.update(id, dto);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Integer id) {
        postService.delete(id);
    }
}