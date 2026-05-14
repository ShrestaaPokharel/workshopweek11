package project;

import java.awt.EventQueue;
import javax.swing.JOptionPane;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					login frame = new login();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public login() {
		setTitle("Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("UserName");
		lblNewLabel.setBounds(74, 44, 64, 18);
		contentPane.add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(199, 44, 96, 18);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(74, 100, 64, 18);
		contentPane.add(lblNewLabel_1);
		
		textField_1 = new JTextField();
		textField_1.setBounds(199, 100, 96, 18);
		contentPane.add(textField_1);
		textField_1.setColumns(10);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String UserName = textField.getText().toLowerCase();
				String Password = textField.getText().toLowerCase();
				
				if(UserName.isEmpty() || Password.isEmpty()) {
					JOptionPane.showConfirmDialog(null, "username or password cannot be empty");
				}
				
				if(UserName.equalsIgnoreCase("admin") && Password.equalsIgnoreCase("admin")) {
					JOptionPane.showConfirmDialog(null, "Login Sucessfully");
				}
				else {
					JOptionPane.showConfirmDialog(null, "username or password not matched");
				}
			}
		});
		btnNewButton.setBounds(116, 175, 84, 20);
		contentPane.add(btnNewButton);

	}
}
