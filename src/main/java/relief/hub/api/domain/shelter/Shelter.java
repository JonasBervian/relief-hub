package relief.hub.api.shelter;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import relief.hub.api.address.Address;
import relief.hub.api.infra.BusinessRuleException;

@Table(name = "shelters")
@Entity(name = "Shelter")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Shelter {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Integer peopleServed;
    private Integer capacity;
    private Boolean active;

    @Embedded
    private Address address;

    public Shelter(CreateShelter data) {
        this.name = data.name();
        this.peopleServed = data.peopleServed();
        this.capacity = data.capacity();
        this.active = data.active();
        this.address = new Address(data.address());
    }

    public void update(UpdateShelter data) {

        // Check the merged values before changing anything
        int newPeopleServed = data.peopleServed() != null ? data.peopleServed() : this.peopleServed;
        int newCapacity = data.capacity() != null ? data.capacity() : this.capacity;
        if (newPeopleServed > newCapacity)
            throw new BusinessRuleException("peopleServed must not be greater than capacity");

        if(data.name() != null)
            this.name = data.name();

        if(data.peopleServed() != null)
            this.peopleServed = data.peopleServed();

        if(data.capacity() != null)
            this.capacity = data.capacity();

        if(data.address() != null)
            this.address.update(data.address());
    }

    public void delete() {
        this.active = false;
    }
}
