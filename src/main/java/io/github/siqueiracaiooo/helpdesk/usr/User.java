package io.github.siqueiracaiooo.helpdesk.usr;

import io.github.siqueiracaiooo.helpdesk.validators.CpfValidator;
import jakarta.persistence.*;

@Entity
@Table(name = "users")

public class User {
    @Column(nullable = false, length = 120)
    private String name;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false, unique = true, length = 11)
    private String cpf;


    @Column(nullable = false, length = 20)
    private String phoneNumber;

    protected User() {
    }

    public User(String name, String cpf, String phoneNumber) {
        setName(name);
        setCpf(cpf);
        setPhoneNumber(phoneNumber);
    }

//Getters And Setters

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be null or blank");
        }

        this.name = name;
    }

    public void setCpf(String cpf) {
        this.cpf = CpfValidator.validateAndNormalize(cpf);
    }


    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()){
            throw new IllegalArgumentException("Phone number cannot be null or blank");
        }
        this.phoneNumber = phoneNumber;
    }

    public Long getId() {
        return id;
    }
}
