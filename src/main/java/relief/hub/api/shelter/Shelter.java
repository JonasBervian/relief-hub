package relief.hub.api.shelter;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import relief.hub.api.address.Address;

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
}
