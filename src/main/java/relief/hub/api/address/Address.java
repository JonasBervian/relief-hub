package relief.hub.api.address;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Address {

    private String street;
    private String number;
    private String district;
    private String city;
    private String state;
    private String zipCode;
    private BigDecimal latitude;
    private BigDecimal longitude;

    public Address(CreateAddress data) {
        this.street = data.street();
        this.number = data.number();
        this.district = data.district();
        this.city = data.city();
        this.state = data.state();
        this.zipCode = data.zipCode();
        this.latitude = data.latitude();
        this.longitude = data.longitude();
    }
}
