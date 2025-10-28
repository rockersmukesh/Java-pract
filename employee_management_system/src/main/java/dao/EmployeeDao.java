package dao;

import java.util.List;

import entity.Employee;

public interface EmployeeDao {
	public int insertEmp(Employee employee) throws Exception;
	
	public List<Employee> getAllEmployees() throws Exception;
	
	public int updateEmployee(Employee employee) throws Exception;
}
