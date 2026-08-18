package Contraller;

import Lib.BillRepository;
import Lib.OfferRepository;
import Lib.SponsorshipRepository;
import Model.Bill;
import Model.ContactInfor;
import Model.Offer;
import Model.SponarShip;

public class RequestController {
	public static final String FUND_NAME = "Quỹ Học Bổng Scholarship Manager";
	public static final String FUND_ACCOUNT = "Tài khoản chính của Quỹ";
	    
	    
	private final BillRepository billRepo;
	private final SponsorshipRepository sponRepo;
	private final OfferRepository offerRepo;
	private final BudgetController budControl;
	
	public RequestController (BillRepository billRepo,SponsorshipRepository sponRepo, 
								OfferRepository offerRepo,BudgetController budControl) {
		this.billRepo = billRepo;
		this.sponRepo = sponRepo;
		this.offerRepo = offerRepo;
		this.budControl = budControl;
	}
	public void approveSponsorship (SponarShip sp) {
		sponRepo.updateStatus(SponarShip.STATUS_ACCEPT, sp.getId());
		sponRepo.save();
		ContactInfor contact = sp.getContactInfor();
		String bank = "";
		if (contact != null) {
			bank = contact.getBank();
		}
		Bill bill = new Bill (Bill.TYPE_INCOME,sp.getName(),
				RequestController.FUND_NAME, bank,RequestController.FUND_ACCOUNT,sp.getAmount());
		billRepo.add(bill);
	}
	
	public boolean approveOffer (Offer offer) {
		if (budControl.hasEnoughFundFor(offer.getAmountOfRequest())) {
			offerRepo.updateStatus(offer.getId(),Offer.STATUS_ACCEPT);
			offerRepo.save();
			
			ContactInfor contact = offer.getContactInfor();
			String bank= "";
			if (contact!= null) {
				bank = contact.getBank();
			}
			Bill bill = new Bill (Bill.TYPE_OUTCOME,RequestController.FUND_NAME,offer.getName(),
					RequestController.FUND_ACCOUNT,bank, offer.getAmountOfRequest());
			billRepo.add(bill);

			return true;
		}
		else {
			return false;
		}
	}
	public void rejectOffer (Offer offer) {
		offerRepo.updateStatus(offer.getId(),Offer.STATUS_REJECT);
		offerRepo.save();
	}
	public void rejectSposor (SponarShip sp) {
		sponRepo.updateStatus(SponarShip.STATUS_REJECT, sp.getId());
		sponRepo.save();
	}
}
