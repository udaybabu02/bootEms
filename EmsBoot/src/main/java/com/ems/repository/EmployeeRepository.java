package com.ems.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ems.model.Employee;
import java.util.List;
import java.util.Optional;


@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	public Optional<Employee> findByEmailAndPassword(String email, String password);
	public Optional<Employee> findByEmail(String email);

}
