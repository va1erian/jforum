package at.graphes.jforum.pages.admin;

import at.graphes.jforum.entities.Board;
import at.graphes.jforum.entities.User;
import at.graphes.jforum.services.auth.AuthenticationService;
import at.graphes.jforum.services.domain.BoardDAO;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;

@Path("/admin/create-board")
public class CreateBoard {

    @Inject
    BoardDAO boardDAO;

    @Inject AuthenticationService auth;

    @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/admin/CreateBoard.html") Template CreateBoardTemplate;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response get() {
        if (!auth.isLoggedIn() || auth.getLoggedUser().getType() != User.Type.ADMINISTRATOR) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }
        return Response.ok(CreateBoardTemplate.data("auth", auth)).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response post(@FormParam("name") String name, @FormParam("description") String description) {
        if (!auth.isLoggedIn() || auth.getLoggedUser().getType() != User.Type.ADMINISTRATOR) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }
        Board board = new Board();
        board.setName(name);
        board.setDescription(description);
        boardDAO.save(board);
        return Response.seeOther(URI.create("/")).build();
    }
}
