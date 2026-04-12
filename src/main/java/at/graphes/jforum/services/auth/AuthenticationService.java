package at.graphes.jforum.services.auth;

import at.graphes.jforum.entities.User;
import at.graphes.jforum.services.domain.UserDAO;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import java.io.Serializable;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

@RequestScoped
public class AuthenticationService implements Serializable {

    static final byte[] salt = new byte[] { 11, 22, 33};

    private User loggedUser;

    @Inject
    UserDAO userDAO;

    public User authenticate(String nick, String pass) throws AuthenticationException {
        User u = userDAO.findByNickname(nick);
        if(u == null) {
            throw new AuthenticationException("Unknown user");
        }

        String passHash = Base64.getEncoder().encodeToString(computeHash(pass));
        if(!u.getPassHash().equals(passHash)) {
            throw new AuthenticationException("Incorrect password.");
        }

        return u;
    }

    public byte[] computeHash(String pass) throws AuthenticationException {
        char[] chars = pass.toCharArray();
        byte[] secret = null;
        PBEKeySpec keyspec = new PBEKeySpec(chars, salt, 500, 256);
        SecretKeyFactory factory;
        try {
            factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1");
            secret = factory.generateSecret(keyspec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException ex) {
            throw new AuthenticationException("An error occured during the authentication process " + ex.getMessage());
        }

         return secret;
    }

    public void setLoggedUser(User user) {
        this.loggedUser = user;
    }

    public User getLoggedUser() {
        return loggedUser;
    }

    public boolean isLoggedIn() {
        return loggedUser != null;
    }
}
