package book.study1.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class MemberResponse {

    private Long id;
    private String name;
    private String gsm;

    private String address;
    private Integer postcode;
    private String city;
    private String state;
    private String country;

    private LocalDate membershipStartDate;
    private LocalDate membershipExpiryDate;

    private String profilePhotoUrl;
    private boolean subscriptionFeePaid;

}