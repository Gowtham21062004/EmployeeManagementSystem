package com.sms.EmployeeManagement;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class EmployeeDOA {

	SessionFactory factory;

	public EmployeeDOA() {
		factory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Employee.class)
				.buildSessionFactory();
	}

	// SAVE
	public void save(Employee emp) {
		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();

		session.save(emp);

		tx.commit();
		session.close();
	}

	// UPDATE
	public void update(Employee emp) {
		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();

		session.update(emp);

		tx.commit();
		session.close();
	}

	// DELETE
	public void delete(Employee emp) {
		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();

		session.delete(emp);

		tx.commit();
		session.close();
	}

	// GET BY ID
	public Employee getById(int id) {
		Session session = factory.openSession();
		Employee emp = session.get(Employee.class, id);
		session.close();
		return emp;
	}

	// LIST ALL (not used but kept)
	public List<Employee> listAll() {
		Session session = factory.openSession();
		List<Employee> list = session.createQuery("from Employee", Employee.class).list();
		session.close();
		return list;
	}
}
