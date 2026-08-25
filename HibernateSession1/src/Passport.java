import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "passport")
public class Passport {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "id")
private int id;
@OneToOne(cascade = CascadeType.ALL)
@JoinColumn(name = "person_id")
    private Person personId;
@Column(name = "passportNumber")
    private String personNumber;

    public Passport(){}

    public Passport(Person personId, String personNumber) {
        this.personId = personId;
        this.personNumber = personNumber;

    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPersonId(Person personId) {
        this.personId = personId;
    }

    public void setPersonNumber(String personNumber) {
        this.personNumber = personNumber;
    }

    public int getId() {
        return id;
    }

    public Person getPersonId() {
        return personId;
    }

    public String getPersonNumber() {
        return personNumber;
    }

    @Override
    public String toString() {
        return "Passport{" +
                "id=" + id +
                ", personID=" + personId +
                ", personNumber=" + personNumber +
                '}';
    }
}
