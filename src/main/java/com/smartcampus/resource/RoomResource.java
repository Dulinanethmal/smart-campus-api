package com.smartcampus.resource;

import com.smartcampus.model.Room;
import com.smartcampus.service.DataStore;
import com.smartcampus.exception.RoomNotEmptyException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Collection;

@Path("/v1/rooms")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RoomResource {

    
    @GET
    public Collection<Room> getAllRooms() {
        return DataStore.rooms.values();
    }


    @POST
public Response createRoom(Room room) {

    if (room.getId() == null || room.getId().isEmpty()) {
        return Response.status(Response.Status.BAD_REQUEST)
                .entity("Room ID is required")
                .build();
    }

    if (room.getSensorIds() == null) {
        room.setSensorIds(new java.util.ArrayList<>());
    }

    DataStore.rooms.put(room.getId(), room);

    return Response.status(Response.Status.CREATED)
            .entity(room)
            .build();
}

  
    @GET
    @Path("/{id}")
    public Response getRoom(@PathParam("id") String id) {

        Room room = DataStore.rooms.get(id);

        if (room == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Room not found")
                    .build();
        }

        return Response.ok(room).build();
    }

  
    @DELETE
    @Path("/{id}")
    public Response deleteRoom(@PathParam("id") String id) {

        Room room = DataStore.rooms.get(id);

        if (room == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Room not found")
                    .build();
        }

        if (room.getSensorIds() != null && !room.getSensorIds().isEmpty()) {
            throw new RoomNotEmptyException("Room still contains sensors");
        }

        DataStore.rooms.remove(id);

        return Response.ok("Room deleted successfully").build();
    }
}