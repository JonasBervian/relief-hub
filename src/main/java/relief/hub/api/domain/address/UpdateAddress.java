package relief.hub.api.domain.address;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

// Same rules as CreateAddress, but every field is optional: only what is sent gets updated.
// @Pattern(".*\\S.*") blocks blank values while still allowing null (field not sent).
public record UpdateAddress(
        @Size(max = 100)
        @Pattern(regexp = ".*\\S.*")
        String street,
        @Size(max = 20)
        String number,
        @Size(max = 100)
        @Pattern(regexp = ".*\\S.*")
        String district,
        @Size(max = 100)
        @Pattern(regexp = ".*\\S.*")
        String city,
        @Pattern(regexp = "[A-Z]{2}")
        String state,
        @Pattern(regexp = "\\d{5}-?\\d{3}")
        String zipCode,
        @DecimalMin("-90") @DecimalMax("90")
        BigDecimal latitude,
        @DecimalMin("-180") @DecimalMax("180")
        BigDecimal longitude) {
}
