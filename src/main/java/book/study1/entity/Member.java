package book.study1.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    @Embedded
    @NotNull
    private Address address;

    @NotBlank
    @Column(nullable = false)
    private String gsm;

    @NotNull
    @Column(nullable = false)
    private LocalDate membershipStartDate;

    @NotNull
    @Column(nullable = false)
    @Future(message = "Expiry date must be in the future") // optional, extra safety
    private LocalDate membershipExpiryDate;

    private String profilePhotoUrl;

    @Column(nullable = false)
    private boolean subscriptionFeePaid;
}