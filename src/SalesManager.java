import java.util.HashMap;

public class SalesManager extends SalesRep {

	private HashMap<Integer, SalesRep> salesTeam;

	public SalesManager(String firstName, String lastName, int registration, int age, int daysWorked,
			int vacationDaysTaken, double salary, int yearsWorked) {
		super(firstName, lastName, registration, age, daysWorked, vacationDaysTaken, salary, yearsWorked, 0.0);

		this.salesTeam = new HashMap<>();
	}// Constructor

	public void addSalesTeam(SalesRep Rep) {
		this.salesTeam.put(Rep.getRegistration(), Rep);
	}

	public double calculateComission() {
		double totalTeamSales = 0;
		if (salesTeam != null) {
			for (SalesRep rep : salesTeam.values()) {
				totalTeamSales += rep.getSalesMade();
			} // foreach
		}//if
		return 0.03 * totalTeamSales;
		// 0.03 * all sales made by team
	}// alculateComission

	@Override
	public String toString() {
		String salesRepInfo = super.toString();
		return salesRepInfo + "SalesManager [salesTeam=" + salesTeam.size() + ", Manager Commission=  $" + String.format("%.2f", calculateComission())+ "]";
	}// toString

}// Class SalesManager
