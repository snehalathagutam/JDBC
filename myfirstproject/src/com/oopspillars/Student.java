package com.oopspillars;

public class Student
{
	private int sid;
	private String sname;
	private int marks;
	
	public void setSid(int sid)
	{
		if(sid>101 & sid<200)
		{
			this.sid=sid;
		}
		else {
			this.sid=0;
		}
	}
	public int getSid()
	{
		return sid;
	}
	public void setSname(String sname)
	{
		this.sname=sname;
	}
	public String getSname()
	{
		return sname;
	}
	public void setMarks(int marks)
	{
		if(marks>35 & marks<100)
		{
			this.marks=marks;
		}
		else {
			this.marks=35;
		}
	}
	public int getMarks()
	{
		return marks;
	}
	

}
