package rl;

import rl.business.LibraryBusiness;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		LibraryBusiness lb = new LibraryBusiness();
		int choice;
		do {
			System.out.println("""
					***********************QUẢN Lý KHO HÀNG***********************
					1. Hiển thị danh sách toàn bộ sách.
					2. Thêm mới sách.
					3. Cập nhật thông tin sách theo mã.
					4. Xóa sách theo mã.
					5. Tim kiếm sách theo tên tác giả.
					6. Thống kê tình trạng sách
					7. Sắp xếp sách theo năm xuất bản tăng dần
					8. Thoát
					Lựa chọn của bạn:""");
			choice = Integer.parseInt(sc.nextLine());
			switch (choice){
				case 1:
					lb.displayBook();
					break;
				case 2:
					lb.addBook(sc);
					break;
				case 3:
					System.out.println("Nhập id sách mà bạn muốn cập nhật: ");
					String updateId = sc.nextLine();
					lb.updateBook(updateId, sc);
					break;
				case 4:
					System.out.println("Nhập id sách mà bạn muốn xóa: ");
					String deleteID = sc.nextLine();
					lb.removeBook(deleteID);
					break;
				case 5:
					System.out.println("Nhập tên tác giả của cuốn sách bạn muốn tìm kiếm ");
					String author=sc.nextLine();
					lb.searchByAuthor(author);
					break;
				case 6:
					lb.displayByStatus();
					break;
				case 7:
					lb.sortByYear();
					break;
				case 8:
					System.out.println("Thoát Chương Trình !!!!");
					break;
				default:
					System.out.println("Lựa chọn không hợp lệ vui lòng chọn lại ");
			}
		} while(choice!=8);
	}
}
