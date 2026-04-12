package at.graphes.jforum.pages.admin;

import at.graphes.jforum.entities.Post;
import at.graphes.jforum.entities.Topic;
import at.graphes.jforum.entities.User;
import at.graphes.jforum.services.auth.AuthenticationService;
import at.graphes.jforum.services.domain.PostDAO;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Response;
import java.net.URI;

@Path("/admin/delete-post/{id}")
public class DeletePost {

    @Inject
    PostDAO postDAO;

    @Inject AuthenticationService auth;

    @POST
    public Response post(@PathParam("id") Long id) {
        if (!auth.isLoggedIn() || auth.getLoggedUser().getType() != User.Type.ADMINISTRATOR) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }

        Post post = postDAO.find(id);
        if (post == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        Topic topic = post.getParent();
        Long topicId = topic.getId();

        postDAO.delete(post);

        return Response.seeOther(URI.create("/topic/" + topicId)).build();
    }
}
