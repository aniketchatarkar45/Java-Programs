package a_com.Vector_class;

import java.util.List;
import java.util.Iterator;
import java.util.Vector;

//If we want to add OR delete multiple objects then we should use Iterators own method.

record Player(Integer id, String name, Double basePrice)
{
	
}

class IPLTeam
{
	private String name;
	private List<Player> listOfPlayers;

	public IPLTeam(String name)
	{
		this.name = name;
		listOfPlayers = new Vector<>();
	}

	public void addPlayer(Player player)
	{
		listOfPlayers.add(player);
	}
	
	public void displayAllThePlayers()
	{
		listOfPlayers.forEach(player -> IO.println(player));
	}

	public void retainOrRemove()
	{
		Iterator<Player> iterator = listOfPlayers.iterator();

		while(iterator.hasNext())
		{
			Player player = iterator.next();
		
			if(player.basePrice() >= 6000)
			{
				iterator.remove(); //removing through Iterator's method
			}
		}
	}
}

public class SolutionOverFailFastIterator 
{
	public static void main(String[] args) 
	{
		IPLTeam team = new IPLTeam("SRH");
		team.addPlayer(new Player(101, "Abhishek", 5555D));
		team.addPlayer(new Player(102, "Head", 7555D));
		team.addPlayer(new Player(103, "Cummins", 6555D));
		team.addPlayer(new Player(104, "Nitish", 4555D));
		team.addPlayer(new Player(105, "Ishan", 8555D));
		
		IO.println("Original Player List : ");
		team.displayAllThePlayers();
		
		team.retainOrRemove();
		
		IO.println("Filtering Player List : ");
		team.displayAllThePlayers();
	
	}
}
