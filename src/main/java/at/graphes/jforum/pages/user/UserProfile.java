package at.graphes.jforum.pages.user;

import at.graphes.jforum.entities.User;
import at.graphes.jforum.services.auth.AuthenticationService;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/user")
public class UserProfile {
    
    @Inject
    EntityManager em;

    @Inject AuthenticationService auth;

    @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/user/UserProfile.html") Template UserProfileTemplate;

    @GET
    @Path("/{id}")
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance get(@PathParam("id") Long id) {
        User user = em.find(User.class, id);
        return UserProfileTemplate.data("user", user)
                          .data("auth", auth);
    }
}
