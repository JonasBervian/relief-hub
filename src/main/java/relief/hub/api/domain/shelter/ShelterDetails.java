package relief.hub.api.shelter;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import relief.hub.api.address.Address;
import relief.hub.api.address.UpdateAddress;

public record ShelterDetails(Long id, String name, Integer peopleServed, Integer capacity, Boolean active, Address address) {

    public ShelterDetails(Shelter shelter){
        this(shelter.getId(), shelter.getName(), shelter.getPeopleServed(), shelter.getCapacity(), shelter.getActive(), shelter.getAddress());
    }

}
