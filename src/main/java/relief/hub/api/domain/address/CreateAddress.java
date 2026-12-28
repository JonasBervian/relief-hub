package relief.hub.api.domain.address;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateAddress(
        @NotBlank
        @Size(max=100)
        String street,
        @Size(max=20)
        String number,
        @NotBlank
        @Size(max=100)
        String district,
        @NotBlank
        @Size(max=100)
        String city,
        @NotBlank
        @Pattern(regexp = "[A-Z]{2}")
        String state,
        @NotBlank
        @Pattern(regexp = "\\d{5}-?\\d{3}")
        String zipCode,
        @DecimalMin("-90") @DecimalMax("90")
        BigDecimal latitude,
        @DecimalMin("-180") @DecimalMax("180")
        BigDecimal longitude) {
}