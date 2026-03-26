package com.lakshya;

public class LinkedList {
Node start;
Node end;
Node current;
int maxCount=0;


public LinkedList(){
	start=end=current=null;
}

void ADD(Object data) {
	Node temp=new Node(data);
	if(start==null) {
		start=end=current=temp;
	
	}
	else {
		temp.previous=end;
		end.next=temp;
		end=temp;
		
	
	}
	maxCount++;
	
}

void Delete(int index) {
	if(start==null) {
		return;
	}
	else if(start==end) {
		start=current=end=null;
		
	}
	else if(index==0) {
		start=start.next;
		start.previous=null;
	}
	else if(index== maxCount-1) {
		end=end.previous;
		end.next=null;
		
	}
	else {
		Node tempNode=start;
		for(int iter=0;iter<index;iter++,tempNode=tempNode.next) ;
		tempNode.previous.next=tempNode.next;
		tempNode.next.previous=tempNode.previous;
		tempNode=null;
		
		
		
		
	}
	maxCount--;
	
	
	
}

public Object getFirst() {
	if(start==null) {
		return null;
	}
	
	current=start;
	return current.Data; 
	
	
	
}
public Object getLast() {
	current=end;
	return current.Data;
}

public int getCount() {
	return maxCount;
	
	
}
public Object getPrevious() {
	current=current.previous;
	return current.Data;
	
}

public Object getNext() {
	if(current.next == null) 
		return null;
	current =current.next;
	return current.Data;
	
}

public Object getElmentWise(int theElment) {
	current =start;
	 for(int i=0;i<theElment;i++) {
		 if(current.next==null) {
			 return null ;
		 }
		 current=current.next;

	 }
	return current.Data;	
}

public void  UpdateElment(int index,Object data) {
	current=start;
	 for(int i=0;i<index;i++) {
		 if(current.next==null) {
			 return ;
		 }
		 current=current.next;
	 }
	 current.Data=data;
	 
	
	
}




}