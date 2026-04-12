package at.graphes.jforum.entities;


import java.io.Serializable;
import jakarta.persistence.CascadeType;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

/**
 * A reply to a topic 
 *
 */
@Entity

public class Post extends Message implements Serializable {

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn
    private Topic parent;

    public Topic getParent() {
        return parent;
    }

    public void setParent(Topic parent) {
        this.parent = parent;
    }
}
