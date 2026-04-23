package com.smartcampus.resource;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.UriInfo;
import java.util.HashMap;
import java.util.Map;

@Path("/v1")
@Produces(MediaType.APPLICATION_JSON)
public class DiscoveryResource {

    @GET
    public Map<String, Object> getApiInfo(@Context UriInfo uriInfo) {

        String baseUri = uriInfo.getBaseUri().toString();

        Map<String, Object> response = new HashMap<>();

        response.put("name", "Smart Campus Sensor & Room Management API");

        Map<String, String> resources = new HashMap<>();
        resources.put("rooms", baseUri + "v1/rooms");
        resources.put("sensors", baseUri + "v1/sensors");

        response.put("resources", resources);
        response.put("adminContact", "student@westminster.ac.uk");
        response.put("version", "v1");

        return response;
    }
}