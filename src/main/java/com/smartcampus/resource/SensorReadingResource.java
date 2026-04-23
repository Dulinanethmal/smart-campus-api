package com.smartcampus.resource;

import com.smartcampus.model.Sensor;
import com.smartcampus.model.SensorReading;
import com.smartcampus.service.DataStore;
import com.smartcampus.exception.SensorUnavailableException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorReadingResource {

    private String sensorId;


    public SensorReadingResource(String sensorId) {
        this.sensorId = sensorId;
    }


    @GET
    public List<SensorReading> getReadings() {
        return DataStore.readings.getOrDefault(sensorId, new ArrayList<>());
    }


@POST
public Response addReading(SensorReading reading) {

    Sensor sensor = DataStore.sensors.get(sensorId);

    if (sensor == null) {
        return Response.status(Response.Status.NOT_FOUND)
                .entity("Sensor not found")
                .build();
    }


    if (reading.getValue() < 0) {
        throw new RuntimeException("Invalid sensor reading value");
    }

    if ("MAINTENANCE".equalsIgnoreCase(sensor.getStatus())) {
        throw new SensorUnavailableException("Sensor is under maintenance");
    }

    DataStore.readings
            .computeIfAbsent(sensorId, k -> new ArrayList<>())
            .add(reading);

    sensor.setCurrentValue(reading.getValue());

    return Response.status(Response.Status.CREATED)
            .entity(reading)
            .build();
}
}