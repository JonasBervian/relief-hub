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

    public void update(UpdateAddress data) {

        if(data.street() != null)
            this.street = data.street();

        if(data.number() != null)
            this.number = data.number();

        if(data.district() != null)
            this.district = data.district();

        if(data.city() != null)
            this.city = data.city();

        if(data.state() != null)
            this.state = data.state();

        if(data.zipCode() != null)
            this.zipCode = data.zipCode();

        if(data.latitude() != null)
            this.latitude = data.latitude();

        if(data.longitude() != null)
            this.longitude = data.longitude();
    }
}
