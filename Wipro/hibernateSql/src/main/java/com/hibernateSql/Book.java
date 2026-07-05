package com.hibernateSql;
import javax.persistence.*;
@Entity

public class Book {
	
	private int bookId;
	@Column(name="Bname")
	private String Bookname;
	private String Authorname;
	private long pbyaar;
	private int price;
	public int getBookId() {
		return bookId;
	}
	public void setBookId(int bookId) {
		this.bookId = bookId;
	}
	public String getBookname() {
		return Bookname;
	}
	public void setBookname(String bookname) {
		Bookname = bookname;
	}
	public String getAuthorname() {
		return Authorname;
	}
	public void setAuthorname(String authorname) {
		Authorname = authorname;
	}
	public long getPbyaar() {
		return pbyaar;
	}
	public void setPbyaar(long pbyaar) {
		this.pbyaar = pbyaar;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public Book(int bookId, String bookname, String authorname, long pbyaar, int price) {
		super();
		this.bookId = bookId;
		Bookname = bookname;
		Authorname = authorname;
		this.pbyaar = pbyaar;
		this.price = price;
	}
	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "book [bookId=" + bookId + ", Bookname=" + Bookname + ", Authorname=" + Authorname + ", pbyaar=" + pbyaar
				+ ", price=" + price + "]";
	}
	

}
