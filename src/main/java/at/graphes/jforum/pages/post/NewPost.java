package at.graphes.jforum.pages.post;

import at.graphes.jforum.entities.Post;
import at.graphes.jforum.entities.Topic;
import at.graphes.jforum.services.auth.AuthenticationService;
import at.graphes.jforum.services.domain.PostDAO;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import java.util.Date;

@Path("/post/new")
public class NewPost {

    @Inject
    EntityManager em;

    @Inject
    PostDAO postManager;

    @Inject AuthenticationService auth;

    @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/post/NewPost.html") Template NewPostTemplate;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response get(@QueryParam("topic") Long topicId) {
        if (!auth.isLoggedIn()) {
            return Response.seeOther(URI.create("/login")).build();
        }
        Topic topic = em.find(Topic.class, topicId);
        return Response.ok(NewPostTemplate.data("auth", auth).data("topic", topic)).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response post(@FormParam("topicId") Long topicId, @FormParam("content") String content) {
        if (!auth.isLoggedIn()) {
            return Response.seeOther(URI.create("/login")).build();
        }

        Topic topic = em.find(Topic.class, topicId);
        Post p = new Post();
        p.setParent(topic);
        p.setContent(content);
        p.setAuthor(auth.getLoggedUser());
        p.setPostDate(new Date());

        postManager.save(p);

        return Response.seeOther(URI.create("/topic/" + topicId)).build();
    }
}
