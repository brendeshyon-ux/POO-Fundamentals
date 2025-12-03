
public class Main {

    public static void main(String[] args) {
    	
	Employee employee = new Employee ("Brenda", "Montaño", 1, 31, 345, 16, 80000.00, 2);
	System.out.println(employee);
	
	SalesRep salesRep = new SalesRep("Jennie", "Montaño", 2, 28, 360, 12, 40000.00, 5, 200000.00);
	System.out.println(salesRep);
	
	SalesManager salesManager = new SalesManager("Kim", "Garcia", 4, 35, 360, 20, 95000.00, 8);
	salesManager.addSalesTeam(salesRep);
	System.out.println(salesManager);
	
	
    }//
    
}//clas Main
