package Lib;

import Model.Bill;
import Model.Offer;
import Model.SponarShip;
import Model.ContactInfor;

/**
 * Tạo dữ liệu mẫu nếu file JSON còn trống.
 * Chỉ chạy một lần khi app khởi động lần đầu.
 */
public class DataSeeder {

    public static void seed(Repository<Offer>       offerRepo,
                            Repository<SponarShip> sponsorRepo,
                            Repository<Bill>        billRepo) {

        seedSponsors(sponsorRepo, billRepo);
        seedOffers(offerRepo, billRepo);
    }

    // ── Nhà tài trợ ──────────────────────────────────────────────
    private static void seedSponsors(Repository<SponarShip> repo, Repository<Bill> bills) {
        if (repo.getAll().isEmpty()) {

        // 2 tài trợ đã duyệt
        SponarShip s1 = new SponarShip("Tập đoàn FPT",
                100_000_000, "GPA >= 3.2, chuyên ngành CNTT",
                "Ưu tiên sinh viên năm 3, 4 có định hướng startup.",
                new ContactInfor( "scholarship@fpt.com","0243 795 1234", "FPT Bank 001122334455"));
        s1.setStatus(SponarShip.STATUS_ACCEPT);
        repo.add(s1);
        bills.add(new Bill( Bill.TYPE_INCOME, "Tập đoàn FPT", "Quỹ Học Bổng Thanh Bình",
                "FPT Bank 001122334455", "Tài khoản chính của Quỹ", 100_000_000));

        SponarShip s2 = new SponarShip("Quỹ Vingroup",
                200_000_000, "GPA >= 3.5, tham gia nghiên cứu khoa học",
                "Học bổng toàn phần cho sinh viên xuất sắc.",
                new ContactInfor("vinfuture@vingroup.net","0243 974 5678",  "Vietcombank 9988776655"));
        s2.setStatus( SponarShip.STATUS_ACCEPT);
        repo.add(s2);
        bills.add(new Bill(Bill.TYPE_INCOME, "Quỹ Vingroup", "Quỹ Học Bổng Thanh Bình",
                "Vietcombank 9988776655", "Tài khoản chính của Quỹ", 200_000_000));

        // 2 tài trợ đang chờ duyệt
        repo.add(new SponarShip("Công ty Viettel",
                50_000_000, "Sinh viên ngành Điện tử - Viễn thông",
                "Hỗ trợ sinh viên nghèo vượt khó.",
                new ContactInfor( "csr@viettel.com.vn","1800 1234", "MB Bank 5544332211")));

        repo.add(new SponarShip("Ông Nguyễn Hải Đăng",
                30_000_000, "GPA >= 3.0, hoàn cảnh khó khăn",
                "Cá nhân tài trợ theo tâm nguyện.",
                new ContactInfor("haidang@gmail.com","0912 345 678",  "Techcombank 1234567890")));
        }
    }

    // ── Đơn học bổng ─────────────────────────────────────────────
    private static void seedOffers(Repository<Offer> repo, Repository<Bill> bills) {
    	   if (repo.getAll().isEmpty()) {

        // 1 đơn đã duyệt
        Offer o1 = new Offer("20220001", "Nguyễn Văn An", "CNTT-K64","Đại học Bách Khoa Hà Nội",
                3.85, 92, "Giải Nhất HSG Quốc gia Tin học",
                "Gia đình khó khăn, mong nhận hỗ trợ để tập trung học tập.",
                10_000_000,
                new ContactInfor("vanan@st.ptit.edu.vn","0901 234 567",  "Vietcombank 1111222233334444"));
        o1.setStatus(Offer.STATUS_ACCEPT);
        repo.add(o1);
        bills.add(new Bill(Bill.TYPE_OUTCOME, "Quỹ Học Bổng Thanh Bình", "Nguyễn Văn An",
                "Tài khoản chính của Quỹ", "Vietcombank 1111222233334444", 10_000_000));

        Offer o2 = new Offer("20220001", "Nguyễn Văn An", "CNTT-K64","Đại học Bách Khoa Hà Nội",
                3.85, 92, "Giải Nhất HSG Quốc gia Tin học",
                "Đơn xin học bổng bổ sung học kỳ 2.",
                5_000_000,
                new ContactInfor("vanan@st.ptit.edu.vn","0901 234 567",  "Vietcombank 1111222233334444"));
        o2.setStatus(Offer.STATUS_ACCEPT);
        repo.add(o2);
        bills.add(new Bill(Bill.TYPE_OUTCOME, "Quỹ Học Bổng Thanh Bình", "Nguyễn Văn An",
                "Tài khoản chính của Quỹ", "Vietcombank 1111222233334444", 5_000_000));

        // 4 đơn đang chờ duyệt
        repo.add(new Offer("20210045", "Trần Thị Bảo Châu", "QTKD-K63","Đại học Kinh Tế Quốc Dân",
                3.72, 88, "Giải Ba Olympic Kinh tế",
                "Sinh viên năm 4, cần hỗ trợ để hoàn thành khóa luận tốt nghiệp.",
                8_000_000,
                new ContactInfor( "baochau@st.ueh.edu.vn","0912 876 543", "BIDV 2222333344445555")));

        repo.add(new Offer("20230112", "Lê Hoàng Minh", "KTPM-K65","Đại học Công Nghiệp Hà Nội",
                3.55, 85, "",
                "Gia đình đông con, bố mẹ làm nông. Điểm GPA ổn định từ năm nhất.",
                7_500_000,
                new ContactInfor("hminh@st.hust.edu.vn","0978 111 222",  "Agribank 3333444455556666")));

        repo.add(new Offer("20220078", "Phạm Ngọc Yến", "KHMT-K64","Đại học Công Nghệ",
                3.9, 95, "Top 10 ICPC Asia HCM, Giải Khuyến khích Olympic Toán",
                "Thành tích xuất sắc, mong nhận học bổng khuyến học.",
                12_000_000,
                new ContactInfor("ngocyen@st.uit.edu.vn","0869 333 444",  "Sacombank 4444555566667777")));
        repo.add(new Offer("20220080", "Đào Đức An", "CNTT-K67","Đại học Đông Á",
                3.9, 100, "Top 10 ICPC Asia Hà Nội, Giải Nhất Olympic Toán, Đập tung nóc đỉnh Olympia",
                "Thành tích học tập của em quá đẳng cấp, mong nhận tất cả học bổng của trường.",
                12_000_000,
                new ContactInfor("anlevimatny@st.tlu.edu.vn","0869 333 444",  "Sacombank 4444555566667777")));
    	   }
    }
}
