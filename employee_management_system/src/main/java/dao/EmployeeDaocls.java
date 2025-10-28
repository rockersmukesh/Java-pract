package dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import entity.Employee;

public class EmployeeDaocls implements EmployeeDao {

	private Connection conn;

	public EmployeeDaocls(Connection conn) {
		this.conn = conn;
	}

	@Override
	public int insertEmp(Employee employee) throws Exception {

		String sql = "insert into Employee(emp_name,emp_email,emp_phno,emp_address,emp_department) values (?,?,?,?,?)";

		PreparedStatement ps = conn.prepareStatement(sql);
		ps.setString(1, employee.getEmpName());
		ps.setString(2, employee.getEmpEmail());
		ps.setString(3, employee.getEmpPhno());
		ps.setString(4, employee.getEmpAddress());
		ps.setString(5, employee.getEmpDepartment());

		int result = ps.executeUpdate();
		return result;
	}
	
	@Override
	public List<Employee> getAllEmployees() throws Exception {
		List<Employee> employees = new ArrayList<>();
		Employee emp = null;

		String sql = "select * from Employee";
		PreparedStatement ps = conn.prepareStatement(sql);

		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			emp = new Employee();
			emp.setEmpId(rs.getInt(1));
			emp.setEmpName(rs.getString("emp_name"));
			emp.setEmpEmail(rs.getString("emp_email"));
			emp.setEmpPhno(rs.getString("emp_phno"));
			emp.setEmpAddress(rs.getString(5));
			emp.setEmpDepartment(rs.getString(6));
			emp.setEmpDOJ(rs.getTimestamp(7));
			emp.setEmpUpdate(rs.getTimestamp(8));

			employees.add(emp);
		}
		return employees;
	}

	@Override
	public int updateEmployee(Employee employee) throws Exception {
		String sql = "update Employee set emp_name=?,emp_email=?,emp_phno=?,emp_address=?,emp_depatment=? where id=?";
		PreparedStatement ps= conn.prepareStatement(sql);
		ps.setString(1,employee.getEmpName());
		ps.setString(2,employee.getEmpEmail());
		ps.setString(3,employee.getEmpPhno());
		ps.setString(4, employee.getEmpAddress());
		
		ps.setString(5, employee.getEmpDepartment());
		ps.setInt(6, employee.getEmpId());
		
		int result = ps.executeUpdate();
		
		return result;
	}
}
