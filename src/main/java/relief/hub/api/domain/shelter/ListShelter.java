package relief.hub.api.domain.shelter;

public record ListShelter(Long id, String name, Integer peopleServed) {

    public ListShelter(Shelter shelter){
        this(shelter.getId(), shelter.getName(), shelter.getPeopleServed());
    }

}
