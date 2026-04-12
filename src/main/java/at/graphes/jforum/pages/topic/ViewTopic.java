package at.graphes.jforum.pages.topic;

import at.graphes.jforum.entities.Topic;
import at.graphes.jforum.services.auth.AuthenticationService;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;

@Path("/topic")
public class ViewTopic {
    
    @Inject
    EntityManager em;

    @Inject AuthenticationService auth;

    @Inject @io.quarkus.qute.Location("at/graphes/jforum/pages/topic/ViewTopic.html") Template ViewTopicTemplate;

    @GET
    @Path("/{id}")
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance get(@PathParam("id") Long id) {
        Topic topic = em.find(Topic.class, id);
        return ViewTopicTemplate.data("topic", topic)
                        .data("auth", auth);
    }
}
