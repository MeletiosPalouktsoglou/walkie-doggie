package gr.autismgroup.walkiedoggie.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;

import javax.persistence.Table;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;


@Data
@Table(name = "dog")
public class Dog {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(value = "name")
    private String name;

    @Column(value = "race")
    private String race;

    @Column(value = "owner_id")
    private Long ownerId;

}
