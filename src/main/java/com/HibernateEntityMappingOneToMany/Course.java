package com.HibernateEntityMappingOneToMany;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;
	@Column
	String name;
	@ManyToOne
	@JoinColumn(name="student_id",referencedColumnName = "id")
	KodnestStudent student;
	public Course() {
		super();
	}
	
	
	public Course(String name) {
		super();
		this.name = name;
	}


	public Course(int id, String name, KodnestStudent student) {
		super();
		this.id = id;
		this.name = name;
		this.student = student;
	}


	public Course(String name, KodnestStudent student) {
		super();
		this.name = name;
		this.student = student;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public KodnestStudent getStudent() {
		return student;
	}
	public void setStudent(KodnestStudent student) {
		this.student = student;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, name, student);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Course other = (Course) obj;
		return id == other.id && Objects.equals(name, other.name) && Objects.equals(student, other.student);
	}
	@Override
	public String toString() {
		return "Course [id=" + id + ", name=" + name + ", student=" + student + "]";
	}
	
}
