package at.graphes.jforum.services.domain;

import at.graphes.jforum.entities.Board;
import at.graphes.jforum.entities.Topic;
import at.graphes.jforum.entities.User;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class TopicDAOHibernateImpl implements TopicDAO {

    @Inject
    EntityManager s;

    @Override
    public List<Topic> findByBoard(Board b) {
        return s.createQuery("SELECT t FROM Topic t WHERE t.board = :b ORDER BY t.postDate DESC", Topic.class)
                .setParameter("b", b)
                .getResultList();
    }

    @Override
    public List<Topic> findByBoard(Board b, Integer page) {
        int pageSize = 20;
        return s.createQuery("SELECT t FROM Topic t WHERE t.board = :b ORDER BY t.postDate DESC", Topic.class)
                .setParameter("b", b)
                .setFirstResult((page - 1) * pageSize)
                .setMaxResults(pageSize)
                .getResultList();
    }

    @Override
    public List<Topic> findByUser(User u) {
        return s.createQuery("SELECT t FROM Topic t WHERE t.author = :u ORDER BY t.postDate DESC", Topic.class)
                .setParameter("u", u)
                .getResultList();
    }

    @Override
    public Integer getPageCount() {
        long count = s.createQuery("SELECT COUNT(t) FROM Topic t", Long.class).getSingleResult();
        return (int) Math.ceil((double) count / 20);
    }

    @Override
    @Transactional
    public Topic save(Topic t) {
        s.persist(t);
        s.flush();
        s.refresh(t);
        return t;
    }

    @Override
    @Transactional
    public void delete(Topic t) {
        s.remove(s.contains(t) ? t : s.merge(t));
    }

    @Override
    public Topic findById(Long id) {
        return s.find(Topic.class, id);
    }
}
