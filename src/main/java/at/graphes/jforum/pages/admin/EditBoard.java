package at.graphes.jforum.pages.admin;

import at.graphes.jforum.entities.Board;
import at.graphes.jforum.entities.User;
import at.graphes.jforum.services.auth.AuthenticationService;
import at.graphes.jforum.services.domain.BoardDAO;
import io.quarkus.qute.Template;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;

@Path("/admin/edit-board/{id}")
public class EditBoard {

    @Inject
    BoardDAO boardDAO;

    @Inject AuthenticationService auth;

    @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/admin/EditBoard.html") Template EditBoardTemplate;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response get(@PathParam("id") Integer id) {
        if (!auth.isLoggedIn() || auth.getLoggedUser().getType() != User.Type.ADMINISTRATOR) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }
        Board board = boardDAO.findById(id);
        if (board == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(EditBoardTemplate.data("auth", auth).data("board", board)).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response post(@PathParam("id") Integer id, @FormParam("name") String name, @FormParam("description") String description) {
        if (!auth.isLoggedIn() || auth.getLoggedUser().getType() != User.Type.ADMINISTRATOR) {
            return Response.status(Response.Status.FORBIDDEN).build();
        }
        Board board = boardDAO.findById(id);
        if (board == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        board.setName(name);
        board.setDescription(description);
        boardDAO.save(board);
        return Response.seeOther(URI.create("/admin")).build();
    }
}
