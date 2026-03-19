package rl.business;

import rl.entity.Book;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class LibraryBusiness {
	private static LibraryBusiness instance ;
	public static List<Book> list= new ArrayList<Book>();
	public static LibraryBusiness getInstance(){
		if(instance==null){
			instance = new LibraryBusiness();
		}
		return instance;
	}
	public void addBook(Scanner sc){
		boolean flag=false;
		while(!flag){
			Book book = new Book();
			book.inputData(sc);
			list.add(book);
			System.out.println("Bạn có muốn tiếp tục thêm không? (Y/N) ");
			if(sc.nextLine().equalsIgnoreCase("n")){
				flag=true;
			}
		}
	}
	public void updateBook(String id, Scanner sc){
		Iterator<Book> itr = list.iterator();
		while(itr.hasNext()){
			Book book = itr.next();
			if(book.getBookId().equals(id)){
				System.out.println("Nhập tên sách mới (Enter nếu không muốn sửa) ");
				String name=sc.nextLine();
				if(!name.isEmpty()){
					book.setBookName(name);
				}
				System.out.println("Nhập tên tác giả mới (Enter nếu không muốn sửa) ");
				String author=sc.nextLine();
				if(!author.isEmpty()){
					book.setAuthor(author);
				}
				System.out.println("Nhập năm xuất bản mới (Enter nếu không muốn sửa) ");
				String year=sc.nextLine();
				if(!year.isEmpty() && Integer.parseInt(year)>1900 && Integer.parseInt(year)<2026){
					book.setYear(Integer.parseInt(year));
				}
				System.out.println("Nhập mô tả ngắn mới (Enter nếu không muốn sửa) ");
				String description=sc.nextLine();
				if(!description.isEmpty()){
					book.setDescription(description);
				}
				System.out.println("Sủa đổi tình trạng sách từ "+ (book.isAvailable()?"Còn":"Đã mượn") +" sang " +(book.isAvailable()?"Đã mượn":"Còn"+ " (Y/N)"));
				String choice=sc.nextLine();
				if(choice.equalsIgnoreCase("y")){
					book.setAvailable(!book.isAvailable());
				}
			}
		}
	}
	public void removeBook(String id){
		Iterator<Book> itr = list.iterator();
		boolean flag=false;
		while(itr.hasNext()){
			Book book = itr.next();
			if (book.getBookId().equals(id) && book.isAvailable()){
				list.remove(book);
				System.out.println("Đã xóa sách thành công");
				flag=true;
				break;
			}
		}
		if(!flag){
			System.out.println("Không tìm thấy sách trong thư viện hoặc sách đang được cho mượn !");
		}
	}
	public void displayBook(){
		if(list.isEmpty()){
			System.out.println("Danh sách đang trống!!!");
			return;
		}
		for(Book book : list){
			book.displayData();
		}
	}
	public void searchByAuthor(String author){
		for(Book book : list){
			if(book.getAuthor().equalsIgnoreCase(author)){
				book.displayData();
			}
		}
	}
	public void displayByStatus(){
		if(list.isEmpty()){
			System.out.println("Danh sách đang trống!!!");
			return;
		}
		List<Book> borrowed= list.stream().filter((b)->!b.isAvailable()).toList();
		int sizeB=borrowed.size();
		for(Book book : borrowed){
			book.displayData();
		}
		System.out.println("Tổng: "+ sizeB+ " cuốn sách đã cho mượn !");
		List<Book> notBorrowed= list.stream().filter(Book::isAvailable).toList();
		int sizeN=notBorrowed.size();
		for(Book book : notBorrowed){
			book.displayData();
		}
		System.out.println("Tổng: "+sizeN+ " cuốn sách chưa cho mượn !");
	}
	public void sortByYear(){
		List<Book> sortedList= list.stream().sorted((a,b)->b.getYear()-a.getYear()).toList();
		for(Book book : sortedList){
			book.displayData();
		}
	}
}
