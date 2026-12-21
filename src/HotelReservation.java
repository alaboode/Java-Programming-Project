

	import java.util.Scanner;

	public class HotelReservation {
	    static int[] roomNumbers = {101, 102, 103};
	    static String[] roomTypes = {"Single", "Double", "Suite"};
	    static int[] prices = {50, 80, 120};
	    static boolean[] booked = {false, false, false};

	    public static void main(String[] args) 
	    {
	        Scanner input = new Scanner(System.in);
	        
	        int choice;

	        do
	        {
	            System.out.println("\n_______ Hotel Reservation System _______");
	            
	            System.out.println("1. Show available rooms");
	            System.out.println("2. Book a room");
	            System.out.println("3. Cancel a reservation");
	            System.out.println("4. Calculate the cost");
	            System.out.println("0-> Exit");
	            System.out.print("Choose an option: ");
	            
	            choice = readNumber(input);

	            switch (choice) {
	                case 1:
	                    showAvailableRooms();
	                    break;
	                 case 2:
	                	 
	                   case 3:
	                	   
	                     case 4:
	                    System.out.print("Room number (101, 102, or 103): ");
	                    int index = findRoom(readNumber(input));
	                    

	                    if (index == -1)
	                    {
	                        System.out.println("Room not found");
	                    } 
	                    else if (choice == 3)
	                    {
	                        cancelReservation(index);
	                    } 
	                    else if (choice == 2 && booked[index]) {
	                        System.out.println("This room is already booked");
	                    }
	                    else
	                    {
	                        System.out.print("Number of nights: ");
	                        int nights = readNumber(input);
	                        if (nights <= 0) 
	                        {
	                            System.out.println("Enter at least one night");
	                        } else 
	                        {
	                            if 
	                            (choice == 2) 
	                            {
	                                booked[index] = true;
	                                System.out.println("Room booked");
	                            }
	                            
	                            System.out.println("Total cost: $" + calculateCost(index, nights));
	                        }
	                    }
	                    break;
	                case 0:
	                    System.out.println("Goodbye!");
	                    break;
	                    default:
	                    System.out.println("Choose a number from 0 to 4");
	            }
	        } 
	        while (choice != 0);

	        input.close();
	    }

	    static void showAvailableRooms() 
	    {
	        boolean found = false;
	        for (int i = 0; i < roomNumbers.length; i++) 
	        {
	            if (!booked[i])
	            {
	                System.out.println(roomNumbers[i] + " - " + roomTypes[i]
	                        + " - $" + prices[i] + " per night");
	                found = true;
	            }
	        }
	        if (!found) 
	        {
	            System.out.println("No rooms available");
	        }
	    }

	    static int findRoom(int number)
	    {
	        for (int i = 0; i < roomNumbers.length; i++)
	        {
	            if (roomNumbers[i] == number) 
	            {
	                return i;
	            }
	        }
	        return -1;
	    }

	    static void cancelReservation(int index)
	    {
	        if (booked[index])
	        {
	            booked[index] = false;
	            System.out.println("Reservation canceled.");
	        }
	        else 
	        {
	            System.out.println("This room is not booked.");
	        }
	    }

	    static long calculateCost(int index, long nights) 
	    {
	        return prices[index] * nights;
	    }

	    static int readNumber(Scanner input)
	    {
	        while (input.hasNext() && !input.hasNextInt())
	        {
	            input.next();
	            System.out.print("Please enter a whole number: ");
	        }
	        if (input.hasNextInt()) 
	        {
	            return input.nextInt();
	        }
	        return 0;
	    }
	}

