package at.graphes.jforum.pages.board;

import at.graphes.jforum.entities.Board;
import at.graphes.jforum.services.auth.AuthenticationService;
import at.graphes.jforum.services.domain.BoardDAO;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/board")
public class BoardIndex {

    @Inject
    BoardDAO boardDAO;

    @Inject AuthenticationService auth;

    @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/board/BoardIndex.html") Template BoardIndexTemplate;

    @GET
    @Path("/{id}")
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance get(@PathParam("id") Integer id) {
        Board board = boardDAO.findById(id);
        return BoardIndexTemplate.data("b", board)
                         .data("auth", auth);
    }
}
