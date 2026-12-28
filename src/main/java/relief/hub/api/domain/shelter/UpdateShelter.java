package relief.hub.api.domain.shelter;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import relief.hub.api.domain.address.UpdateAddress;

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
