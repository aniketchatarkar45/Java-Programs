package com.aniket.factory_design_pattern;

public class FactoryDesignPatternDemo1 
{
	public static void main(String[] args) 
	{
		AnimalFactory factory = new AnimalFactory();
		
		Animal a = factory.getAnimal("Cat");
		a.sound();
	}
}

interface Animal
{
	void sound();
}

class Dog implements Animal
{
	@Override
	public void sound() {
		IO.println("Dog animal is barking");
	}	
}

class Cat implements Animal
{
	@Override
	public void sound() {
		IO.println("Cat animal is Meowing");
	}	
}

class AnimalFactory
{
	public Animal getAnimal(String type)
	{
		if(type.equals("Dog")){
			return new Dog();
		}
		
		if(type.equals("Cat")) {
			return new Cat();
		}
		
		return null;
	}
}



