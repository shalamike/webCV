package org.example.model.entities;



import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jdk.jfr.DataAmount;
import lombok.Data;

@Data
/*
this annotation effectively combines

@Getter
@Setter
@ToString
@EqualsAndHashCode
@RequiredArgsConstructor

all into one package.
 */
@Entity
public class City {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToOne
    @JoinColumn(name = "country_code", nullable = false)
    private Country country;

    private String district;
    private Integer population;



}
