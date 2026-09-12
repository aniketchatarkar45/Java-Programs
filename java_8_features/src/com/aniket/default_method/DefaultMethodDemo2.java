package com.aniket.default_method;

interface Galaxy 
{
	public abstract void showDetails();
	
	public abstract void showUniqueFeature();
}

class MilkyWay implements Galaxy
{
	String name;
	
	public MilkyWay(String name) 
	{
		this.name = name;
	}

	@Override
	public void showDetails() 
	{
		IO.println("Galaxy Name : "+this.name);
		IO.print("Feature : "); this.showUniqueFeature();
	}

	@Override
	public void showUniqueFeature() 
	{
		IO.println("Contains Sagittarius A* at its center.");
	}	
}

class Andromeda implements Galaxy
{
	String name;
	
	public Andromeda(String name) 
	{
		this.name = name;
	}

	@Override
	public void showDetails() 
	{
		IO.print("Galaxy Name : "+this.name);
		IO.print("Feature : "); this.showUniqueFeature();
	}
	
	@Override
	public void showUniqueFeature() 
	{
		IO.println("Expected to interact with the Milky Way in the distant future.");
	}	
}

interface StarSystem 
{
	void showDetails();
	
	void showPlanets();
}

class SolarSystem implements StarSystem
{
	String name;
	
	public SolarSystem(String name) 
	{
		this.name = name;
	}

	@Override
	public void showDetails() 
	{
		IO.println("Star System : "+this.name);
		IO.print("Total Planets : "); this.showPlanets();
	}

	@Override
	public void showPlanets()
	{
		System.out.println("Mercury");
        System.out.println("Venus");
        System.out.println("Earth");
        System.out.println("Mars");
        System.out.println("Jupiter");
        System.out.println("Saturn");
        System.out.println("Uranus");
        System.out.println("Neptune");
	}
}

class AlphaCentauriSystem implements StarSystem
{
	String name;
	
	public AlphaCentauriSystem(String name) 
	{
		this.name = name;
	}
	
	@Override
	public void showDetails() 
	{
		IO.println("Star System : "+this.name);
		IO.print("Total Planets : "); this.showPlanets();
	}

	@Override
	public void showPlanets()
	{
		System.out.println("Proxima Centauri b");
	}	
}

interface Planet
{
	void showDetails();
	
	void showAtmosphere();
	
	void showSize();
}

class Earth implements Planet
{
	String name;
	
	public Earth(String name) 
	{
		this.name = name;
	}
	
	@Override
	public void showDetails() 
	{
		IO.println("Planet: " + name);
		IO.print("Atmosphere : "); this.showAtmosphere();
		IO.print("Size : "); this.showSize();
	}

	@Override
	public void showAtmosphere() 
	{
		IO.println("Earth has a nitrogen-oxygen atmosphere.");		
	}

	@Override
	public void showSize() 
	{
		IO.println("Diameter: about 12,742 km.");		
	}	
}

class Jupiter implements Planet
{
	String name;
	
	public Jupiter(String name) 
	{
		this.name = name;
	}
	
	@Override
	public void showDetails() 
	{
		IO.println("Planet : "+name);
	}

	@Override
	public void showAtmosphere() 
	{
		IO.println("Jupiter has a hydrogen-helium atmosphere.");
		IO.print("Atmosphere : "); this.showAtmosphere();
		IO.print("Size : "); this.showSize();
	}

	@Override
	public void showSize() 
	{
		IO.println("Diameter: about 139,820 km.");
	}	
}

interface Continent
{
	void showDetails();
	
	void showCountries();
	
	void showArea();
	
	void showMajorFeature();
}

class Asia implements Continent
{
	String name;
	
	public Asia(String name) {
		super();
		this.name = name;
	}

	@Override
	public void showDetails() 
	{
		IO.println("Continent : "+name);
		IO.print("Contries : "); this.showCountries();
		IO.print("Area : "); this.showArea();
		IO.print("Feature : "); this.showMajorFeature();
	}

	@Override
	public void showCountries() 
	{
		IO.println("India");
        IO.println("China");
        IO.println("Japan");
        IO.println("Nepal");
	}

	@Override
	public void showArea()
	{
		IO.println("Area: approximately 44.6 million km²");
	}

	@Override
	public void showMajorFeature()
	{
		IO.println("Asia is the largest continent.");
	}
}

class Africa implements Continent
{
	String name;
	
	public Africa(String name) 
	{
		super();
		this.name = name;
	}

	@Override
	public void showDetails() 
	{
		IO.println("Continent : "+name);
		IO.print("Contries : "); this.showCountries();
		IO.print("Area : "); this.showArea();
		IO.print("Feature : "); this.showMajorFeature();
	}

	@Override
	public void showCountries() 
	{
		IO.println("Egypt");
        IO.println("Nigeria");
        IO.println("Kenya");
        IO.println("South Africa");
	}

	@Override
	public void showArea() 
	{
		IO.println("Area: approximately 30.3 million km²");
	}

	@Override
	public void showMajorFeature() 
	{
		IO.println("Africa is known for its diverse ecosystems and wildlife.");
	}
}

interface Country
{
	void showDetails();
	
	void showCapital();
	
	void showCurrency();
	
	void showContinent();
}

class India implements Country
{
	String name;
	
	public India(String name)
	{
		super();
		this.name = name;
	}

	@Override
	public void showDetails() 
	{
		IO.println("Country : "+name);
		IO.print("Capital : "); this.showCapital();
		IO.print("Currency : "); this.showCurrency();
		IO.print("Continent : "); this.showContinent();
	}

	@Override
	public void showCapital() 
	{
		 IO.println("Capital: New Delhi");
	}

	@Override
	public void showCurrency() 
	{
		IO.println("Currency: Indian Rupee");
	}

	@Override
	public void showContinent()
	{
		IO.println("Continent: Asia");
	}
}

class Russia implements Country
{
	String name;
	
	public Russia(String name) 
	{
		super();
		this.name = name;
	}

	@Override
	public void showDetails() 
	{
		IO.println("Country : "+name);
		IO.print("Capital : "); this.showCapital();
		IO.print("Currency : "); this.showCurrency();
		IO.print("Continent : "); this.showContinent();
	}

	@Override
	public void showCapital() 
	{
		IO.println("Capital: Moscow");
	}

	@Override
	public void showCurrency()
	{
        IO.println("Currency: Russian Ruble");
	}

	@Override
	public void showContinent()
	{
		IO.println("Continent: Europe and Asia");
	}
}

interface State
{
	void showDetails();
	
	void showCapital();
	
	void motherToung();
	
	void showCountry();
}

class Maharashtra implements State
{
	String name;
	
	public Maharashtra(String name)
	{
		this.name = name;
	}

	@Override
	public void showDetails() 
	{
		IO.println("State : "+name);
		IO.print("Capital : "); this.showCapital();
		IO.print("Mother tounge : "); this.motherToung();
		IO.print("Country : "); this.showCountry();
	}

	@Override
	public void showCapital() 
	{
		IO.println("Capital : Mumbai");
	}

	@Override
	public void motherToung()
	{
		IO.println("Mother Toung : Marathi");
	}

	@Override
	public void showCountry()
	{
		IO.println("Country : India");
	}
}

class MoscowOblast implements State
{
	String name;
	
	public MoscowOblast(String name)
	{
		this.name = name;
	}

	@Override
	public void showDetails() 
	{
		IO.println("State : "+name);
		IO.print("Capital : "); this.showCapital();
		IO.print("Mother tounge : "); this.motherToung();
		IO.print("Country : "); this.showCountry();
	}

	@Override
	public void showCapital() 
	{
		IO.println("Capital : Krasnogorsk");
	}

	@Override
	public void motherToung()
	{
		IO.println("Mother Toung : Russian");
	}

	@Override
	public void showCountry()
	{
		IO.println("Country : Russia");
	}
}

interface District
{
	void showDetails();
	
	void showFamousPlace();
}

class Washim implements District
{
	String name;
	
	public Washim(String name)
	{
		super();
		this.name = name;
	}

	@Override
	public void showDetails() 
	{
		IO.println("District : "+name);
		IO.println("Famous Place : "); this.showFamousPlace();
	}

	@Override
	public void showFamousPlace() 
	{
		IO.println("Famous Place : Balaji Temple, Washim");
	}
}

class Nagpur implements District
{
	String name;
	
	public Nagpur(String name) 
	{
		super();
		this.name = name;
	}

	@Override
	public void showDetails() 
	{
		IO.println("District : "+name);
		IO.println("Famous Place : "); this.showFamousPlace();
	}

	@Override
	public void showFamousPlace() 
	{
		IO.println("Famous Place : Deekshabhoomi");
	}
}

interface Village
{
	void showDetails();
	
	void showPopulation();
	
	void showDistrict();
	
	void showState();
}

class Kalambeshwar implements Village
{
	String name;

    public Kalambeshwar(String name)
    {
        this.name = name;
    }

    @Override
    public void showDetails()
    {
        IO.println("Village : " + name);
        IO.print("Population : "); this.showPopulation();
        IO.println("District : "); this.showDistrict();
        IO.println("State : "); this.showState();
    }

    @Override
    public void showPopulation()
    {
        IO.println("Population : 5000");
    }

    @Override
    public void showDistrict()
    {
        IO.println("District : Washim");
    }

    @Override
    public void showState()
    {
        IO.println("State : Maharashtra");
    }
}

class Malegaon implements Village
{
	String name;
	
	public Malegaon(String name)
	{
		super();
		this.name = name;
	}

	@Override
    public void showDetails()
    {
        IO.println("Village : " + name);
        IO.print("Population : "); this.showPopulation();
        IO.println("District : "); this.showDistrict();
        IO.println("State : "); this.showState();        
    }

    @Override
    public void showPopulation()
    {
        IO.println("Population : 6000");
    }

    @Override
    public void showDistrict()
    {
        IO.println("District : Washim");
    }

    @Override
    public void showState()
    {
        IO.println("State : Maharashtra");
    }
}

public class DefaultMethodDemo2 
{
	public static void main(String[] args) 
	{
		char galaxyChoice = IO.readln("Enter Galaxy (M = Milky Way, A = Andromeda): ").charAt(0);

        Galaxy galaxy;

        if(galaxyChoice == 'M' || galaxyChoice == 'm')
        {
            galaxy = new MilkyWay("Milky Way");
        }
        else if(galaxyChoice == 'A' || galaxyChoice == 'a')
        {
            galaxy = new Andromeda("Andromeda");
        }
        else
        {
            System.err.println("Invalid Galaxy");
            return;
        }

        galaxy.showDetails();

        // Star System

        char systemChoice = IO.readln("\nEnter Star System (S = Solar, A = Alpha Centauri): ").charAt(0);

        StarSystem system;

        if(systemChoice == 'S' || systemChoice == 's')
        {
            system = new SolarSystem("Solar System");
        }
        else if(systemChoice == 'A' || systemChoice == 'a')
        {
            system = new AlphaCentauriSystem("Alpha Centauri System");
        }
        else
        {
            System.err.println("Invalid Star System");
            return;
        }

        system.showDetails();
        
        // Planet
        
        char planetChoice = IO.readln("\nEnter Planet (E = Earth, J = Jupiter): ").charAt(0);
        
        Planet planet;
        
        if(planetChoice == 'E' || planetChoice == 'e')
        {
        	planet = new Earth("Earth");
        }
        else if(planetChoice == 'J' || planetChoice == 'j')
        {
        	planet = new Jupiter("Jupiter");
        }
        else 
        {
        	IO.println("Invalid Planet");
        	return;
        }
        
        planet.showDetails();
        
        
        // Continent
        
        int continentChoice = Integer.parseInt(IO.readln("\nEnter Continent (1 = Asia, 2 = Africa): "));
        
        Continent continent;
        
        if(continentChoice == 1)
        {
        	continent = new Asia("Asia");
        }
        else if(continentChoice == 2)
        {
        	continent = new Africa("Africa");
        }
        else 
        {
        	IO.println("Invalid Continent");
        	return;
        }
        
        continent.showDetails();
        
        
        // Country

        char countryChoice = IO.readln("\nEnter Country (I = India, R = Russia): ").charAt(0);

        Country country;

        if(countryChoice == 'I' || countryChoice == 'i')
        {
        	country = new India("India");
        }
        else if(countryChoice == 'R' || countryChoice == 'r')
        {
        	country = new Russia("Russia");
        }
        else
        {
            System.err.println("Invalid Country");
            return;
        }

        country.showDetails();
        
        // State

        int stateChoice = Integer.parseInt(IO.readln("\nEnter State (1 = Maharashtra, 2 = MoscowOblast): "));

        State state;

        if(stateChoice == 1)
        {
        	state = new Maharashtra("Maharashtra");
        }
        else if(stateChoice == 2)
        {
        	state = new MoscowOblast("MoscowOblast");
        }
        else
        {
            System.err.println("Invalid State");
            return;
        }

        state.showDetails();
        
        
        // Country

        char districtChoice = IO.readln("\nEnter District (W = Washim, N = Nagpur): ").charAt(0);

        District dist;

        if(districtChoice == 'W' || districtChoice == 'w')
        {
        	dist = new Washim("Washim");
        }
        else if(districtChoice == 'N' || districtChoice == 'n')
        {
        	dist = new Nagpur("Nagpur");
        }
        else
        {
            System.err.println("Invalid District");
            return;
        }

        dist.showDetails();
        
        // Country

        char villageChoice = IO.readln("\nEnter Village (K = Kalambeshwar, M = Malegaon): ").charAt(0);

        Village village;

        if(villageChoice == 'K' || villageChoice == 'k')
        {
        	village = new Kalambeshwar("Kalambeshwar");
        }
        else if(villageChoice == 'M' || villageChoice == 'm')
        {
        	village = new Malegaon("Malegaon");
        }
        else
        {
            System.err.println("Invalid Village");
            return;
        }

        village.showDetails();   
	}
}
