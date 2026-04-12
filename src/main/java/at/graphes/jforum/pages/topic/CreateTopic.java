package at.graphes.jforum.pages.topic;

import at.graphes.jforum.entities.Board;
import at.graphes.jforum.entities.Topic;
import at.graphes.jforum.services.auth.AuthenticationService;
import at.graphes.jforum.services.domain.TopicDAO;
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

@Path("/topic/create")
public class CreateTopic {

    @Inject AuthenticationService auth;

    @Inject
    EntityManager em;

    @Inject
    TopicDAO topicDAO;

    @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/topic/CreateTopic.html") Template CreateTopicTemplate;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response get(@QueryParam("board") Integer boardId) {
        if (!auth.isLoggedIn()) {
            return Response.seeOther(URI.create("/login")).build();
        }
        Board board = em.find(Board.class, boardId);
        return Response.ok(CreateTopicTemplate.data("auth", auth).data("board", board)).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response post(@FormParam("boardId") Integer boardId,
                         @FormParam("title") String title,
                         @FormParam("content") String content) {
        if (!auth.isLoggedIn()) {
            return Response.seeOther(URI.create("/login")).build();
        }

        Board board = em.find(Board.class, boardId);
        Topic newTopic = new Topic();
        newTopic.setTitle(title);
        newTopic.setContent(content);
        newTopic.setBoard(board);
        newTopic.setPostDate(new Date());
        newTopic.setAuthor(auth.getLoggedUser());
        topicDAO.save(newTopic);

        return Response.seeOther(URI.create("/board/" + boardId)).build();
    }
}
