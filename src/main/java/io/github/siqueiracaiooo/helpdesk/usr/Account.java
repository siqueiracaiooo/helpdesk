package io.github.siqueiracaiooo.helpdesk.usr;
import jakarta.persistence.*;

@Entity
@Table(name = "accounts")

public class Account {
    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private boolean active = true;
// a conta pode ser desativada por um ADM, por isso ela já entra como true,
// se a conta for desativada, o sistema mantém a memória, porém a conta ficará inutilizável.

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountType accountType;

    @Id
    private Long id;
    protected Account(){
    }

    public Account(User user, String passwordHash, AccountType accountType){
        setUser(user);
        setPasswordHash(passwordHash);
        setAccountType(accountType);
    }

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;


//Getters And Setters

    public String getPasswordHash() {
        return passwordHash;
    }
    public void setPasswordHash(String passwordHash) {
        if (passwordHash ==null || passwordHash.isBlank()){
            throw new IllegalArgumentException("password hash cannot be null or blank");
        }

        this.passwordHash = passwordHash;
    }

    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }

    public AccountType getAccountType() {
        return accountType;
    }
    public void setAccountType(AccountType accountType) {
        if (accountType == null) {
            throw new IllegalArgumentException("AccountType cannot be null");
        }
        this.accountType = accountType;
    }

    public User getUser(){
        return user;
    }
    public void setUser(User user){
        if (user ==null){
            throw new IllegalArgumentException("User cannot be null");
        }

        this.user = user;
    }

}
