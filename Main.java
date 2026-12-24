/**
 * Authors: Miguel Aleixo Fernandes Nº74449 P9
 *          Francisco Pinheiro Sobral Nº74391 P9
 */

import java.util.Scanner;
import java.io.*;

public class Main {
    private final static String CREATE_COMMAND = "create";
    private final static String SCHEDULE_COMMAND = "schedule";
    private final static String CANCEL_COMMAND = "cancel";
    private final static String SHOW_COMMAND = "show";
    private final static String TOP_COMMAND = "top";
    private final static String EXIT_COMMAND = "exit";
    private final static String INVALID_COMMAND = "Invalid command.";
    private final static String EXIT_MESSAGE = "Application exited.";
    private final static String USER_CREATED = "User successfully created.";
    private final static String USER_ALREADY_CREATED = "User already registered.";
    private final static String SOME_USER_NOT_REGISTERED = "Some user not registered.";
    private final static String EVENT_EXISTS = "Event already exists.";
    private final static String PROPOSER_NOT_AVAILABLE = "Proposer not available.";
    private final static String USER_NOT_AVAILABLE = "Some user not available.";
    private final static String EVENT_CREATED = "Event successfully created.";
    private final static String USER_NOT_REGISTERED = "User not registered.";
    private final static String EVENT_CANCELED = "Event successfully canceled.";
    private final static String NO_EVENTS_REGISTERED = "No events registered.";
    private final static String USER_HAS_NO_EVENTS = "User %s has no events.\n";
    private final static String SHOW_EVENT = "%s, day %d, %d-%d, %d participants.\n";
    private final static String EVENT_NOT_FOUND = "Event not found in calendar of %s.\n";
    private final static String IS_NOT_PROPOSER = "User %s did not create event %s.\n";

    private final static int PROPOSER = 0;

    /**
     * Helper method to read an integer.
     * @param in Scanner
     * @return The integer read
     */
    private static int readInt (Scanner in)
    {
        int value = in.nextInt();
        return value;
    }

    /**
     * Helper method to read an integer and consume the rest of the line.
     * @param in Scanner
     * @return The integer read
     */
    private static int readIntLn (Scanner in)
    {
        int value = in.nextInt();
        in.nextLine();

        return value;
    }

    /**
     * Helper method to read a String token.
     * @param in Scanner
     * @return The string read
     */
    private static String readString (Scanner in)
    {
        String value = in.next();

        return value;
    }

    /**
     * Helper method to read a full line String.
     * @param in Scanner
     * @return The line read
     */
    private static String readStringLn (Scanner in)
    {
        String value = in.nextLine();

        return value;
    }

    /**
     * Receive the file in the beginning and read it to create the first users and events
     * Also the names he receives he creates the users with those names in the calendar
     * @param file Scanner
     * @param calendar Object of the class calendar(System)
     * @pre file != null && calendar != null
     */
    private static void readFile (Scanner file,Calendar calendar)
    {
        int givenNumOfUsers = file.nextInt();
        for(int i = 0; i < givenNumOfUsers; i++)
        {
            String name = file.next();
            calendar.registerUser(name);
            file.nextLine();
        }

        int givenNumberOfEvents = readIntLn(file);

        for (int i = 0; i < givenNumberOfEvents; i++)
        {
            processScheduleFile(file, calendar);
        }
    }

    /**
     * Process the create command
     * @param in Scanner
     * @param calendar Object of the class calendar
     * @pre in != null && calendar != null
     */
    private static void processCreate(Scanner in,Calendar calendar)
    {
        String name = readString(in);
        in.nextLine();
        if(calendar.userExists(name))
            System.out.println(USER_ALREADY_CREATED);
        else {
            calendar.registerUser(name);
            System.out.println(USER_CREATED);
        }
    }

    /**
     * Process the schedule command
     * @param in Scanner
     * @param calendar Object of the class calendar(System)
     * @pre in != null && calendar != null
     */
    private static void processSchedule(Scanner in, Calendar calendar)
    {
        String nameOfEvent = readString(in);
        int day = readInt(in);
        int start = readInt(in);
        int end = readIntLn(in);
        int numOfParticipants = readIntLn(in);
        String[] names = readStringLn(in).split(" ");
        if (calendar.someUserDoesNotExist(names)) {
            System.out.println(SOME_USER_NOT_REGISTERED);
        }
        else if (calendar.eventAlreadyExists(nameOfEvent)) {
            System.out.println(EVENT_EXISTS);}
        else if (!calendar.isAvailable(names[PROPOSER], day, start, end)) {
            System.out.println(PROPOSER_NOT_AVAILABLE);}
        else if (!calendar.allUsersAreAvailable(names, day, start, end)) {
            System.out.println(USER_NOT_AVAILABLE);}
        else {
            calendar.scheduleEventAsProposer(nameOfEvent,day,start,end,
                    numOfParticipants,names[PROPOSER]);
            calendar.scheduleEventForAllParticipants(names,nameOfEvent,day,start,end,
                    numOfParticipants);
            System.out.println(EVENT_CREATED);
        }
    }

    /**
     * Processes the events given in the file and schedules them for the users
     * @param file Scanner
     * @param calendar Object of the class calendar(System)
     * @pre file != null && calendar != null
     */
    private static void processScheduleFile(Scanner file, Calendar calendar)
    {
        String nameOfEvent = readString(file);
        int day = readInt(file);
        int start = readInt(file);
        int end = readIntLn(file);

        int numOfParticipants = readIntLn(file);
        String[] names = readStringLn(file).split(" ");
                calendar.scheduleEventAsProposer(nameOfEvent,day,start,end,numOfParticipants,
                        names[PROPOSER]);
                calendar.scheduleEventForAllParticipants(names,nameOfEvent,day,start,end,
                        numOfParticipants);

    }

    /**
     * Processes the top command
     * @param in Scanner
     * @param calendar Object of the class Calendar(System)
     * @pre in != null && calendar != null
     */
    private static void processCancel(Scanner in,Calendar calendar)
    {
        String eventName = readString(in);
        String personCanceling = in.next();
        in.nextLine();
        if(!calendar.userExists(personCanceling))
            System.out.println(USER_NOT_REGISTERED);
        else if(!calendar.userHasEvent(eventName,personCanceling))
            System.out.printf(EVENT_NOT_FOUND,personCanceling);
        else if(!calendar.userIsProposer(eventName,personCanceling))
            System.out.printf(IS_NOT_PROPOSER,personCanceling,eventName);
        else {
            calendar.cancelEvent(eventName);
            System.out.println(EVENT_CANCELED);
        }

    }

    /**
     * Processes the command show
     * @param in Scanner
     * @param calendar Object of the class Calendar(System)
     * @pre in != null && calendar != null
     */
    private static void processShow(Scanner in,Calendar calendar)
    {
        String name = readString(in);

        if(!calendar.userExists(name))
            System.out.println(USER_NOT_REGISTERED);
        else
        {
            if (calendar.userHasNoEvents(name))
            {
                System.out.printf(USER_HAS_NO_EVENTS,name);
            }
            else
            {
                EventIterator uei = calendar.showUserCalendar(name);
                while(uei.hasNext()){
                    Event event = uei.next();
                    System.out.printf(SHOW_EVENT,event.getNameOfEvent(),event.getDayOfEvent()
                    ,event.getStartingHour(),event.getEndingHour(),event.getParticipantCount());
                }
            }
        }
    }

    /**
     * Processes the top command
     * @param calendar Object of the class Calendar(System)
     * @pre calendar != null
     */
    private static void processTop(Calendar calendar)
    {
        EventIterator ei = calendar.topCommand();
        if(calendar.getNmbOfEvents() == 0)
            System.out.println(NO_EVENTS_REGISTERED);
        else
            while(ei.hasNext())
            {
                Event event = ei.next();
                System.out.printf(SHOW_EVENT,event.getNameOfEvent(),event.getDayOfEvent(),
                        event.getStartingHour(),event.getEndingHour(),event.getParticipantCount());
            }
    }

    /**
     * Exits the application
     */
    private static void processExit()
    {
        System.out.println(EXIT_MESSAGE);
    }


    /**
     * Reads the next command the user inputs
     * @param input Scanner
     * @param calendar Object of the class calendar(System)
     * @pre input != null && calendar != null
     */
    private static void reader (Scanner input,Calendar calendar)
    {
        String command;
        do{
            command = input.next();
            switch(command){
                case CREATE_COMMAND -> processCreate(input,calendar);

                case SCHEDULE_COMMAND -> processSchedule(input,calendar);

                case CANCEL_COMMAND -> processCancel(input,calendar);

                case SHOW_COMMAND -> processShow(input,calendar);

                case TOP_COMMAND -> processTop(calendar);

                case  EXIT_COMMAND -> processExit();

                default -> {
                    System.out.println(INVALID_COMMAND);
                    input.nextLine();
                }
            }
        }
        while(!command.equals(EXIT_COMMAND));
    }


    public static void main (String[] args) throws FileNotFoundException
    {
        Scanner input = new Scanner (System.in);
        String fileName = readStringLn(input);
        Calendar calendar = new Calendar();

        Scanner fileStream = new Scanner(new FileReader(fileName));
        readFile(fileStream,calendar);
        reader(input,calendar);
        input.close();
        fileStream.close();
    }
}