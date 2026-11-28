package com.aniket.single_level_inheritance;

import java.util.*;

public class Gadget 
{
	public static void main(String []args)
    {		
        Scanner sc = new Scanner(System.in);

        int choice = sc.nextInt();
        int id = sc.nextInt();
        String name = sc.nextLine();

        if(choice == 1)
        {
            MarsGadget mg = new MarsGadget();
            mg.setGadgetsDetails(id, name);
            mg.displayGadgetDetails();
            mg.activate();
        }
        else if(choice == 2)
        {
            VenusGadget vg = new VenusGadget();
            vg.setGadgetsDetails(id, name);
            vg.displayGadgetDetails();
            vg.activate();
        }
        else
        {
            IO.println("ERROR");
        }
        
        sc.close();
    }
}

class AlienGadget
{
    int gadgetId;
    String gadgetName;

    public void setGadgetsDetails(int gadgetId, String gadgetName)
    {
        this.gadgetId = gadgetId;
        this.gadgetName = gadgetName;
    }

    public void displayGadgetDetails()
    {
        IO.println("Gadget ID: "+gadgetId);
        IO.println("Gadget Name: "+gadgetName);
    }
}

class MarsGadget extends AlienGadget
{
    public void activate()
    {
        IO.println("Mars Gadget Activated");
    }
}

class VenusGadget extends AlienGadget
{
    public void activate()
    {
        IO.println("Venus Gadget Activated");
    }
}
