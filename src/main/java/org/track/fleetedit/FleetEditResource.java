package org.track.fleetedit;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/api/fleet-edits")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FleetEditResource {
    private final EntityManager em;

    public FleetEditResource(EntityManager em) {
        this.em = em;
    }

    public record Edit(String truckId, String device, String driver) {}
    public record Value(String value) {}

    private Edit dto(FleetEdit edit) {
        return new Edit(edit.truckId, edit.device, edit.driver);
    }

    @GET
    public List<Edit> list() {
        return em.createQuery("from FleetEdit", FleetEdit.class).getResultList()
                .stream().map(this::dto).toList();
    }

    private FleetEdit getOrCreate(String id) {
        FleetEdit edit = em.find(FleetEdit.class, id);
        if (edit == null) {
            edit = new FleetEdit();
            edit.truckId = id;
            em.persist(edit);
        }
        return edit;
    }

    @PUT
    @Path("/{id}/device")
    @Transactional
    public Edit device(@PathParam("id") String id, Value value) {
        FleetEdit edit = getOrCreate(id);
        edit.device = value.value() == null ? "" : value.value();
        return dto(edit);
    }

    @PUT
    @Path("/{id}/driver")
    @Transactional
    public Edit driver(@PathParam("id") String id, Value value) {
        FleetEdit edit = getOrCreate(id);
        edit.driver = value.value() == null ? "" : value.value();
        return dto(edit);
    }
}
