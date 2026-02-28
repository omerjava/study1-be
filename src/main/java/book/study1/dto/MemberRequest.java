package book.study1.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class MemberRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "GSM is required")
    @Pattern(regexp = "^[0-9+\\- ]{6,20}$", message = "Invalid phone number")
    private String gsm;

    @NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "Postcode is required")
    @Min(value = 1000, message = "Invalid postcode")
    @Max(value = 99999, message = "Invalid postcode")
    private Integer postcode;

    @NotBlank(message = "City is required")
    private String city;

    private String state;

    @NotBlank(message = "Country is required")
    private String country;

    @NotNull(message = "Membership start date is required")
    private LocalDate membershipStartDate;

    @NotNull(message = "Membership expiry date is required")
    @Future(message = "Membership expiry date must be in the future")
    private LocalDate membershipExpiryDate;

    @Size(max = 500, message = "Photo URL too long")
    private String profilePhotoUrl;

    private boolean subscriptionFeePaid;

}