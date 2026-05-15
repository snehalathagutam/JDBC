package com.oopspillars;

public class Employee {

	private int eid;
	private String ename;
	private double sal;
	
	public void setEid(int eid)
	{
		if(eid>0)
		{
			this.eid=eid;
		}
		else {
			this.eid=0;
		}
	}
	public int getEid()
	{
		return eid;
	}
	public void setEname(String ename)
	{
		this.ename=ename;
	}
	public String getEname()
	{
		return ename;
	}
	public void setSal(double sal)
	{
		this.sal=sal;
	}
	public double getSal()
	{
		return sal;
	}
}

