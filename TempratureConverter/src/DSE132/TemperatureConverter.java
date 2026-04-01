package DSE132;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.ActiveEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.FlowLayout;
import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.SystemColor;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.DefaultComboBoxModel;
import java.awt.Button;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;


public class TemperatureConverter extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textIn;
	private JTextField textOut;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TemperatureConverter frame = new TemperatureConverter();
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
	// 1
	public TemperatureConverter() {
		setResizable(false);
		setTitle("Temperature Converter");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(100, 180, 225));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		//2
		JComboBox comboBoxIn = new JComboBox();
		comboBoxIn.setBackground(new Color(192, 200, 225));
		comboBoxIn.setBounds(10, 64, 110, 30);
		comboBoxIn.setFont(new Font("Times New Roman", Font.BOLD, 18));
		comboBoxIn.setModel(new DefaultComboBoxModel(new String[] {"Celsius", "Fahrenheit", "Kelvin"}));
		comboBoxIn.setSelectedIndex(0);
		comboBoxIn.setToolTipText("");
		comboBoxIn.setMaximumRowCount(5);
		contentPane.add(comboBoxIn);
		
		//3
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 434, 53);
		panel.setForeground(new Color(0, 0, 0));
		panel.setToolTipText("");
		panel.setBackground(new Color(110, 210, 255));
		FlowLayout flowLayout = (FlowLayout) panel.getLayout();
		flowLayout.setHgap(100);
		flowLayout.setVgap(10);
		contentPane.add(panel);
		
		//4
		JLabel lblNewLabel = new JLabel("Temperature Converter");
		lblNewLabel.setForeground(SystemColor.text);
		lblNewLabel.setFont(new Font("Times New Roman", Font.BOLD, 28));
		panel.add(lblNewLabel);
		
		//5
		JComboBox comboBoxOut = new JComboBox();
		comboBoxOut.setBackground(new Color(192, 200, 225));
		comboBoxOut.setBounds(10, 184, 110, 30);
		comboBoxOut.setFont(new Font("Times New Roman", Font.BOLD, 18));
		comboBoxOut.setModel(new DefaultComboBoxModel(new String[] {"Celsius", "Fahrenheit", "Kelvin"}));
		comboBoxOut.setMaximumRowCount(5);
		contentPane.add(comboBoxOut);
		
		//6
		textIn = new JTextField();
		textIn.setBounds(160, 65, 250, 32);
		contentPane.add(textIn);
		textIn.setColumns(10);
		
		//7
		textOut = new JTextField();
		textOut.setBounds(160, 180, 250, 30);
		textOut.setColumns(10);
		contentPane.add(textOut);
		
		//8
		JButton BtnCon = new JButton("Convert");
		BtnCon.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					//9
		            double input = Double.parseDouble(textIn.getText());

		            String from = comboBoxIn.getSelectedItem().toString();
		            String to = comboBoxOut.getSelectedItem().toString();

		            double result = 0;

		            // 10
		            if (from.equals("Celsius") && to.equals("Fahrenheit")) {
		                result = (input * 9/5) + 32;
		            } else if (from.equals("Celsius") && to.equals("Kelvin")) {
		                result = input + 273.15;
		            } else if (from.equals("Celsius") && to.equals("Celsius")) {
		                result = input;
		            }

		            // 11
		            else if (from.equals("Fahrenheit") && to.equals("Celsius")) {
		                result = (input - 32) * 5/9;
		            } else if (from.equals("Fahrenheit") && to.equals("Kelvin")) {
		                result = (input - 32) * 5/9 + 273.15;
		            } else if (from.equals("Fahrenheit") && to.equals("Fahrenheit")) {
		                result = input;
		            }

		            // 12
		            else if (from.equals("Kelvin") && to.equals("Celsius")) {
		                result = input - 273.15;
		            } else if (from.equals("Kelvin") && to.equals("Fahrenheit")) {
		                result = (input - 273.15) * 9/5 + 32;
		            } else if (from.equals("Kelvin") && to.equals("Kelvin")) {
		                result = input;
		            }

		            // 13
		            textOut.setText(String.format("%.2f", result));

		            // 14
				} catch (Exception ex) {
		            JOptionPane.showMessageDialog(null,
		                "Please enter a valid number!",
		                "Invalid Input",
		                JOptionPane.ERROR_MESSAGE
		                );
		        }
		    }
		});
		
		
		// 15
		BtnCon.setBounds(160, 129, 115, 25);
		BtnCon.setForeground(Color.DARK_GRAY);
		BtnCon.setBackground(new Color(192, 200, 225));
		BtnCon.setFont(new Font("Arial Black", Font.PLAIN, 18));
		contentPane.add(BtnCon);
		
		// 16
		JButton BtnCle = new JButton("Clear");
		BtnCle.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 	textIn.setText("");    
			        textOut.setText("");   
			        textIn.requestFocus(); 
			}
		});
		
		BtnCle.setBounds(295, 129, 115, 25);
		BtnCle.setForeground(Color.DARK_GRAY);
		BtnCle.setBackground(new Color(192, 200, 225));
		BtnCle.setFont(new Font("Arial Black", Font.PLAIN, 18));
		contentPane.add(BtnCle);
		
		//17
		JButton btnExit = new JButton("Exit");
		btnExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);   
			}
		});
		btnExit.setForeground(Color.DARK_GRAY);
		btnExit.setFont(new Font("Arial Black", Font.PLAIN, 18));
		btnExit.setBackground(new Color(192, 200, 225));
		btnExit.setBounds(295, 221, 115, 25);
		contentPane.add(btnExit);

	}
	}
