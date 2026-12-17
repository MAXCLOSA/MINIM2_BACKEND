package edu.upc.dsa.services;

import edu.upc.dsa.manager.GameManager;
import edu.upc.dsa.manager.GameManagerImpl;
import edu.upc.dsa.models.Video;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Api(value = "/media", description = "Endpoint per als videos de suport")
@Path("/media")
@Produces(MediaType.APPLICATION_JSON)
public class MediaService {
    private GameManager gm;

    public MediaService() {
        this.gm = GameManagerImpl.getInstance();
    }

    @GET
    @ApiOperation(value = "Llista de videos", notes = "Retorna els videos de suport")
    @ApiResponse(code = 200, message = "Llista de videos")
    public Response getVideos() {
        List<Video> videos = this.gm.getVideos();
        GenericEntity<List<Video>> entity = new GenericEntity<List<Video>>(videos) {
        };
        return Response.ok(entity).build();
    }
}
