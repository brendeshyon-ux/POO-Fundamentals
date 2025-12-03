public class SalesRep extends Employee {

	private double salesMade;

	public SalesRep(String firstName, String lastName, int registration, int age, int daysWorked, int vacationDaysTaken,
			double salary, int yearsWorked, double salesMadeAmount) {
		super(firstName, lastName, registration, age, daysWorked, vacationDaysTaken, salary, yearsWorked);
		this.salesMade = salesMadeAmount;
	}// constructor

	public double getSalesMade() {
		return salesMade;
	}// getSalesMade

	public void setSalesMade(double salesMade) {
		this.salesMade = salesMade;
	}// setSalesMade

	public double calculateComission() {
		return 0.1 * salesMade;
		// comission = 0.1 * salesMade
	}

	@Override
	public String toString() {
		String employeeInfo = super.toString();
		return employeeInfo + "SalesRep [salesMade= $" + String.format("%.2f", salesMade) + ", Comision= $" + String.format("%.2f", calculateComission()) + "]";
	}// toString

}// class SalesRep
