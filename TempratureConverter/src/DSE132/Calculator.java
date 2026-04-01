package DSE132;

import java.awt.EventQueue;
import java.text.DecimalFormat;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;


public class Calculator extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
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

	/**
	 * Create the frame.
	 */
	// 1
	double num1 = 0;
	double num2 = 0;
	double result = 0;
	double memory = 0.0;   
	String operator = "";
	boolean startNewNumber = true;  // 2

	// 3
	public Calculator() {
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 345, 402);
		contentPane = new JPanel();
		contentPane.setBackground(Color.DARK_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		// 4
		textField = new JTextField();
		textField.setHorizontalAlignment(SwingConstants.RIGHT);
		textField.setFont(new Font("Times New Roman", Font.BOLD, 24));
		textField.setBackground(new Color(225, 255, 255));
		textField.setBounds(10, 21, 308, 60);  
		contentPane.add(textField);


		
		// 5
		JButton btnMc = new JButton("MC");
		btnMc.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        memory = 0;
		    }
		});
		btnMc.setFont(new Font("Arial", Font.BOLD, 12));
		btnMc.setForeground(Color.DARK_GRAY);
		btnMc.setBackground(Color.LIGHT_GRAY);
		btnMc.setBounds(10, 96, 54, 43);
		contentPane.add(btnMc);
		
		// 5
		JButton btnMr = new JButton("MR");
		btnMr.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        textField.setText(String.valueOf(memory));
		        startNewNumber = true; 
		    }
		});
		btnMr.setFont(new Font("Arial", Font.BOLD, 12));
		btnMr.setForeground(Color.DARK_GRAY);
		btnMr.setBackground(Color.LIGHT_GRAY);
		btnMr.setBounds(74, 96, 54, 43);
		contentPane.add(btnMr);
		
		// 6
		JButton btnMmns = new JButton("M-");
		btnMmns.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        double current = Double.parseDouble(textField.getText());
		        memory -= current;
		        startNewNumber = true;
		    }
		});
		btnMmns.setFont(new Font("Tahoma", Font.BOLD, 12));
		btnMmns.setForeground(Color.DARK_GRAY);
		btnMmns.setBackground(Color.LIGHT_GRAY);
		btnMmns.setBounds(138, 96, 54, 43);
		contentPane.add(btnMmns);
		
		// 7
		JButton btnMpl = new JButton("M+");
		btnMpl.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        double current = Double.parseDouble(textField.getText());
		        memory += current;
		        startNewNumber = true;
		    }
		});
		btnMpl.setFont(new Font("Arial", Font.BOLD, 12));
		btnMpl.setForeground(Color.DARK_GRAY);
		btnMpl.setBackground(Color.LIGHT_GRAY);
		btnMpl.setBounds(204, 96, 54, 43);
		contentPane.add(btnMpl);
		
		// 8
		JButton btnOff = new JButton("OFF");
		btnOff.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        System.exit(0);
		    }
		});
		btnOff.setFont(new Font("Arial", Font.BOLD, 11));
		btnOff.setForeground(Color.DARK_GRAY);
		btnOff.setBackground(Color.LIGHT_GRAY);
		btnOff.setBounds(268, 96, 54, 43);
		contentPane.add(btnOff);
		
		// 9
		JButton btn7 = new JButton("7");
		btn7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				appendNumber("7");
			}
		});
		btn7.setFont(new Font("Arial", Font.BOLD, 18));
		btn7.setForeground(Color.DARK_GRAY);
		btn7.setBackground(Color.LIGHT_GRAY);
		btn7.setBounds(10, 150, 54, 43);
		contentPane.add(btn7);
		
		
		JButton btn8 = new JButton("8");
		btn8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				appendNumber("8");
			}
		});
		btn8.setFont(new Font("Arial", Font.BOLD, 18));
		btn8.setForeground(Color.DARK_GRAY);
		btn8.setBackground(Color.LIGHT_GRAY);
		btn8.setBounds(74, 150, 54, 43);
		contentPane.add(btn8);
		
		
		JButton btn9 = new JButton("9");
		btn9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				appendNumber("9");
			}
		});
		btn9.setFont(new Font("Arial", Font.BOLD, 18));
		btn9.setForeground(Color.DARK_GRAY);
		btn9.setBackground(Color.LIGHT_GRAY);
		btn9.setBounds(138, 150, 54, 43);
		contentPane.add(btn9);
		
		// 10
		JButton btnPlMns = new JButton("+/-");
		btnPlMns.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        double val = Double.parseDouble(textField.getText());
		        val = val * -1;
		        textField.setText(String.valueOf(val));
		    }
		});

		btnPlMns.setFont(new Font("Arial", Font.BOLD, 16));
		btnPlMns.setForeground(Color.DARK_GRAY);
		btnPlMns.setBackground(Color.LIGHT_GRAY);
		btnPlMns.setBounds(204, 150, 54, 43);
		contentPane.add(btnPlMns);
		
		// 11
		JButton btnCl = new JButton("C");
		btnCl.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        textField.setText("");
		        num1 = num2 = result = 0;
		        operator = "";
		        startNewNumber = true;
		    }
		});

		btnCl.setFont(new Font("Arial", Font.BOLD, 18));
		btnCl.setForeground(Color.DARK_GRAY);
		btnCl.setBackground(Color.LIGHT_GRAY);
		btnCl.setBounds(268, 150, 54, 43);
		contentPane.add(btnCl);
		
		// 9 number
		JButton btn3 = new JButton("3");
		btn3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				appendNumber("3");
			}
		});
		btn3.setFont(new Font("Arial", Font.BOLD, 18));
		btn3.setForeground(Color.DARK_GRAY);
		btn3.setBackground(Color.LIGHT_GRAY);
		btn3.setBounds(138, 258, 54, 43);
		contentPane.add(btn3);
		
		
		JButton btn2 = new JButton("2");
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				appendNumber("2");
			}
			});
		btn2.setFont(new Font("Arial", Font.BOLD, 18));
		btn2.setForeground(Color.DARK_GRAY);
		btn2.setBackground(Color.LIGHT_GRAY);
		btn2.setBounds(74, 258, 54, 43);
		contentPane.add(btn2);
		
		
		JButton btn1 = new JButton("1");
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				appendNumber("1");
			}	
		});
		btn1.setFont(new Font("Arial", Font.BOLD, 18));
		btn1.setForeground(Color.DARK_GRAY);
		btn1.setBackground(Color.LIGHT_GRAY);
		btn1.setBounds(10, 258, 54, 43);
		contentPane.add(btn1);
		
		
		JButton btn4 = new JButton("4");
		btn4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				appendNumber("4");
			}
		});
		btn4.setFont(new Font("Arial", Font.BOLD, 18));
		btn4.setForeground(Color.DARK_GRAY);
		btn4.setBackground(Color.LIGHT_GRAY);
		btn4.setBounds(10, 204, 54, 43);
		contentPane.add(btn4);
		
		
		JButton btn5 = new JButton("5");
		btn5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				appendNumber("5");
			}
		});
		btn5.setFont(new Font("Arial", Font.BOLD, 18));
		btn5.setForeground(Color.DARK_GRAY);
		btn5.setBackground(Color.LIGHT_GRAY);
		btn5.setBounds(74, 204, 54, 43);
		contentPane.add(btn5);
		
		
		JButton btn6 = new JButton("6");
		btn6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				appendNumber("6");
			}
		});
		btn6.setFont(new Font("Arial", Font.BOLD, 18));
		btn6.setForeground(Color.DARK_GRAY);
		btn6.setBackground(Color.LIGHT_GRAY);
		btn6.setBounds(138, 204, 54, 43);
		contentPane.add(btn6);
		
		// 12
		JButton btnPls = new JButton("+");
		btnPls.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        setOperator("+");
		    }
		});
		btnPls.setFont(new Font("Arial", Font.BOLD, 18));
		btnPls.setForeground(Color.DARK_GRAY);
		btnPls.setBackground(Color.LIGHT_GRAY);
		btnPls.setBounds(204, 255, 54, 97);
		contentPane.add(btnPls);
		
		// 13
		JButton btnModul = new JButton("%");
		btnModul.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        double current = Double.parseDouble(textField.getText());
		        // 14
		        switch (operator) {
		            case "+":
		            case "-":
		            case "*":
		            case "/":  
		                current = num1 * current / 100;
		               
		                break;
            
		                //15
		            default:
		              
		                current = current / 100;
		        }
		        //16
		        textField.setText(String.valueOf(current));
		        startNewNumber = true;
		    }
		});
		btnModul.setFont(new Font("Arial", Font.BOLD, 18));
		btnModul.setForeground(Color.DARK_GRAY);
		btnModul.setBackground(Color.LIGHT_GRAY);
		btnModul.setBounds(268, 204, 54, 43);
		contentPane.add(btnModul);
		
		
		// 17
		JButton btnDiv = new JButton("/");
		btnDiv.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        setOperator("/");
		    }
		});
		btnDiv.setFont(new Font("Arial", Font.BOLD, 18));
		btnDiv.setForeground(Color.DARK_GRAY);
		btnDiv.setBackground(Color.LIGHT_GRAY);
		btnDiv.setBounds(268, 258, 54, 43);
		contentPane.add(btnDiv);
		
		// 18
		JButton btnEql = new JButton("=");
		btnEql.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        num2 = Double.parseDouble(textField.getText());

		        switch (operator) {
		            case "+": result = num1 + num2; break;
		            case "-": result = num1 - num2; break;
		            case "*": result = num1 * num2; break;
		            case "/":
		                if (num2 == 0) {
		                    textField.setText("Error");
		                    return;
		                }
		                result = num1 / num2;
		                break;
		        }
		        
		        DecimalFormat df = new DecimalFormat("0.##########");
		        textField.setText(df.format(result));
		        startNewNumber = true;
		    }		    		    
		});

		btnEql.setFont(new Font("Arial", Font.BOLD, 18));
		btnEql.setForeground(Color.DARK_GRAY);
		btnEql.setBackground(Color.LIGHT_GRAY);
		btnEql.setBounds(138, 309, 54, 43);
		contentPane.add(btnEql);
		
		//19
		JButton btnDot = new JButton(".");
		btnDot.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 if (!textField.getText().contains(".")) {
			            textField.setText(textField.getText() + ".");
			        }
			}
		});
		btnDot.setFont(new Font("Arial", Font.BOLD, 18));
		btnDot.setForeground(Color.DARK_GRAY);
		btnDot.setBackground(Color.LIGHT_GRAY);
		btnDot.setBounds(74, 309, 54, 43);
		contentPane.add(btnDot);
		
		// 9 number
		JButton btnZro = new JButton("0");
		btnZro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				appendNumber("0");
			}
		});
		btnZro.setFont(new Font("Arial", Font.BOLD, 18));
		btnZro.setForeground(Color.DARK_GRAY);
		btnZro.setBackground(Color.LIGHT_GRAY);
		btnZro.setBounds(10, 309, 54, 43);
		contentPane.add(btnZro);
		
		// 20
		JButton btnMulti = new JButton("*");
		btnMulti.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        setOperator("*");
		    }
		});
		btnMulti.setFont(new Font("Arial", Font.BOLD, 18));
		btnMulti.setForeground(Color.DARK_GRAY);
		btnMulti.setBackground(Color.LIGHT_GRAY);
		btnMulti.setBounds(204, 204, 54, 43);
		contentPane.add(btnMulti);
		
		// 21
		JButton btnMnus = new JButton("-");
		btnMnus.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        setOperator("-");
		    }
		});
		btnMnus.setFont(new Font("Arial", Font.BOLD, 18));
		btnMnus.setForeground(Color.DARK_GRAY);
		btnMnus.setBackground(Color.LIGHT_GRAY);
		btnMnus.setBounds(268, 309, 54, 43);
		contentPane.add(btnMnus);
		
		
	}
	// 22
	private void appendNumber(String num) {
	    if (startNewNumber) {
	        textField.setText(num);   
	        startNewNumber = false;
	    } else {
	        textField.setText(textField.getText() + num);  
	    }
	}

	//23
	private void setOperator(String op) {
	    num1 = Double.parseDouble(textField.getText());
	    operator = op;
	    startNewNumber = true;
	}

}
