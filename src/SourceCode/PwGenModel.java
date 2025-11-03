package SourceCode;

public class PwGenModel {

	private int mPwLength;
	private boolean mOnlyLowerCase;
	private boolean mOnlyUpperCase;
	private boolean mLowerAndUpperCase;
	private boolean mWithNumbers;
	private boolean mSpecialChars;
	
	public PwGenModel(int pwLength) {
		this.setPwLength(pwLength);
		this.setOnlyLowerCase(true);
		this.setOnlyUpperCase(false);
		this.setLowerAndUpperCase(false);
		this.setWithNumbers(false);
		this.setSpecialChars(false);
	}
	
	public void setPwLength(int lengthValue) {
		this.mPwLength = lengthValue;
	}
	
	public int getPwLength() {
		return this.mPwLength;
	}
	
	public void setOnlyLowerCase(boolean value) {
	    this.mOnlyLowerCase = value;
	}

	public boolean getOnlyLowerCase() {
	    return this.mOnlyLowerCase;
	}

	public void setOnlyUpperCase(boolean value) {
	    this.mOnlyUpperCase = value;
	}

	public boolean getOnlyUpperCase() {
	    return this.mOnlyUpperCase;
	}

	public void setLowerAndUpperCase(boolean value) {
	    this.mLowerAndUpperCase = value;
	}

	public boolean getLowerAndUpperCase() {
	    return this.mLowerAndUpperCase;
	}

	public void setWithNumbers(boolean value) {
	    this.mWithNumbers = value;
	}

	public boolean getWithNumbers() {
	    return this.mWithNumbers;
	}

	public void setSpecialChars(boolean value) {
	    this.mSpecialChars = value;
	}

	public boolean getSpecialChars() {
	    return this.mSpecialChars;
	}
	
}
