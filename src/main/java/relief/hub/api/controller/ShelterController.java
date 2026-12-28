package relief.hub.api.controller;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import relief.hub.api.domain.shelter.*;

@RestController
@RequestMapping("shelters")
public class ShelterController {

    @Autowired
    private ShelterRepository repository;

    @PostMapping
    @Transactional // only for methots who save data
    public ResponseEntity create(@RequestBody @Valid CreateShelter data, UriComponentsBuilder uriBuilder) {

        var shelter = new Shelter(data);
        repository.save(shelter);

        var uri = uriBuilder.path("/shelters/{id}").buildAndExpand(shelter.getId()).toUri();

        return ResponseEntity.created(uri).body(new ShelterDetails(shelter));
    }

    @GetMapping
    public ResponseEntity<Page<ListShelter>> list(@PageableDefault(size = 10, sort = {"name"}) Pageable pagniation){

        var page = repository.findAllByActiveTrue(pagniation).map(ListShelter::new);
        return ResponseEntity.ok(page);
    }

    @PutMapping
    @Transactional
    public ResponseEntity update(@RequestBody @Valid UpdateShelter data){

        var shelter = repository.findByIdAndActiveTrue(data.id())
                .orElseThrow(EntityNotFoundException::new);
        shelter.update(data);

        return ResponseEntity.ok(new ShelterDetails(shelter));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity delete(@PathVariable Long id){
        var shelter = repository.findByIdAndActiveTrue(id)
                .orElseThrow(EntityNotFoundException::new);
        shelter.delete();

        return ResponseEntity.noContent().build();
    }


    @GetMapping("/{id}")
    public ResponseEntity details(@PathVariable Long id){

        var shelter = repository.getReferenceById(id);
        return ResponseEntity.ok(new ShelterDetails(shelter));
    }
}
