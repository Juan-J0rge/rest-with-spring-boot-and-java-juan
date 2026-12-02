package br.com.Juan_J0rge.data.dto;



import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;


@Getter
@Setter
@NoArgsConstructor
@EqualsAndHashCode

public class PersonDTO implements Serializable {
    private Long id;
    private String firstName;
    private String lastName;
    private String adress;
    private String gender;

}
