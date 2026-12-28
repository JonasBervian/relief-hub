package relief.hub.api.domain.shelter;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import relief.hub.api.domain.address.CreateAddress;

public record CreateShelter(
        @NotBlank
        @Size(max = 100)
        String name,
        @PositiveOrZero
        Integer peopleServed,
        @NotNull
        @Positive
        Integer capacity,
        Boolean active,
        // @Valid makes the validation cascade into CreateAddress too
        @NotNull @Valid CreateAddress address) {

    public CreateShelter {
        if (peopleServed == null) {
            peopleServed = 0;
        }
        if (active == null) {
            active = true;
        }
    }

    @AssertTrue(message = "peopleServed must not be greater than capacity")
    public boolean isPeopleServedWithinCapacity() {
        return capacity == null || peopleServed <= capacity;
    }
}
