package at.graphes.jforum.services.domain;

import at.graphes.jforum.entities.Message;
import at.graphes.jforum.entities.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class UserDAOHibernateImpl implements UserDAO {

    static String BY_NICKNAME_QUERY = "SELECT u FROM User u WHERE u.nickname = :n";
    static String BY_MESSAGE_QUERY = "SELECT u FROM User u WHERE :p.author = u";

    @Inject
    private EntityManager s;

    @Override
    public User findByNickname(String nick) {
        return s.createQuery(BY_NICKNAME_QUERY, User.class).setParameter("n", nick).getResultStream().findFirst().orElse(null);
    }

    @Override
    public User findByMessage(Message m) {
        return s.createQuery(BY_MESSAGE_QUERY, User.class).setParameter("p", m).getResultStream().findFirst().orElse(null);
    }

    @Override
    public User findById(long id) {
        return s.find(User.class, id);
    }

    @Override
    @Transactional
    public User save(User u) {
        s.persist(u);
        s.flush();
        s.refresh(u);
        return u;
    }

}
