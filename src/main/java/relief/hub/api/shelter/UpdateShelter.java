package relief.hub.api.shelter;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import relief.hub.api.address.UpdateAddress;

public record UpdateShelter(
        @NotNull
        Long id,
        @Size(max = 100)
        @Pattern(regexp = ".*\\S.*")
        String name,
        @PositiveOrZero
        Integer peopleServed,
        @Positive
        Integer capacity,
        @Valid
        UpdateAddress address) {
}
