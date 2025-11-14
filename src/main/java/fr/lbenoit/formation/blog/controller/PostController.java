package fr.lbenoit.formation.blog.controller;

import java.util.List;

import fr.lbenoit.formation.blog.model.Post;
import fr.lbenoit.formation.blog.persistence.PostEO;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;

@Path("/posts")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PostController {

    @Inject
    EntityManager em;

    // ----------------------------
    // GET /posts → liste complète
    // ----------------------------
    @GET
    public List<PostEO> getAll() {
        return em.createQuery("SELECT p FROM PostEO p", PostEO.class)
                .getResultList();
    }

    // ----------------------------
    // GET /posts/{id}
    // ----------------------------
    @GET
    @Path("/{id}")
    public PostEO getOne(@PathParam("id") int id) {
        return em.find(PostEO.class, id);
    }

    // ----------------------------
    // POST /posts
    // ----------------------------
    @POST
    @Transactional
    public PostEO create(PostEO post) {
        em.persist(post);
        return post;
    }

    // ----------------------------
    // PUT /posts/{id}
    // ----------------------------
    @PUT
    @Path("/{id}")
    @Transactional
    public PostEO update(@PathParam("id") int id, PostEO data) {

        PostEO existing = em.find(PostEO.class, id);

        if (existing == null) {
            throw new WebApplicationException("Post " + id + " not found", 404);
        }

        // Mise à jour des champs
        existing.setTitre(data.getTitre());
        existing.setContenu(data.getContenu());

        // Pas besoin d'appeler persist() pour une entité déjà gérée
        return existing;
    }

    // ----------------------------
    // DELETE /posts/{id}
    // ----------------------------
    @DELETE
    @Path("/{id}")
    @Transactional
    public void delete(@PathParam("id") int id) {
        PostEO existing = em.find(PostEO.class, id);

        if (existing == null) {
            throw new WebApplicationException("Post " + id + " not found", 404);
        }

        em.remove(existing);
    }
}