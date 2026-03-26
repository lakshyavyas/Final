package com.lakshya;


public class Node {
	Object Data;
	Node next;
	Node previous;
	Node (Object data){
		Data=data;
	}
	public Node getNext(){
		return next;
	}
	
	public Object getData() {
		return Data;
	}
	public void setData(Object data) {
		Data = data;
	}
	public void setNext(Node next) {
		this.next = next;
	}
	public void setPrevious(Node previous) {
		this.previous = previous;
	}
	public Node getPrevious(){
		return previous;
	}
}
