package fr.eni.nasa.bo;

import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class Astronaut {
    private Long id;
    private String firstname;
    private String lastname;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;

    // Simple : on stocke les missions dans une String (ex: "Apollo 11, Gemini 8")
    private String missions;

    public Astronaut() {
    }

    public Astronaut(Long id, String firstname, String lastname, LocalDate birthday, String missions) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthday = birthday;
        this.missions = missions;
    }

    public Astronaut(String firstname, String lastname, LocalDate birthday, String missions) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.birthday = birthday;
        this.missions = missions;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getMissions() {
        return missions;
    }

    public void setMissions(String missions) {
        this.missions = missions;
    }

    @Override
    public String toString() {
        return "Astronaut{" +
                "id=" + id +
                ", firstname='" + firstname + '\'' +
                ", lastname='" + lastname + '\'' +
                ", birthday=" + birthday +
                ", missions='" + missions + '\'' +
                '}';
    }
}
