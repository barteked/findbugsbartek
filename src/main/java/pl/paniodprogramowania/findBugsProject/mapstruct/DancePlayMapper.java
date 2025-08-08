package pl.paniodprogramowania.findBugsProject.mapstruct;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.springframework.stereotype.Component;
import pl.paniodprogramowania.findBugsProject.controllers.dtos.DancePlayResponse;
import pl.paniodprogramowania.findBugsProject.controllers.dtos.DancerResponse;
import pl.paniodprogramowania.findBugsProject.model.DancePlay;
import pl.paniodprogramowania.findBugsProject.model.Dancer;

@Component
@Mapper(componentModel = "spring")
public interface DancePlayMapper {
    @Mappings(
            {
                    @Mapping(source = "id", target = "id"),
                    @Mapping(source = "title", target = "title"),
                    @Mapping(source = "primaballerina", target = "primaballerina")
            })
    DancePlayResponse toDancePlayResponse(DancePlay dancePlay);
}
