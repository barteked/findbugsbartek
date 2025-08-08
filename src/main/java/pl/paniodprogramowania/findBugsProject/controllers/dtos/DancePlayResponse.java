package pl.paniodprogramowania.findBugsProject.controllers.dtos;

import lombok.Builder;
import pl.paniodprogramowania.findBugsProject.model.Dancer;

@Builder
public record DancePlayResponse(long id, String title, DancerResponse primaballerina) {

}
