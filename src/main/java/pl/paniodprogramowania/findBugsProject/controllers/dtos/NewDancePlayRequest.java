package pl.paniodprogramowania.findBugsProject.controllers.dtos;

import lombok.Builder;

@Builder
public record NewDancePlayRequest(String title, Long primaballerinaId) {
}
