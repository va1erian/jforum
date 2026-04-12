package at.graphes.jforum.pages.privatemessage;

import at.graphes.jforum.services.auth.AuthenticationService;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;

@Path("/privatemessage")
public class PrivateMessageIndex {
    
    @Inject AuthenticationService auth;
    
    @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/privatemessage/PrivateMessageIndex.html") Template PrivateMessageIndexTemplate;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response get() {
        if (!auth.isLoggedIn()) {
            return Response.seeOther(URI.create("/login")).build();
        }
        return Response.ok(PrivateMessageIndexTemplate.data("auth", auth)
                                              .data("messages", auth.getLoggedUser().getPrivateMessages()))
                       .build();
    }
}
