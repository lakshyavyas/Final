package com.lakshya;


public abstract class  Employee{
	
	protected String name;
	protected String address;
	protected int age;
	protected String gender;
	protected int basicSalary;
 ///NEED TO BE OVERIDE
	
	abstract float totalSalary();
	String stringBuffer() {
	StringBuffer buffer=new StringBuffer("Name\n");
	buffer.append(name);
	buffer.append("address\n");
	buffer.append(address);
	buffer.append("age\n");
	buffer.append(age);
	buffer.append("Gender\n");
	buffer.append(gender);
	buffer.append("basicSalary\n");
	buffer.append(basicSalary);
	return buffer.toString();
	};
	
	
  public Employee(String name,String address,int age,String gender,int basicSalary){
	  setName(name);
	  
	  setAddress(address);
	  
	  
	  setAge(age);
	  setGender(gender);
	  setBasicSalary(basicSalary);
	  
	  
  }
  
  
  //NAME
  public String getName() {
	return name;
  }
  public void setName(String name) {
	  if(name ==null||name.equals("")) {
		  return;
  }
	  this.name=name;}
  
  //ADDRESS
  public String getAddress() {
	return address;
  }
  public void setAddress(String address) {
	this.address = address;
  }
  
  //AGE
  public int getAge() {
	return age;
  }
  public void setAge(int age) {
	  if (age<20||age>65) {
		  return;
	  } 
	this.age = age;
  }
  
  
  
  //GENDER
  
  public String getGender() {
	return gender;
  }
  public void setGender(String gender) {
	  
//	  if(gender!="M"||gender!="F"||gender!="T"){return;}
	  
	this.gender = gender;
  }
  
  
  //Salary
  
  public int getBasicSalary() {
	return basicSalary;
  }
  public void setBasicSalary(int basicSalary) {
//	  if(basicSalary<5000) {return;}
	this.basicSalary = basicSalary;
  }
  
 

};
//MANAGER
class Manager extends Employee{
	
	protected float HRA;
	
	protected Manager(String Name,String address,int age,String gender,int basicSalary,float HRA ){
		super(Name,address,age,gender,basicSalary);
		
		//Employee(Name,address,age,gender,basicSalary);
		this.HRA=HRA;
	}
	
	
	
	public String getName() {
		return name;
	}
	@Override
	public float totalSalary(){
			return HRA+basicSalary;}
	
	String stringBuffer(){
		StringBuffer buffer=new StringBuffer(super.stringBuffer());
		buffer.append("HRA\n");
		buffer.append(HRA);
		return buffer.toString();
		
	}
	
};
//SALESPERSON

class SalesPerson extends Employee{
	
	
	protected float commission;
	SalesPerson(String Name,String address,int age,String gender,int basicSalary,float commission){
		super(Name,address,age,gender,basicSalary);
		
		
		this.commission=commission;
	}
	
	
	
	
	@Override
	float totalSalary() {
		return commission+basicSalary;
	}
	String stringBuffer(){
		StringBuffer buffer=new StringBuffer(super.stringBuffer());
		buffer.append("commission\n");
		buffer.append(commission);
		return buffer.toString();
		
	}
	
	
	
	
	
	
	
};
//ENGINEERSS

class Engineer extends Employee{
	protected float overtime;
	
	Engineer(String Name,String address,int age,String gender,int basicSalary,float overtime){
		super(Name,address,age,gender,basicSalary);
		this.overtime=overtime;
	}
		
		@Override
		float totalSalary() {
			return basicSalary+overtime;
		}
		
		String stringBuffer(){
			StringBuffer buffer=new StringBuffer(super.stringBuffer());
			buffer.append("Overtime\n");
			buffer.append(overtime);
			return buffer.toString();
			
		}
		
};










