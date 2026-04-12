package at.graphes.jforum.services.domain;

import at.graphes.jforum.entities.Post;
import at.graphes.jforum.entities.Topic;
import at.graphes.jforum.entities.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class PostDAOHibernateImpl implements PostDAO {


    static String BY_TOPIC_QUERY = "SELECT p FROM Post p WHERE p.parent = :t ORDER BY p.postDate";
    static String BY_USER_QUERY  = "SELECT p FROM Post p WHERE p.author = :u ORDER BY p.postDate";

    @Inject
    private EntityManager s;


    @Override
    public Post find(long id) {
        return s.find(Post.class, id);
    }

    @Override
    public List<Post> findByTopic(Topic t) {
        return s.createQuery(BY_TOPIC_QUERY, Post.class).setParameter("t", t).getResultList();
    }

    @Override
    public List<Post> findByUser(User u) {
        return s.createQuery(BY_USER_QUERY, Post.class).setParameter("u", u).getResultList();
    }

    @Override
    @Transactional
    public Post save(Post p) {
        s.persist(p);
        s.flush();
        s.refresh(p);
        return p;
    }

    @Override
    @Transactional
    public void delete(Post p) {
        s.remove(s.contains(p) ? p : s.merge(p));
    }

}
