package App;

import java.util.TimeZone;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import com.formdev.flatlaf.FlatLightLaf;

import Contraller.BudgetController;
import Contraller.RequestController;
import Lib.BillRepository;
import Lib.DataSeeder;
import Lib.DatabaseManager;
import Lib.OfferRepository;
import Lib.SponsorshipRepository;
import ui.MainFrame;

public class Main {
	public static void main(String[] args) {

		// ── Múi giờ Việt Nam ──────────────────────────────────────
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Ho_Chi_Minh"));

		// ── FlatLaf: giao diện hiện đại ───────────────────────────
		FlatLightLaf.setup();

		// ── Khởi tạo Database ─────────────────────────────────────
		try {
			DatabaseManager.initilizeDatabase();
		} catch (Exception e) {
			// Hiển thị thông báo lỗi thân thiện thay vì crash im lặng
			JOptionPane.showMessageDialog(
				null,
				"Không thể kết nối cơ sở dữ liệu!\n\n"
				+ "Kiểm tra:\n"
				+ "  • PostgreSQL đang chạy chưa?\n"
				+ "  • Database 'postgres' đã tạo chưa?\n"
				+ "  • Password đúng chưa? (hiện tại: \"project1\")\n\n"
				+ "Chi tiết: " + e.getMessage(),
				"Lỗi kết nối Database",
				JOptionPane.ERROR_MESSAGE
			);
			return; // Dừng chương trình nếu không có DB
		}

		// ── Tạo Repository ────────────────────────────────────────
		OfferRepository       offerRepo = new OfferRepository();
		SponsorshipRepository sponRepo  = new SponsorshipRepository();
		BillRepository        billRepo  = new BillRepository();

		// ── Seed dữ liệu mẫu (chỉ chạy nếu DB trống) ────────────
		try {
			DataSeeder.seed(offerRepo, sponRepo, billRepo);
		} catch (Exception e) {
			System.err.println("Cảnh báo: Không thể seed dữ liệu mẫu: " + e.getMessage());
		}

		// ── Tạo Controller ────────────────────────────────────────
		BudgetController  budCtrl = new BudgetController(billRepo);
		RequestController reqCtrl = new RequestController(billRepo, sponRepo, offerRepo, budCtrl);

		// ── Khởi chạy GUI trên EDT ────────────────────────────────
		SwingUtilities.invokeLater(() -> {
			new MainFrame(offerRepo, sponRepo, billRepo, budCtrl, reqCtrl);
		});

		// ── Đóng kết nối khi thoát ────────────────────────────────
		Runtime.getRuntime().addShutdownHook(new Thread(() -> {
			DatabaseManager.closeConnectionDataBase();
		}));
	}
}
