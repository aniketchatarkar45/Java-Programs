package m_Inter_Thead_Communication;

class TicketSystem
{
    int availableTicket = 5;

    public synchronized void bookTicket(int noOfTickets)
    {
        while(noOfTickets > availableTicket)
        {
            IO.println("Tickets are not available, Waiting for cancellation");

            try
            {
                wait();

                IO.println("Notified");
            }
            catch(InterruptedException e)
            {
                e.printStackTrace();
            }
        }

        this.availableTicket = this.availableTicket - noOfTickets;

        IO.println(noOfTickets + " ticket/tickets are booked, Available tickets are : "
                + this.availableTicket);
    }

    public synchronized void cancelTicket(int noOfTickets)
    {
        this.availableTicket += noOfTickets;

        IO.println(noOfTickets + " ticket/tickets are cancelled, Available tickets are : "
                + this.availableTicket);

        notify();
    }
}

public class RailwayReservation
{
    public static void main(String[] args)
    {
        TicketSystem ticketSystem = new TicketSystem();

        Thread bookingThread = new Thread()
        {
            @Override
            public void run()
            {
                int[] tickets = {2, 4, 4};

                for(int ticket : tickets)
                {
                    ticketSystem.bookTicket(ticket);

                    try
                    {
                        Thread.sleep(1000);
                    }
                    catch(InterruptedException e)
                    {
                        e.printStackTrace();
                    }
                }
            }
        };

        bookingThread.start();

        Thread cancellationThread = new Thread()
        {
            @Override
            public void run()
            {
                int[] tickets = {1, 3, 2};

                for(int ticket : tickets)
                {
                    ticketSystem.cancelTicket(ticket);

                    try
                    {
                        Thread.sleep(1200);
                    }
                    catch(InterruptedException e)
                    {
                        e.printStackTrace();
                    }
                }
            }
        };

        cancellationThread.start();
    }
}