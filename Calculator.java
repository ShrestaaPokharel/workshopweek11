package project;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Calculator extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Calculator frame = new Calculator();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Calculator() {

		setTitle("Simple Calculator");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel panel_4 = new JPanel();
		contentPane.add(panel_4, BorderLayout.CENTER);
		panel_4.setLayout(null);

		JLabel lbl1 = new JLabel("Number 1");
		lbl1.setBounds(50, 45, 72, 13);
		panel_4.add(lbl1);

		textField = new JTextField();
		textField.setBounds(228, 42, 96, 20);
		panel_4.add(textField);

		JLabel lbl2 = new JLabel("Number 2");
		lbl2.setBounds(50, 79, 72, 13);
		panel_4.add(lbl2);

		textField_1 = new JTextField();
		textField_1.setBounds(228, 76, 96, 20);
		panel_4.add(textField_1);

		JLabel lbl3 = new JLabel("Calculate");
		lbl3.setBounds(50, 119, 72, 13);
		panel_4.add(lbl3);

		String operations[] = { "+", "-", "*", "/" };

		JComboBox<String> comboBox = new JComboBox<>(operations);
		comboBox.setBounds(228, 115, 96, 22);
		panel_4.add(comboBox);

		JLabel lbl4 = new JLabel("Output");
		lbl4.setBounds(50, 165, 44, 13);
		panel_4.add(lbl4);

		textField_2 = new JTextField();
		textField_2.setBounds(228, 162, 96, 20);
		textField_2.setEditable(false);
		panel_4.add(textField_2);

		JButton btnCalculate = new JButton("Calculate");

		btnCalculate.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				double num1 = Double.parseDouble(textField.getText());
				double num2 = Double.parseDouble(textField_1.getText());

				String operator = comboBox.getSelectedItem().toString();

				double result = 0;

				if(operator.equals("+")) {
					result = num1 + num2;
				}

				else if(operator.equals("-")) {
					result = num1 - num2;
				}

				else if(operator.equals("*")) {
					result = num1 * num2;
				}

				else if(operator.equals("/")) {
					result = num1 / num2;
				}

				textField_2.setText(String.valueOf(result));

			}
		});

		btnCalculate.setBounds(140, 210, 120, 25);
		panel_4.add(btnCalculate);

	}
}