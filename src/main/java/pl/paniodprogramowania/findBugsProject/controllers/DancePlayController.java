package pl.paniodprogramowania.findBugsProject.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.paniodprogramowania.findBugsProject.controllers.dtos.*;
import pl.paniodprogramowania.findBugsProject.mapstruct.DancePlayMapper;
import pl.paniodprogramowania.findBugsProject.mapstruct.DancerMapper;
import pl.paniodprogramowania.findBugsProject.services.DancerPlayService;
import pl.paniodprogramowania.findBugsProject.services.DancerService;

import java.util.List;
@RestController
@RequestMapping("/v1")
public class DancePlayController {

    private final DancerService dancerService;
    private final DancePlayMapper dancePlayMapper;
    private final DancerPlayService dancerPlayService;

    public DancePlayController(
            @Autowired DancerService dancerService,
            @Autowired DancePlayMapper dancePlayMapper,
            @Autowired DancerPlayService dancerPlayService
    ) {
        this.dancerService = dancerService;
        this.dancePlayMapper = dancePlayMapper;
        this.dancerPlayService = dancerPlayService;
    }

    @PostMapping(path = "/danceplays")
    public ResponseEntity<DancePlaySavedResponse> saveDancePlay(
            @Valid @RequestBody NewDancePlayRequest newDancePlayRequest
    ) {
        long id = dancerPlayService.createDancePlay(newDancePlayRequest.title(),
                newDancePlayRequest.primaballerinaId());
        return new ResponseEntity<>(
                DancePlaySavedResponse.builder()
                        .dancePlayId(id)
                        .build(),
                HttpStatus.CREATED
        );
    }

    @GetMapping(path = "/danceplays")
    public ResponseEntity<List<DancePlayResponse>> getAllDancePlays() {
        var dancers = dancerPlayService.returnAllDancePlays().stream()
                .map(dancePlayMapper::toDancePlayResponse)
                .toList();
        return new ResponseEntity<>(
                dancers,
                HttpStatus.OK
        );
    }
}
