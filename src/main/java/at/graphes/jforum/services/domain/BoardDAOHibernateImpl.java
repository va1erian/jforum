package at.graphes.jforum.services.domain;

import at.graphes.jforum.entities.Board;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class BoardDAOHibernateImpl implements BoardDAO {

    static String FIND_ALL_QUERY = "SELECT b FROM Board b ORDER BY b.name";
    static String BY_NAME_QUERY  = "SELECT b FROM Board b WHERE b.name = :n";

    @Inject
    EntityManager s;


    @Override
    public List<Board> findAll() {
        return s.createQuery(FIND_ALL_QUERY, Board.class).getResultList();
    }

    @Override
    public Board findByName(String name) {
        return s.createQuery(BY_NAME_QUERY, Board.class).setParameter("n", name).getResultStream().findFirst().orElse(null);
    }

    @Override
    public Board findById(Integer id){
        return s.find(Board.class, id );
    }


    @Override
    @Transactional
    public Board save(Board b) {
       if (b.getId() != null && b.getId() != 0) {
           b = s.merge(b);
       } else {
           s.persist(b);
       }
       s.flush();
       s.refresh(b);
       return b;
    }

}
