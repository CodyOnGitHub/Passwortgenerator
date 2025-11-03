package SourceCode;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PwGenController {
	
	private PwGenView viewProgram;
	String newPassword = "";
	PwGenModel generationModel;
	
	public void startProgram() {
		viewProgram = new PwGenView(this);
		generationModel = new PwGenModel(viewProgram.lengthSlider.getValue());
	}
	
	public void genPassword() {
		newPassword = "";
		int lettersID = 4;
		List<Integer> listOfSettings = new ArrayList<Integer>();
		int choosenKindOfChar;
		
		if(generationModel.getOnlyLowerCase()) {
			lettersID = 0;
		}else if(generationModel.getOnlyUpperCase()) {
			lettersID = 1;
		}else if(generationModel.getLowerAndUpperCase()) {
			lettersID = 2;
		}else {
			System.out.println("fehler");
			System.exit(0);
		}
		listOfSettings.add(lettersID);
		if(generationModel.getWithNumbers()) {
			listOfSettings.add(2);
		}
		if(generationModel.getSpecialChars()){
			listOfSettings.add(3);
		}
		
		System.out.println("List size: "+listOfSettings.size());
		for(int i=0; i<generationModel.getPwLength(); i++ ) {
			if(listOfSettings.size() == 1) {
				choosenKindOfChar = 0;
				
			}else {
				choosenKindOfChar = (int)(Math.random() * (listOfSettings.size()));
			}
			
//			System.out.println("index: " + choosenKindOfChar + ", Wert: " + listOfSettings.get(choosenKindOfChar));
			
			if(choosenKindOfChar == 0) {
				newPassword += generateLetter(listOfSettings.get(choosenKindOfChar));
			} else if(listOfSettings.get(choosenKindOfChar) == 2) {
				newPassword+= generateNumber();
				
			} else {
				newPassword+= generateSpecialChar();
			}
			
			
		}
		
		viewProgram.newPw = newPassword;
		viewProgram.UpdateView();
//		if(lettersID != 4) {
//			System.out.println("LetterID: "+lettersID);
//		}
		
		

		
		
	}
	
	public char generateLetter(int index) {
		char output = 'a';
		
	    Random r = new Random();

	    String alphabetLower = "abcdefghijklmnopqrstuvwxyz";
	    String alphabetUpper = alphabetLower.toUpperCase();
	    String alphabetLowerAndUpper = alphabetLower+alphabetUpper;
		
		
		if(index == 0) {
			output = alphabetLower.charAt(r.nextInt(alphabetLower.length()));
		}else if(index==1) {
			output = alphabetUpper.charAt(r.nextInt(alphabetUpper.length()));
		}else {
			output = alphabetLowerAndUpper.charAt(r.nextInt(alphabetLowerAndUpper.length())); 
		}
		
		return output;
		
	}
	
	public char generateNumber() {
		char output = 'a';
		
	    Random r = new Random();

	    String numbers = "0123456789";

		output = numbers.charAt(r.nextInt(numbers.length()));

		return output;
		
	}
	
	public char generateSpecialChar(){
		char output = 'a';
		
	    Random r = new Random();

	    String numbers = "!\"#$%&'()*+,-./:;<=>?@[\\]^_`{|}~";

		output = numbers.charAt(r.nextInt(numbers.length()));

		return output;
	}
	
	public void setNumberSetting(boolean value) {
		generationModel.setWithNumbers(value);
	}
	
	public void setSpecialCharSetting(boolean value) {
		generationModel.setSpecialChars(value);
	}
	
	public void setLetterSettings(String kind) {
		
		if(kind == "only lower case") {
			generationModel.setOnlyLowerCase(true);
			generationModel.setOnlyUpperCase(false);
			generationModel.setLowerAndUpperCase(false);
			
		}else if(kind == "only upper case") {
			generationModel.setOnlyLowerCase(false);
			generationModel.setOnlyUpperCase(true);
			generationModel.setLowerAndUpperCase(false);
			
		}else if(kind == "lower and upper case") {
			generationModel.setOnlyLowerCase(false);
			generationModel.setOnlyUpperCase(false);
			generationModel.setLowerAndUpperCase(true);
		}
		
	}
	
	public void setPasswordLength(int value) {
		generationModel.setPwLength(value);
		
	}
	
	public void copyToClipboard(String text) {
	    Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
	    StringSelection data = new StringSelection(text);
	    cb.setContents(data, null);
	}

}
