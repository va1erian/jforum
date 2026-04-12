package at.graphes.jforum.pages;

import at.graphes.jforum.entities.User;
import at.graphes.jforum.services.auth.AuthenticationException;
import at.graphes.jforum.services.auth.AuthenticationService;
import at.graphes.jforum.services.domain.UserDAO;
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
import jakarta.ws.rs.core.NewCookie;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import java.util.Date;

@Path("/login")
public class Login {
    
    @Inject
    AuthenticationService auth;
    
    @Inject
    UserDAO userDAO;

    @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/Login.html") Template LoginTemplate;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance get() {
        return LoginTemplate.data("auth", auth).data("error", null);
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response login(@FormParam("nickname") String nickname, @FormParam("password") String password) {
        try {
            User u = auth.authenticate(nickname, password);
            u.setLastLogDate(new Date());
            userDAO.save(u);
            
            return Response.seeOther(URI.create("/"))
                    .cookie(new NewCookie("jforum_user_id", String.valueOf(u.getId()), "/", null, null, -1, false))
                    .build();
        } catch(AuthenticationException e) {
            return Response.status(Response.Status.OK)
                    .entity(LoginTemplate.data("auth", auth).data("error", e.getMessage()))
                    .build();
        }
    }
}
