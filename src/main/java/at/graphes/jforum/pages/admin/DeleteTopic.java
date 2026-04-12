package at.graphes.jforum.pages.admin;

import at.graphes.jforum.entities.Board;
import at.graphes.jforum.entities.Topic;
import at.graphes.jforum.entities.User;
import at.graphes.jforum.services.auth.AuthenticationService;
import at.graphes.jforum.services.domain.TopicDAO;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;
import java.net.URI;

@Path("/admin/delete-topic/{id}")
public class DeleteTopic {

    @Inject
    TopicDAO topicDAO;

    @Inject AuthenticationService auth;

    @POST
    public Response post(@PathParam("id") Long id) {
        if (!auth.isLoggedIn() || auth.getLoggedUser().getType() != User.Type.ADMINISTRATOR) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }

        Topic topic = topicDAO.findById(id);
        if (topic == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        Board board = topic.getBoard();
        Integer boardId = board.getId();

        topicDAO.delete(topic);

        return Response.seeOther(URI.create("/board/" + boardId)).build();
    }
}
