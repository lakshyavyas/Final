package com.lakshya;



public class Main {
	

	public static void main(String []args) {
//		Employe refOfEmpArr[]=new Employe[100];
		LinkedList objList=new LinkedList(); 
		int choice ;int subChoice;
		final int ADD=1;
		final int Display=2;
		final int Sort=3;
		final int ADD_Man=1;
		final int ADD_Enginers=2;
		final int ADD_SalesMan=3;
	int basicSalary; int age; String address;String Name;
	String gender;
	 int count=0;
		do{ System.out.print("Enter the choice\n"
				+ "1)ADD\n"
				+ "2)Display\n"
				+ "3)Sort");
			choice=ConsoleInput.getInt();		
			switch(choice) {
			case ADD:
				do {
					System.out.print("Enter thechoice\n"
							+ "1)Manager\n"
							+ "2)Enginers\n"
							+ "3)SalesMan");
					subChoice=ConsoleInput.getInt();
					if(subChoice==4) {
						break;
					}
					System.out.println("Enter the name\n");
					Name=ConsoleInput.getString();
					System.out.println("Enter the Addreass\n");
					address=ConsoleInput.getString();
					System.out.println("Enter the age\n");
					 age=ConsoleInput.getInt();
					System.out.println("Enter the gender\n");
					 gender=ConsoleInput.getString();
					System.out.println("Enter the basicSalary\n");
					 basicSalary=ConsoleInput.getInt();
					
					switch(subChoice) {
					
					case ADD_Man:
						//Emp_ADD();
						System.out.print("Enter the HRA");
						float HRA=ConsoleInput.getFloat();
//						Manager(String Name,String address,int age,String gender,int basicSalary,float HRA )
						
						Manager objManager=new Manager(Name, address, age, gender,basicSalary, HRA );
						objList.ADD(objManager);
						count++;
						break;
					case ADD_Enginers:
						System.out.print("Enter the OVERTIME");
						float ot=ConsoleInput.getFloat();	
						Engineer objEngineer=new Engineer(Name, address, age, gender,basicSalary, ot );
						objList.ADD(objEngineer);
						count++;
						break;
					case ADD_SalesMan:
						System.out.print("Enter the commison");
						float comm=ConsoleInput.getFloat();	
						SalesPerson objSalesPerson=new SalesPerson(Name, address, age, gender,basicSalary, comm );
						objList.ADD(objSalesPerson);
						count++;
						break;
					case 4:
						System.out.println("Bye");
						break;
						
					}}while(subChoice!=4);
			
			break;
			
			case Display:
					do {	System.out.println("Enter the choice For Display\n"
						+ "1)All Employees\n"
						+ "2)First employee\n"
						+ "3)Last employee\n"
						+ "4)Next employe\n"
						+ "5)Previous Employe\n"
						+ "6)exit ");
						subChoice=ConsoleInput.getInt();
						
						
						if(choice==6) {
							break;
						}
						switch(subChoice) {
						case 1:{
							All_emp(objList,count);
							break;
						}
						case 2:{
							First_emp(objList,count);
							break;
						}
						case 3:{
							Last_emp(objList,count);
							break;
						}
						case 4:{
							Next_emp(objList,count);
							break;
						}
						case 5:{
							Prev_emp(objList,count);
						}
						}
						}while(subChoice!=6);	
			
			break;
			case Sort:
				do {
					System.out.print("Enter the choice \n"
							+ "1)Sort All Elmenon sal\n"
							+ "2)Sort All elments on name\n"
							+ "3)EXIT");
					subChoice=ConsoleInput.getInt();
					
					
					
					
					
					switch(subChoice) {
					case 1:{
						 sort_byManager(objList); /* sort_onsal(objList,count); */
						break;
					}
					case 2:{
						sort_byEngineer(objList);
						break;}
					
					case 3:{
						sort_bySalesPerson(objList);
						break;
					}
					case 4:{
						sort_byAlphaAscendin(objList);
						break;
					}
					case 5: {
						sort_byAlphaDscendin(objList);
						break;
					}
					
					
					
					
				}}while(subChoice!=3);
				
		
			}
		}while(choice!=4);
		
		//System.out.println(refOfEmpArr[0].basicSalary);
		
		
		
		
	}
	
	static void All_emp(LinkedList objList,int count) {
			Object temp= objList.getFirst();
			System.out.println(objList.getCount());
		for(int i=0;i<objList.getCount();i++) {
			if(temp instanceof Manager ) {
				Manager m=(Manager)temp;
				System.out.println(m.stringBuffer());
			}
			else if(temp instanceof Engineer ) {
				Engineer e=(Engineer)temp;
				System.out.println(e.stringBuffer());
			}
			else if(temp instanceof SalesPerson ) {
				SalesPerson p=(SalesPerson)temp;
				System.out.println(p.stringBuffer());
			}	
			temp=objList.getNext();
			if(temp==null) {
				break;
			}
			
			
		}
	
	}
	
	
	 static void First_emp(LinkedList objList,int count) {
		 if(objList.getCount()==0) {
		 System.out.println("Nothing is there");
		 return ;}
		 Object temp= objList.getFirst();
		 
			if(temp instanceof Manager ) {
				Manager m=(Manager)temp;
				System.out.println(m.stringBuffer());
			}
			else if(temp instanceof Engineer ) {
				Engineer e=(Engineer)temp;
				System.out.println(e.stringBuffer());
			}
			else if(temp instanceof SalesPerson ) {
				SalesPerson p=(SalesPerson)temp;
				System.out.println(p.stringBuffer());
			}	
		}
	 
	 static void Last_emp(LinkedList objList,int count) {
		 if(count==0) {
		 System.out.println("Nothing is there");
		 return ;}
		 
		 Object temp= objList.getLast();
			if(temp instanceof Manager ) {
				Manager m=(Manager)temp;
				System.out.println(m.stringBuffer());
			}
			else if(temp instanceof Engineer ) {
				Engineer e=(Engineer)temp;
				System.out.println(e.stringBuffer());
			}
			else if(temp instanceof SalesPerson ) {
				SalesPerson p=(SalesPerson)temp;
				System.out.println(p.stringBuffer());
			}	
		}
	 
	 
	 
	 static void Next_emp(LinkedList objList,int count) {
		 if(count==0) {
		 System.out.println("Nothing is there");
		 return ;}
		 
		 Object temp= objList.getNext();
			if(temp instanceof Manager ) {
				Manager m=(Manager)temp;
				System.out.println(m.stringBuffer());
			}
			else if(temp instanceof Engineer ) {
				Engineer e=(Engineer)temp;
				System.out.println(e.stringBuffer());
			}
			else if(temp instanceof SalesPerson ) {
				SalesPerson p=(SalesPerson)temp;
				System.out.println(p.stringBuffer());
			}	
		}
	 
	 
	 static void Prev_emp(LinkedList objList,int count) {
		 if(count==0) {
		 System.out.println("Nothing is there");
		 return ;}
		 
		 Object temp= objList.getPrevious();
			if(temp instanceof Manager ) {
				Manager m=(Manager)temp;
				System.out.println(m.stringBuffer());
			}
			else if(temp instanceof Engineer ) {
				Engineer e=(Engineer)temp;
				System.out.println(e.stringBuffer());
			}
			else if(temp instanceof SalesPerson ) {
				SalesPerson p=(SalesPerson)temp;
				System.out.println(p.stringBuffer());
			}	
		}
	 
	 
	 
	 static void sort_onsal(Employee e[],int count) {
		 
		 for(int i=0;i<count-1;i++) {
			 for(int j=i+1;j<count;j++) {
				 if(e[i].totalSalary()>e[j].totalSalary()) {
					 Employee temp= e[i];
					 e[i]=e[j];
					 e[j]=temp;
				 }
				 			 }
		 }
	 
		 
 }
	 
	static void sort_byManager(LinkedList list) {
		//if(list.current.Data instanceof Manager&&list.current.next.Data instanceof Manager) {}
		Employee e1;	 				
		Employee e2;
	 		for(int i=0;i<list.getCount();i++) {
	 			for(int j=i+1;j<list.getCount();j++) {
	 				 Object obj1 =list.getElmentWise(i);
	 				 Object obj2 =list.getElmentWise(j);
	 				 if(obj1 instanceof Manager && obj2 instanceof Manager) {
	 					 	e1 = (Manager) list.getElmentWise(i);
	 					 	e2=(Manager) list.getElmentWise(j);
	 					 	String s1=e1.getName();
	 					 	String s2=e2.getName();
	 				
	 				if(s1.compareTo(s2)>0) {
	 					Employee temp=e1;
	 					e1=e2;
	 					e2=temp;
	 					list.UpdateElment(i, e1);
	 					list.UpdateElment(j, e2);
	 				}
	 				 }
	 				 else {}
	 			
	 		}	 
	 		 }
	 	 }
	
	static void sort_byEngineer(LinkedList list) {
		//if(list.current.Data instanceof Manager&&list.current.next.Data instanceof Manager) {}
		Employee e1;	 				
		Employee e2;
	 		for(int i=0;i<list.getCount();i++) {
	 			for(int j=i+1;j<list.getCount();j++) {
	 				 Object obj1 =list.getElmentWise(i);
	 				 Object obj2 =list.getElmentWise(j);
	 				 if(obj1 instanceof Engineer && obj2 instanceof Engineer) {
	 					 	e1 = (Engineer) list.getElmentWise(i);
	 					 	e2=(Engineer) list.getElmentWise(j);
	 					 	String s1=e1.getName();
	 					 	String s2=e2.getName();
	 				
	 				if(s1.compareTo(s2)>0) {
	 					Employee temp=e1;
	 					e1=e2;
	 					e2=temp;
	 					list.UpdateElment(i, e1);
	 					list.UpdateElment(j, e2);
	 				}
	 				 }
	 				 else {}
	 			
	 		}	 
	 		 }
	 	 }
	
	
	
	
	static void sort_bySalesPerson(LinkedList list) {
		//if(list.current.Data instanceof Manager&&list.current.next.Data instanceof Manager) {}
		Employee e1;	 				
		Employee e2;
	 		for(int i=0;i<list.getCount();i++) {
	 			for(int j=i+1;j<list.getCount();j++) {
	 				 Object obj1 =list.getElmentWise(i);
	 				 Object obj2 =list.getElmentWise(j);
	 				 if(obj1 instanceof SalesPerson && obj2 instanceof SalesPerson) {
	 					 	e1 = (SalesPerson) list.getElmentWise(i);
	 					 	e2=(SalesPerson) list.getElmentWise(j);
	 					 	String s1=e1.getName();
	 					 	String s2=e2.getName();
	 				
	 				if(s1.compareTo(s2)>0) {
	 					Employee temp=e1;
	 					e1=e2;
	 					e2=temp;
	 					list.UpdateElment(i, e1);
	 					list.UpdateElment(j, e2);
	 				}
	 				 }
	 				 else {}
	 			
	 		}	 
	 		 }
	 	 }

	static void sort_byAlphaAscendin(LinkedList list) {
		Employee e1;	 				
		Employee e2;
	 		for(int i=0;i<list.getCount();i++) {
	 			for(int j=i+1;j<list.getCount();j++) {

	 					 	e1 = (Employee) list.getElmentWise(i);
	 					 	e2=(Employee) list.getElmentWise(j);
	 					 	String s1=e1.getName();
	 					 	String s2=e2.getName();
	 				
	 				if(s1.compareTo(s2)>0) {
	 					Employee temp=e1;
	 					e1=e2;
	 					e2=temp;
	 					list.UpdateElment(i, e1);
	 					list.UpdateElment(j, e2);
	 				}
	 			
	 		}	 
	 		 }
	 	 }
		
	static void sort_byAlphaDscendin(LinkedList list) {
		Employee e1;	 				
		Employee e2;
	 		for(int i=0;i<list.getCount();i++) {
	 			for(int j=i+1;j<list.getCount();j++) {

	 					 	e1 = (Employee) list.getElmentWise(i);
	 					 	e2=(Employee) list.getElmentWise(j);
	 					 	String s1=e1.getName();
	 					 	String s2=e2.getName();
	 				
	 				if(s1.compareTo(s2)<0) {
	 					Employee temp=e1;
	 					e1=e2;
	 					e2=temp;
	 					list.UpdateElment(i, e1);
	 					list.UpdateElment(j, e2);
	 				}
	 			
	 		}	 
	 		 }
	 	 }
	
	
	
	
		
 }
//
// void Emp_ADD() {
//	System.out.println("Enter the name\n");
//	Name=ConsoleInput.getString();
//	System.out.println("Enter the Addreass\n");
//	address=ConsoleInput.getString();
//	System.out.println("Enter the age\n");
//	 age=ConsoleInput.getInt();
//	System.out.println("Enter the gender\n");
//	 gender=ConsoleInput.getString();
//	System.out.println("Enter the basicSalary\n");
//	 basicSalary=ConsoleInput.getFloat();
//
//}
