package Lib;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
	public static final String URL_DB = "jdbc:postgresql://localhost:5432/postgres";
	public static final String USER_DP = "postgres";
	public static final String PASS_DP = "project1";
	
	//Biến giữ kết nối database
	private static Connection connection;
	/*
	 * Hàm tạo kết nối
	 * từ khóa synchronized đảm bảo chỉ gọi thread này 1 lần
	 */
	public static synchronized Connection getConnection() throws SQLException {
		if (connection == null || connection.isClosed()) {
			connection = DriverManager.getConnection(URL_DB, USER_DP, PASS_DP);
			System.out.print("Da ket noi thanh cong voi database");
		}
		return connection;
	}
	public static void initilizeDatabase() {
		try (Statement st = getConnection().createStatement()) {
			st.execute("create table if not exists Offer (\r\n"
					+ "	id 	Varchar(300) not null primary key,\r\n"
					+ "	student_id varchar(50) not null,\r\n"
					+ "	name varchar(50) not null,\r\n"
					+ "	status varchar(10) not null default 'PENDING'\r\n"
					+ "	check (status in ('PENDING','ACCEPT','REJECT')),\r\n"
					+ "	school varchar(50) not null,\r\n"
					+ "	major varchar(50) not null,\r\n"
					+ "	gpa double precision not null default 0.0,\r\n"
					+ "	conduct int not null default 0,\r\n"
					+ "	rewards varchar(300),\r\n"
					+ "	description varchar(300) not null,\r\n"
					+ "	amountOfRequest double precision not null default 0.0,\r\n"
					+ "	Offer_phone varchar(50) not null,\r\n"
					+ "	Offer_email varchar(200),\r\n"
					+ "	Offer_bank varchar(200)\r\n"
					+ ")");
			st.execute ("create table if not exists SponarShip (\r\n"
					+ "	id varchar(50) not null primary key,\r\n"
					+ "	name varchar(50) not null,\r\n"
					+ "	status varchar(50) not null default 'PENDING'\r\n"
					+ "	check (status in ('PENDING','ACCEPT','REJECT')),\r\n"
					+ "	amount double precision not null default 0.0,\r\n"
					+ "	conditions varchar(100),\r\n"
					+ "	description varchar(200),\r\n"
					+ "	Offer_phone varchar(20) not null,\r\n"
					+ "	Offer_email varchar(200),\r\n"
					+ "	Offer_bank varchar(200)\r\n"
					+ ")");
			st.execute("create table if not exists Bill(\r\n"
					+ "	id varchar(30) not null primary key,\r\n"
					+ "	typee varchar(30) not null check (typee in ('INCOME','OUTCOME')),\r\n"
					+ "	sender varchar(100) not null,\r\n"
					+ "	reciver varchar(100) not null,\r\n"
					+ "	senderAccount varchar(100) not null,\r\n"
					+ "	reciverAccount varchar(100) not null,\r\n"
					+ "	amount double precision not null default 0.0,\r\n"
					+ "	timestamp bigInt not null\r\n"
					+ ")");
			st.execute("create index if not exists idx_offer_status on Offer(status);");
			st.execute("create index if not exists idx_SponarShip_status on SponarShip(status);");
			st.execute("create index if not exists idx_Bill_typee on Bill(typee);");
		} catch(SQLException e) {
			System.err.println("❌ Lỗi khởi tạo database: " + e.getMessage());
            System.err.println("   Kiểm tra: PostgreSQL đang chạy? Database 'scholarship_db' đã tạo?");
            System.err.println("   Password đúng chưa? (hiện tại: \"" + PASS_DP + "\")");
            e.printStackTrace();
            throw new RuntimeException("Không thể khởi tạo database", e);
		}
	}
	public static void closeConnectionDataBase() {
		try {
			if (connection != null && !connection.isClosed()) {
				connection.close();
				System.out.println("Đã đóng kết nối PostgreSQL");
			}
		} catch (SQLException e) {
			System.err.println("Lỗi khi đóng kết nối: " + e.getMessage());
			e.printStackTrace();
		}
	}
}
