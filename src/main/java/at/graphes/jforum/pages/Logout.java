package at.graphes.jforum.pages;

import at.graphes.jforum.services.auth.AuthenticationService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.NewCookie;
import jakarta.ws.rs.core.Response;
import java.net.URI;

@Path("/logout")
public class Logout {
    
    @Inject AuthenticationService auth;

    @GET
    public Response logout() {
        return Response.seeOther(URI.create("/"))
                .cookie(new NewCookie("jforum_user_id", "", "/", null, null, 0, false))
                .build();
    }
}
