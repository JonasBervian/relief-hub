package relief.hub.api.controller;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import relief.hub.api.shelter.*;

@RestController
@RequestMapping("shelters")
public class ShelterController {

    @Autowired
    private ShelterRepository repository;

    @PostMapping
    @Transactional // only for methots who save data
    public void create(@RequestBody @Valid CreateShelter data) {
        repository.save(new Shelter(data));
    }

    @GetMapping
    public Page<ListShelter> list(@PageableDefault(size = 10, sort = {"name"}) Pageable pagniation){
        return repository.findAllByActiveTrue(pagniation).map(ListShelter::new);
    }

    @PutMapping
    @Transactional
    public void update(@RequestBody @Valid UpdateShelter data){
        var shelter = repository.findByIdAndActiveTrue(data.id())
                .orElseThrow(EntityNotFoundException::new);
        shelter.update(data);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void delete(@PathVariable Long id){
        var shelter = repository.findByIdAndActiveTrue(id)
                .orElseThrow(EntityNotFoundException::new);
        shelter.delete();
    }
}
