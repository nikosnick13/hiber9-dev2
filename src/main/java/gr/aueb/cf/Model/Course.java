package gr.aueb.cf.Model;

import gr.aueb.cf.Enums.LessonType;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Entity
@NoArgsConstructor
@Getter
@Setter
@Table(name = "course")

public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true)
    private String title;

    @Column(length = 1000)
    private String comments;

    @Enumerated(EnumType.ORDINAL) //Default type
    @Column(name = "lesson_type")
    private LessonType lessonType;

    @Getter(AccessLevel.PROTECTED)
    @Setter(AccessLevel.NONE)
    @ManyToMany()
    @JoinTable(name = "courses_teachers")
    private Set<Teacher> teachers = new HashSet<>();

    public Set<Teacher> getAllTeachers(Teacher teacher){
        return Collections.unmodifiableSet(teachers);
    }

    public void addTeacher(Teacher teacher){
        if(teachers == null) teachers = new HashSet<>();
        teachers.add(teacher);
        teacher.getCourses().add(this);
    }
    public void removeTeacher(Teacher teacher){
        if(teachers == null) teachers = new HashSet<>();
        teachers.remove(teacher);
        teacher.getCourses().remove(this);
    }

    @Override
    public String toString() {
        return String.format("%id, $s", id, title);
    }
}
