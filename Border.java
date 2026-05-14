package project;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Border extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Border frame = new Border();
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
	public Border() {
		setTitle("Border");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.DARK_GRAY);
		contentPane.add(panel, BorderLayout.NORTH);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(Color.DARK_GRAY);
		contentPane.add(panel_1, BorderLayout.WEST);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(Color.DARK_GRAY);
		contentPane.add(panel_2, BorderLayout.SOUTH);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBackground(Color.DARK_GRAY);
		contentPane.add(panel_3, BorderLayout.EAST);
		
		JPanel panel_4 = new JPanel();
		panel_4.setBackground(Color.GRAY);
		contentPane.add(panel_4, BorderLayout.CENTER);
		panel_4.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Name");
		lblNewLabel.setBounds(48, 46, 74, 22);
		panel_4.add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(179, 48, 96, 18);
		panel_4.add(textField);
		textField.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("LastName");
		lblNewLabel_1.setBounds(48, 85, 74, 13);
		panel_4.add(lblNewLabel_1);
		
		textField_1 = new JTextField();
		textField_1.setBounds(179, 82, 96, 18);
		panel_4.add(textField_1);
		textField_1.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Address");
		lblNewLabel_2.setBounds(48, 119, 74, 13);
		panel_4.add(lblNewLabel_2);
		
		textField_2 = new JTextField();
		textField_2.setBounds(179, 119, 96, 18);
		panel_4.add(textField_2);
		textField_2.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("PhoneNumber");
		lblNewLabel_3.setBounds(48, 152, 74, 13);
		panel_4.add(lblNewLabel_3);
		
		textField_3 = new JTextField();
		textField_3.setBounds(179, 147, 96, 18);
		panel_4.add(textField_3);
		textField_3.setColumns(10);
		
		JButton btnNewButton = new JButton("Login");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String Name = textField.getText().toLowerCase();
				String LastName = textField_1.getText().toLowerCase();
				String Address = textField_2.getText().toLowerCase();
				String PhoneNumber = textField_3.getText().toLowerCase();
				
				if(Name.isEmpty() || LastName.isEmpty() || Address.isEmpty() || PhoneNumber.isEmpty()) {
					JOptionPane.showConfirmDialog(null, "file is em,pty");
				}
				
		
				
			}
		});
		btnNewButton.setBounds(103, 191, 84, 20);
		panel_4.add(btnNewButton);

	}

}
