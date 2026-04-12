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
import java.util.Base64;
import java.util.Date;

@Path("/register")
public class Register {
    
    @Inject
    UserDAO userDAO;
    
    @Inject AuthenticationService auth;

    @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/Register.html") Template RegisterTemplate;

    @GET
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance get() {
        return RegisterTemplate.data("auth", auth).data("error", null);
    }

    @POST
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response register(@FormParam("nickname") String nickname,
                             @FormParam("email") String email,
                             @FormParam("password") String password,
                             @FormParam("passwordConfirmation") String passwordConfirmation) {

        if(!password.equals(passwordConfirmation)) {
             return Response.status(Response.Status.OK)
                    .entity(RegisterTemplate.data("auth", auth).data("error", "Password and confirmation do not match."))
                    .build();
        }
        
        User u = new User();
        u.setNickname(nickname);
        u.setEmail(email);
        u.setRegDate(new Date());
        u.setType(User.Type.USER);
        
        try {
            u.setPassHash(Base64.getEncoder().encodeToString(auth.computeHash(password)));
            userDAO.save(u);

            return Response.seeOther(URI.create("/"))
                    .cookie(new NewCookie("jforum_user_id", String.valueOf(u.getId()), "/", null, null, -1, false))
                    .build();
        } catch(Exception e) {
            return Response.status(Response.Status.OK)
                    .entity(RegisterTemplate.data("auth", auth).data("error", e.getMessage()))
                    .build();
        }
    }
}
