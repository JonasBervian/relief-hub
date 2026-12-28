package relief.hub.api.domain.shelter;

import relief.hub.api.domain.address.Address;

public record ShelterDetails(Long id, String name, Integer peopleServed, Integer capacity, Boolean active, Address address) {

    public ShelterDetails(Shelter shelter){
        this(shelter.getId(), shelter.getName(), shelter.getPeopleServed(), shelter.getCapacity(), shelter.getActive(), shelter.getAddress());
    }

}
