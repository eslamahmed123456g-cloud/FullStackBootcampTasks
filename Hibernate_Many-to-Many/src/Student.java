import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "student")
public class Student {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(name = "id")
   @Setter
   @Getter
    private int id;
   @Column(name = "first_Name")
   @Setter
   @Getter
   private String first_Name;
   @Column(name = "last_Name")
   @Setter
   @Getter
   private String last_Name;

   @ManyToMany
   @JoinTable(name = "course_student",
    joinColumns = @JoinColumn(name = "student_id") ,
    inverseJoinColumns = @JoinColumn(name = "course_id")
   )
   private List<Course> courses;

   public Student(){}

    public Student(String first_Name, String last_Name,List<Course> courses) {
        this.first_Name = first_Name;
        this.last_Name = last_Name;
        this.courses = courses;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", first_Name='" + first_Name + '\'' +
                ", last_Name='" + last_Name + '\'' +
                '}';
    }
}
