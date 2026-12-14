package in.student.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 4,nullable = false)
    private Integer houseNumber;

    @Column(nullable = false,length = 20)
    private String street;

    @Column(length = 30,nullable = false)
    private String city;
    @Column(nullable = false,length = 30)
    private String state;

    @Column(length = 6,nullable = false)
    private Integer pinCode;

    @Column(nullable = false,length = 50)
    private String country;
}
