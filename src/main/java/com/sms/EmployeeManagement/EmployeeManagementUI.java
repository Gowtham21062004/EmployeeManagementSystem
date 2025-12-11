package com.sms.EmployeeManagement;

import javax.swing.*;
import java.awt.*;

public class EmployeeManagementUI extends JFrame {

	JTextField txtName, txtSalary, txtEmail;
	EmployeeDOA dao = new EmployeeDOA();

	public EmployeeManagementUI() {

		setTitle("Employee Management System");
		setSize(550, 420);
		setLayout(null);
		getContentPane().setBackground(new Color(230, 245, 255));

		// HEADER PANEL
		JPanel header = new JPanel();
		header.setBackground(new Color(0, 102, 204));
		header.setBounds(0, 0, 550, 60);
		JLabel title = new JLabel("Employee Management System");
		title.setForeground(Color.WHITE);
		title.setFont(new Font("Arial", Font.BOLD, 22));
		header.add(title);
		add(header);

		JLabel l2 = new JLabel("Name:");
		l2.setBounds(50, 90, 100, 30);
		add(l2);

		txtName = new JTextField();
		txtName.setBounds(150, 90, 250, 30);
		add(txtName);

		JLabel l3 = new JLabel("Salary:");
		l3.setBounds(50, 140, 100, 30);
		add(l3);

		txtSalary = new JTextField();
		txtSalary.setBounds(150, 140, 250, 30);
		add(txtSalary);

		JLabel l4 = new JLabel("Email:");
		l4.setBounds(50, 190, 100, 30);
		add(l4);

		txtEmail = new JTextField();
		txtEmail.setBounds(150, 190, 250, 30);
		add(txtEmail);

		// BUTTONS
		JButton btnAdd = new JButton("Add");
		btnAdd.setBounds(30, 270, 100, 35);
		btnAdd.setBackground(new Color(46, 204, 113));
		btnAdd.setForeground(Color.WHITE);
		add(btnAdd);

		JButton btnUpdate = new JButton("Update");
		btnUpdate.setBounds(140, 270, 100, 35);
		btnUpdate.setBackground(new Color(52, 152, 219));
		btnUpdate.setForeground(Color.WHITE);
		add(btnUpdate);

		JButton btnDelete = new JButton("Delete");
		btnDelete.setBounds(250, 270, 100, 35);
		btnDelete.setBackground(new Color(231, 76, 60));
		btnDelete.setForeground(Color.WHITE);
		add(btnDelete);

		JButton btnGet = new JButton("Get");
		btnGet.setBounds(360, 270, 100, 35);
		btnGet.setBackground(new Color(155, 89, 182));
		btnGet.setForeground(Color.WHITE);
		add(btnGet);

		// ADD Button
		btnAdd.addActionListener(e -> {
			Employee emp = new Employee(txtName.getText(), Integer.parseInt(txtSalary.getText()), txtEmail.getText());
			dao.save(emp);
			JOptionPane.showMessageDialog(null, "Employee Added!");
		});

		// UPDATE Button
		// === UPDATE WITH PREVIEW ===
		btnUpdate.addActionListener(e -> {
			String inputId = JOptionPane.showInputDialog("Enter Employee ID to Update:");

			if (inputId == null)
				return;

			int id = Integer.parseInt(inputId);
			Employee existing = dao.getById(id);

			if (existing != null) {

				// Ask NEW values directly in dialog boxes
				String newName = JOptionPane.showInputDialog("Enter New Name:", existing.getName());
				String newSalary = JOptionPane.showInputDialog("Enter New Salary:", existing.getSalary());
				String newEmail = JOptionPane.showInputDialog("Enter New Email:", existing.getEmail());

				// If user cancelled any field, stop
				if (newName == null || newSalary == null || newEmail == null)
					return;

				// Update object
				existing.setName(newName);
				existing.setSalary(Integer.parseInt(newSalary));
				existing.setEmail(newEmail);

				// Save to database
				dao.update(existing);

				JOptionPane.showMessageDialog(null, "Employee Updated Successfully!");
			} else {
				JOptionPane.showMessageDialog(null, "Employee Not Found!");
			}
		});

		// DELETE Button
		btnDelete.addActionListener(e -> {
			String inputId = JOptionPane.showInputDialog("Enter Employee ID to Delete:");

			if (inputId == null)
				return;

			int id = Integer.parseInt(inputId);
			Employee existing = dao.getById(id);

			if (existing != null) {
				dao.delete(existing);
				JOptionPane.showMessageDialog(null, "Employee Deleted!");
			} else {
				JOptionPane.showMessageDialog(null, "Employee Not Found!");
			}
		});

		// GET Button
		btnGet.addActionListener(e -> {
			String inputId = JOptionPane.showInputDialog("Enter Employee ID to Fetch:");

			if (inputId == null)
				return;

			int id = Integer.parseInt(inputId);
			Employee emp = dao.getById(id);

			if (emp != null) {
				txtName.setText(emp.getName());
				txtSalary.setText(String.valueOf(emp.getSalary()));
				txtEmail.setText(emp.getEmail());
			} else {
				JOptionPane.showMessageDialog(null, "Employee Not Found!");
			}
		});

		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setVisible(true);
	}

	public static void main(String[] args) {
		new EmployeeManagementUI();
	}
}