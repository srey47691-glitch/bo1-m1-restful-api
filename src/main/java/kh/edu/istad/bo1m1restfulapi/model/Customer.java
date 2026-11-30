package kh.edu.istad.bo1m1restfulapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name= "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, nullable = false, length = 60)
    private String email;

    @Column(unique = true ,nullable = false,length = 12)
    private String phoneNumber;

    @Column(nullable = false)
    private String isDeleted;

    @OneToOne
    private User user;
}
