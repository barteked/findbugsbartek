package pl.paniodprogramowania.findBugsProject.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pl.paniodprogramowania.findBugsProject.entities.DancePlayEntity;
import pl.paniodprogramowania.findBugsProject.entities.DancerEntity;
import pl.paniodprogramowania.findBugsProject.model.DancePlay;
import pl.paniodprogramowania.findBugsProject.model.Dancer;
import pl.paniodprogramowania.findBugsProject.repositories.DancePlayRepository;
import pl.paniodprogramowania.findBugsProject.repositories.DancersRepository;

import java.util.ArrayList;
import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@Slf4j
public class DancerPlayService {

    private final DancePlayRepository dancePlayRepository;
    private final DancersRepository dancersRepository;

    public DancerPlayService(@Autowired DancePlayRepository dancePlayRepository,
                             @Autowired DancersRepository dancersRepository) {
        this.dancePlayRepository = dancePlayRepository;
        this.dancersRepository = dancersRepository;
    }

    public Long createDancePlay(String title, Long primaballerinaId) {
        DancerEntity primaballerina = dancersRepository.findById(primaballerinaId)
                .orElseThrow(() -> new IllegalArgumentException("Dancer not found with id: " + primaballerinaId));

        DancePlayEntity dancePlay = DancePlayEntity.builder()
                .title(title)
                .primaballerina(primaballerina)
                .build();

        log.info("Saving new dance play...");

        return dancePlayRepository.save(dancePlay).getDancePlayId();
    }

    public List<DancePlay> returnAllDancePlays() {
        List<DancePlay> dancePlays = new ArrayList<>();
        List<DancePlayEntity> dancePlayEntityList = dancePlayRepository.findAll();
        for (int i = 0; i < dancePlayEntityList.size(); i++) {
            if (dancePlayEntityList.get(i).getPrimaballerina() != null) {
                var ballerina = dancePlayEntityList.get(i).getPrimaballerina();
                Dancer mappedBallerina = Dancer.builder()
                        .id(ballerina.getDancerId())
                        .firstName(ballerina.getFirstName())
                        .lastName(ballerina.getLastName())
                        .build();

                var dancePlayEntity = dancePlayEntityList.get(i);
                var spectacle = DancePlay.builder()
                        .id(dancePlayEntity.getDancePlayId())
                        .title(dancePlayEntity.getTitle())
                        .primaballerina(mappedBallerina)
                        .build();

                dancePlays.add(spectacle);
            }
        }

        return dancePlays;
    }

    public List<DancePlay> returnDancePlaysForDancer(Long dancerId) {
        DancerEntity dancer = dancersRepository.findById(dancerId)
                .orElseThrow(() -> new IllegalArgumentException("Dancer not found with id: " + dancerId));

        List<DancePlay> dancePlays = new ArrayList<>();
        List<DancePlayEntity> dancePlayEntityList = dancer.getDancePlays();

        for (int i = 0; i < dancePlayEntityList.size(); i++) {
            var dancePlayEntity = dancePlayEntityList.get(i);
            if (dancePlayEntity.getPrimaballerina() != null) {
                var ballerina = dancePlayEntity.getPrimaballerina();
                Dancer mappedBallerina = Dancer.builder()
                        .id(ballerina.getDancerId())
                        .firstName(ballerina.getFirstName())
                        .lastName(ballerina.getLastName())
                        .build();

                var spectacle = DancePlay.builder()
                        .id(dancePlayEntity.getDancePlayId())
                        .title(dancePlayEntity.getTitle())
                        .primaballerina(mappedBallerina)
                        .build();

                dancePlays.add(spectacle);
            }
        }

        return dancePlays;
    }
}