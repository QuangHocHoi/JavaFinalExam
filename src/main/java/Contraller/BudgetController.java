package Contraller;

import Lib.BillRepository;

public class BudgetController {
	private final BillRepository billRepo;
	
	public BudgetController(BillRepository billRepo) {
		this.billRepo = billRepo;
	}
	public double getCurrentBalance() {
		return billRepo.getCurrentBalance();
	}
	public double getTotalIncome() {
		return billRepo.getTotalIncom();
	}
	public double getTotalOutCome() {
		return billRepo.getTotalOutcome();
	}
	public boolean hasEnoughFundFor(double amount) {
		if (this.getCurrentBalance() >= amount)
				return true;
		else return false;
	}
}
