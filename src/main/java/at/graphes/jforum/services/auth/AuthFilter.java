package at.graphes.jforum.services.auth;

import at.graphes.jforum.entities.User;
import at.graphes.jforum.services.domain.UserDAO;
import jakarta.inject.Inject;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.core.Cookie;
import jakarta.ws.rs.ext.Provider;
import java.io.IOException;

@Provider
public class AuthFilter implements ContainerRequestFilter {

    @Inject
    AuthenticationService authService;

    @Inject
    UserDAO userDAO;

    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        Cookie cookie = requestContext.getCookies().get("jforum_user_id");
        if (cookie != null) {
            try {
                long userId = Long.parseLong(cookie.getValue());
                User user = userDAO.findById(userId);
                if (user != null) {
                    authService.setLoggedUser(user);
                }
            } catch (NumberFormatException e) {
                // Ignore invalid cookie
            }
        }
    }
}
