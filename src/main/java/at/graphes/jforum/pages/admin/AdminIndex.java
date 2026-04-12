package at.graphes.jforum.pages.admin;

import at.graphes.jforum.entities.Board;
import at.graphes.jforum.entities.User;
import at.graphes.jforum.services.auth.AuthenticationService;
import at.graphes.jforum.services.domain.BoardDAO;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/admin")
public class AdminIndex {

    @Inject
    BoardDAO boardDAO;

    @Inject AuthenticationService auth;

    @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/admin/AdminIndex.html") Template AdminIndexTemplate;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response get() {
        if (!auth.isLoggedIn() || auth.getLoggedUser().getType() != User.Type.ADMINISTRATOR) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }

        List<Board> boards = boardDAO.findAll();
        return Response.ok(AdminIndexTemplate.data("boards", boards).data("auth", auth)).build();
    }
}
