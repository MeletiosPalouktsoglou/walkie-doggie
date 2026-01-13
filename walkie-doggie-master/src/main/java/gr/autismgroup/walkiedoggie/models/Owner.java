package gr.autismgroup.walkiedoggie.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Table;

@Data
@Table(name = "owner")
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(value = "name")
    private String name;

    @Column(value = "telephone")
    private String telephone;

    @Column(value = "address")
    private String address;

    @Column(value = "country")
    private String country;

    @Column(value = "timezone")
    private String timezone;

}
