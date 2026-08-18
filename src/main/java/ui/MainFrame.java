package ui;

import java.awt.*;

import javax.swing.*;

import Contraller.BudgetController;
import Contraller.NavigagtionController;
import Contraller.RequestController;
import Lib.BillRepository;
import Lib.OfferRepository;
import Lib.SponsorshipRepository;
import ui.Pages.*;

/**
 * MainFrame - cửa sổ chính của ứng dụng.
 * Layout: Sidebar (WEST) | [Header (NORTH) + ContentPanel CardLayout (CENTER)]
 */
public class MainFrame extends JFrame {

	private static final long serialVersionUID = 1L;


    public MainFrame(OfferRepository       offerRepo,
    				SponsorshipRepository sponsorRepo,
                     BillRepository        billRepo,
                     BudgetController      budgetCtrl,
                     RequestController     requestCtrl) {
        super("ScholarShip Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 780);
        setMinimumSize(new Dimension(960, 600));
        setLocationRelativeTo(null);

        // ── Navigation (CardLayout) ───────────────────────────────
        CardLayout   cardLayout   = new CardLayout();
        JPanel       contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(AppTheme.BG);
        NavigagtionController nav = new NavigagtionController(contentPanel, cardLayout);

        // ── Header ────────────────────────────────────────────────
        Header header = new Header("Yêu Cầu");

        // ── Pages ─────────────────────────────────────────────────
        DetailPage   detailPage  = new DetailPage(nav);
        RequestPage  requestPage = new RequestPage(offerRepo, sponsorRepo, requestCtrl, nav, detailPage);// trang rỗng 
        SponarShipPage  sponsorPage = new SponarShipPage(budgetCtrl, sponsorRepo, nav, detailPage);
        StudentPage  studentPage = new StudentPage(offerRepo, nav, detailPage);
        BillPage     billPage    = new BillPage(billRepo, nav, budgetCtrl, detailPage);

        nav.registerPage(requestPage, NavigagtionController.PAGE_REQUEST);
        nav.registerPage(sponsorPage, NavigagtionController.PAGE_SPONSORSHIP);
        nav.registerPage(studentPage, NavigagtionController.PAGE_STUDENTS);
        nav.registerPage(billPage,    NavigagtionController.PAGE_BILL);
        nav.registerPage(detailPage,   NavigagtionController.PAGE_DETAILS);

        // ── Sidebar ───────────────────────────────────────────────
        Sidebar sidebar = new Sidebar(nav, header);

        // ── Vùng phải ─────────────────────────────────────────────
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(AppTheme.BG);
        rightPanel.add(header,       BorderLayout.NORTH);
        rightPanel.add(contentPanel, BorderLayout.CENTER);

        // ── Lắp ráp ───────────────────────────────────────────────
        JPanel root = new JPanel(new BorderLayout());
        root.add(sidebar,    BorderLayout.WEST);
        root.add(rightPanel, BorderLayout.CENTER);
        setContentPane(root);

        // Mở trang đầu tiên
        nav.navigateTo(NavigagtionController.PAGE_REQUEST);
        setVisible(true);
    }
}
