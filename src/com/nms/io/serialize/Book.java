package com.nms.io.serialize;

import java.io.Serializable;

public class Book implements Serializable {
	
	int bookid;
	String title;
	String subject;
	int authorid;
	
	Book() {
		
	}
	public Book(int bookid, String title, String subject, int authorid) {
		this.bookid = bookid;
		this.title = title;
		this.subject = subject;
		this.authorid = authorid;
	}
	public int getBookid() {
		return bookid;
	}
	public String getTitle() {
		return title;
	}
	public String getSubject() {
		return subject;
	}
	public int getAuthorid() {
		return authorid;
	}
	public void setBookid(int bookid) {
		this.bookid = bookid;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public void setAuthorid(int authorid) {
		this.authorid = authorid;
	}
	@Override
	public String toString() {
		return "Book [bookid=" + bookid + ", title=" + title + ", subject=" + subject + ", authorid=" + authorid + "]";
	}

}
