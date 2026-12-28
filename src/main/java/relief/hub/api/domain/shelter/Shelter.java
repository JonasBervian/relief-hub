package relief.hub.api.domain.shelter;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import relief.hub.api.domain.address.Address;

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
