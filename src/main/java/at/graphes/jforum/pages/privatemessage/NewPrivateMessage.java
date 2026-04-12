package at.graphes.jforum.pages.privatemessage;

import at.graphes.jforum.entities.PrivateMessage;
import at.graphes.jforum.entities.User;
import at.graphes.jforum.services.auth.AuthenticationService;
import at.graphes.jforum.services.domain.UserDAO;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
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

@Path("/privatemessage/new")
public class NewPrivateMessage {
    
    @Inject
    EntityManager em;

    @Inject AuthenticationService auth;
    
    @Inject
    UserDAO userDAO;
    
    @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/privatemessage/NewPrivateMessage.html") Template NewPrivateMessageTemplate;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public Response get(@QueryParam("recipient") Long recipientId) {
        if (!auth.isLoggedIn()) {
            return Response.seeOther(URI.create("/login")).build();
        }
        User recipient = recipientId != null ? em.find(User.class, recipientId) : null;
        return Response.ok(NewPrivateMessageTemplate.data("auth", auth).data("recipient", recipient)).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    @Transactional
    public Response post(@FormParam("recipientNickname") String recipientNickname,
                         @FormParam("title") String title,
                         @FormParam("content") String content) {
        if (!auth.isLoggedIn()) {
            return Response.seeOther(URI.create("/login")).build();
        }

        User recipient = userDAO.findByNickname(recipientNickname);
        if (recipient == null) {
             return Response.status(Response.Status.OK)
                    .entity(NewPrivateMessageTemplate.data("auth", auth).data("error", "User not found"))
                    .build();
        }

        PrivateMessage pm = new PrivateMessage();
        pm.setTitle(title);
        pm.setContent(content);
        pm.setPostDate(new Date());
        pm.setAuthor(auth.getLoggedUser());
        pm.setRecipient(recipient);
        
        recipient.getPrivateMessages().add(pm);
        userDAO.save(recipient);

        return Response.seeOther(URI.create("/privatemessage")).build();
    }
}
