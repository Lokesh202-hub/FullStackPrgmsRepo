package com.nit.demo;

public class Demo {

	private String name;
	private int id;
	
	public Demo(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public void displagy() {
		System.out.println("Name:"+name);
		System.out.println("ID:"+id);
	}
}
