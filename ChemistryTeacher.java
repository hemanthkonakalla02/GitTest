package com.java.standard.edition.abstraction;

public class ChemistryTeacher extends Teacher
{

	@Override
	public void teach() 
	{
		System.out.println("ChemistryTeacher teaches Chemistry Subject");
	}

	@Override
	public void doExp() 
	{
		System.out.println("ChemistryTeacher conducts Chemistry Exp");
		
	}
	

} 
