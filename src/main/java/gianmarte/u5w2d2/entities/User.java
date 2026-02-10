package gianmarte.u5w2d2.entities;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.Random;

@Getter
@Setter
@ToString
public class User {

    private long id;
    private String name;
    private String surname;
    private String email;
    private LocalDate localDate;
    private String avatar;

   public User( String name, String surname, String email, LocalDate localDate, String avatar) {
    this.name = name;
    this.surname = surname;
    this.email = email;
    this.localDate = localDate;
    this.avatar = avatar;
    Random rng = new Random();
    this.id = rng.nextInt(1,10000);
}}
