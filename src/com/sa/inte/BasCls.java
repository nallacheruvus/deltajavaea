package com.sa.inte;

public abstract class BasCls {
	private int id;
	private String aname;
	public BasCls() {
		System.out.println("Hai there from constructor");
	}
	public abstract void methAA();
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAname() {
		return aname;
	}
	public void setAname(String aname) {
		this.aname = aname;
	}
}
