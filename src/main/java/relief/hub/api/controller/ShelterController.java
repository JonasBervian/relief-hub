package relief.hub.api.controller;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import relief.hub.api.shelter.CreateShelter;
import relief.hub.api.shelter.Shelter;
import relief.hub.api.shelter.ShelterRepository;

@RestController
@RequestMapping("shelters")
public class ShelterController {

    @Autowired
    private ShelterRepository repository;

    @PostMapping
    @Transactional
    public void create(@RequestBody @Valid CreateShelter data) {
        repository.save(new Shelter(data));
    }
}
