package at.graphes.jforum.pages;

import at.graphes.jforum.entities.Board;
import at.graphes.jforum.services.auth.AuthenticationService;
import at.graphes.jforum.services.domain.BoardDAO;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/")
public class Index {

    @Inject
    BoardDAO boardDAO;

    @Inject AuthenticationService auth;

     @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/Index.html") Template IndexTemplate;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance get() {
        return IndexTemplate.data("boards", boardDAO.findAll())
                    .data("auth", auth);
    }
}
