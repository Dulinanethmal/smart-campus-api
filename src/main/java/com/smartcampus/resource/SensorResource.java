package com.smartcampus.resource;

import com.smartcampus.model.Sensor;
import com.smartcampus.model.Room;
import com.smartcampus.service.DataStore;
import com.smartcampus.exception.LinkedResourceNotFoundException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.Collection;
import java.util.stream.Collectors;

@Path("/v1/sensors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorResource {

  
    @POST
    public Response createSensor(Sensor sensor) {

       
        if (sensor.getId() == null || sensor.getId().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Sensor ID is required")
                    .build();
        }

        
        if (sensor.getRoomId() == null || sensor.getRoomId().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Room ID is required")
                    .build();
        }

       
        Room room = DataStore.rooms.get(sensor.getRoomId());

        if (room == null) {
            throw new LinkedResourceNotFoundException("Room does not exist");
        }

       
        DataStore.sensors.put(sensor.getId(), sensor);

        
        if (room.getSensorIds() == null) {
            room.setSensorIds(new java.util.ArrayList<>());
        }
        room.getSensorIds().add(sensor.getId());

        return Response.status(Response.Status.CREATED)
                .entity(sensor)
                .build();
    }

   
    @GET
    public Collection<Sensor> getSensors(@QueryParam("type") String type) {

        if (type == null || type.isEmpty()) {
            return DataStore.sensors.values();
        }

        return DataStore.sensors.values().stream()
                .filter(sensor -> sensor.getType() != null &&
                        sensor.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

  
    @Path("/{id}/readings")
    public SensorReadingResource getSensorReadingResource(@PathParam("id") String sensorId) {

        if (!DataStore.sensors.containsKey(sensorId)) {
            throw new NotFoundException("Sensor not found");
        }

        return new SensorReadingResource(sensorId);
    }

   
    @GET
@Path("/test-error")
public String testError() {
    String s = null;
    return s.length() + "";
}
}