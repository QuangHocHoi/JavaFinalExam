package Lib;

import java.util.List;
import java.util.Optional;
/*
 * Thư viện cung cấp khi giao tiếp với db
 * các chức năng khi giao tiếp với db
 */
public interface Repository <T> {
	/*
	 * interface này hoạt động giúp
	 * lấy ra các giữ liệu có trong database
	 * 
	 */
	List<T> getAll();
	/*
	 * Dùng để tìm kiếm thông tin 
	 * của nhà đầu tư hoặc các offer
	 * trong db
	 */
	Optional<T> findById (String id);
	/*
	 * thêm 1 thông tin vào db
	 */
	void add (T item);
	/*
	 * Xóa theo id khỏi db
	 */
	void removeById(String id);
	/*
	 * Tìm kiếm thông tin theo
	 * status
	 */
	List<T> findByStatus(String status);
	/*
	 * Tự động lưu thông tin
	 */
	
	void save();
	/*
	 * Tự động reload lại thông tin
	 * khi gặp sự cố
	 */
	void reload();
}
