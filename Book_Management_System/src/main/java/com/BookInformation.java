package com;
import javax.persistence.*;
@Entity
@Table(name = "Book_Information")
public class BookInformation {
	@Id
	@Column(name = "Book_Id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Override
	public String toString() {
		return "BookInformation [id=" + id + ", title=" + title + ", author=" + author + "]";
	}
	@Column(name = "Book_Title", nullable = false)
	private String title;
	@Column(name = "Book_Author", nullable = false)
	private String author;
	public BookInformation() {
		
	}
	public int getId() {
		return id;
	}
	public BookInformation(int id, String title, String author) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	
	

}
