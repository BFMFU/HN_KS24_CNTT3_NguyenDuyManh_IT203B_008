package rl.entity;

import java.util.Scanner;
import java.util.regex.Pattern;

import static rl.business.LibraryBusiness.list;

public class Book {
	private String bookId;
	private String bookName;
	private String author;
	private int year;
	private String description;
	private boolean isAvailable;
	public Book(String bookId, String bookName, String author, int year, String description, boolean isAvailable) {
		this.bookId = bookId;
		this.bookName = bookName;
		this.author = author;
		this.year = year;
		this.description = description;
		this.isAvailable = isAvailable;
	}

	public Book() {
	}

	public String getBookId() {
		return bookId;
	}

	public void setBookId(String bookId) {
		this.bookId = bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public void setBookName(String bookName) {
		this.bookName = bookName;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean isAvailable() {
		return isAvailable;
	}

	public void setAvailable(boolean available) {
		isAvailable = available;
	}
	public void inputData(Scanner sc) {
		boolean isDone= false;
		Pattern p= Pattern.compile("B[0-9]{3}");
		while (!isDone) {
			System.out.println("Nhập id của sách mới: ");
			String id= sc.nextLine();
			if(!id.isEmpty() && p.matcher(id).matches()){
				for (Book l:list){
					if(l.getBookId().equals(id)){
						System.err.println("Lỗi: Mã sách đã tồn tại ");
						continue;
					}
				}
				this.bookId=id;
				isDone=true;
			} else{
				System.err.println("Lỗi: Mã sách không hợp lệ");
			}
		}
		do {
			System.out.println("Nhập tên của sách mới: ");
			String name=sc.nextLine();
			if(name.length()>=5) {
				this.bookName = name;
				break;
			} else {
				System.err.println("Lỗi: Tên sách quá ngắn");
			}
		}while(true);
		do {
			System.out.println("Nhập tên tác giả của sách mới");
			String author=sc.nextLine();
			if(!author.isEmpty()) {
				this.author = author;
				break;
			} else{
				System.err.println("Lỗi: Tên tác giả không được để trống");
			}
		}while(true);
		do {
			try {
				System.out.println("Nhập năm xuất bản của sách mới: ");
				int year=Integer.parseInt(sc.nextLine());
				if(year > 1900 && year<=2026) {
					this.year = year;
					break;
				} else {
					System.err.println("Lỗi: Năm xuất bản không hợp lệ");
				}
			} catch (NumberFormatException e) {
				System.err.println("Lỗi dữ liệu không nhập chuẩn");
			}
		}while(true);
		do {
			System.out.println("Nhập mô tả ngắn của cuốn sách: ");
			String description=sc.nextLine();
			if(!description.isEmpty()){
				this.description = description;
				break;
			} else{
				System.err.println("Lỗi: Mô tả không được để trống");
			}
		}while(true);
		this.isAvailable = true;
	}
	public void displayData(){
		System.out.println("| ID: "+this.getBookId()
				                   +" | Name: "+this.getBookName()
				                   +" | Author: "+this.getAuthor()
				                   +" | Year: "+this.getYear()
				                   +" | Description: "+this.getDescription()
				                   +" | Available: "+this.isAvailable());
	}
}
