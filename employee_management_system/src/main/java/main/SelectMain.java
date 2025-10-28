package main;
import java.sql.Connection;
import java.util.List;
import connection.DbConnect;
import dao.EmployeeDao;
import dao.EmployeeDaocls;
import entity.Employee;
public class SelectMain {

	public static void main(String[] args) {
		Connection conn = DbConnect.getConnection();
		
		EmployeeDao employeeDao = new EmployeeDaocls(conn);
		try {
			List<Employee> employees = employeeDao.getAllEmployees();
			employeeDao.getAllEmployees();
			if(employees.isEmpty()) {
				System.out.println("No employee exists...");
			}
			else {
				for(Employee tempEmployee: employees) {
					System.out.println(tempEmployee);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			try {
				conn.close();
			}
			catch (Exception e) {
				e.printStackTrace();
			}
		}
	}

}
