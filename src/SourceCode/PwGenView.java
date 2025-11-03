package SourceCode;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class PwGenView extends JFrame {
	
	private JLabel headLine;
	
	private JLabel sliderHeader;
	JSlider lengthSlider;
	private JLabel lengthValue;
	
	private String[] letters = {"only lower case", "only upper case" , "lower and upper case"};
	private JComboBox<String> letterList = new JComboBox<>(letters);
	
	private JCheckBox numbers;
	private JCheckBox specialChars;
	
	private JButton genButton;
	private JButton copyButton;
	private JLabel pw;
	
	String newPw = "";
	
	@SuppressWarnings("deprecation")
	public PwGenView(PwGenController controller){
		this.setTitle("Password Generator");
		this.setSize(900, 900);
		this.setLocation(430, 100);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setResizable(false);
		
		headLine = new JLabel("Password Generator", SwingConstants.CENTER);
		
		sliderHeader = new JLabel("password length");
		
		lengthSlider = new JSlider();
		lengthSlider.setMinimum(12);
		lengthSlider.setMaximum(100);
		lengthSlider.addChangeListener(new ChangeListener() {
			
			@Override
			public void stateChanged(ChangeEvent e) {
				// TODO Auto-generated method stub
				controller.setPasswordLength(lengthSlider.getValue());
				lengthValue.setText("password length: "+lengthSlider.getValue());
				
				
			}
		});
		lengthValue = new JLabel("password length: "+lengthSlider.getValue());	
		
		
		letterList.setSelectedIndex(0);
		letterList.addActionListener(new ActionListener() { 
            @Override 
            public void actionPerformed(ActionEvent e) { 
                String selectedItem = (String) letterList.getSelectedItem(); 
                controller.setLetterSettings(selectedItem);
            	
            } 
        });
		
		numbers = new JCheckBox();
		numbers.setLabel("with numbers");
		this.numbers.addChangeListener(new ChangeListener() {
			
			@Override
			public void stateChanged(ChangeEvent e) {
				// TODO Auto-generated method stub
				controller.setNumberSetting(numbers.isSelected());
				
			}
		});
		
		specialChars = new JCheckBox();
		specialChars.setLabel("with special chars");
		this.specialChars.addChangeListener(new ChangeListener() {
			
			@Override
			public void stateChanged(ChangeEvent e) {
				// TODO Auto-generated method stub
				controller.setSpecialCharSetting(specialChars.isSelected());
				
			}
		});
		
		this.genButton = new JButton("generate password");
		this.genButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				controller.genPassword();
				pw.setText("Password: "+newPw);
			}
		});
		
		this.copyButton = new JButton("copy to clipboard");
		this.copyButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				controller.copyToClipboard(newPw);
				pw.setText("Password: COPIED!!");
			}
		});
		
		pw = new JLabel("Password: "+newPw, SwingConstants.CENTER);
		
        // Add the combo box to the frame 
		this.setLayout(new GridLayout(10, 1, 60, 60));
		this.getContentPane().add(headLine);
		this.getContentPane().add(sliderHeader);
		this.getContentPane().add(lengthSlider);
		this.getContentPane().add(lengthValue);
		this.getContentPane().add(letterList);
		this.getContentPane().add(numbers);
		this.getContentPane().add(specialChars);
		this.getContentPane().add(genButton);
		this.getContentPane().add(pw);
		this.getContentPane().add(copyButton);
		
         
        // Set the frame visibility 
		this.setVisible(true); 
	}
	
	public void UpdateView() {
        // Add the combo box to the frame 
		SwingUtilities.updateComponentTreeUI(this);
		System.out.println(newPw);
	    this.revalidate();
	    this.repaint();
	}
}
